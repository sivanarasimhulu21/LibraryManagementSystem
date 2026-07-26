package com.library.management.service;

import com.library.management.model.Book;
import com.library.management.model.BookIssue;
import com.library.management.model.BookStatus;
import com.library.management.model.Category;
import com.library.management.model.IssueStatus;
import com.library.management.model.Librarian;
import com.library.management.model.Member;
import com.library.management.repository.BookIssueRepository;
import com.library.management.repository.BookRepository;
import com.library.management.repository.CategoryRepository;
import com.library.management.repository.LibrarianRepository;
import com.library.management.repository.MemberRepository;
import com.library.management.util.PasswordUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Default implementation of {@link LibraryService}, wiring together the JPA repositories
 * and enforcing the business rules of the Library Management System
 * (equivalent of ClinicServiceImpl in the original PetClinic domain).
 */
@Service
@Transactional
public class LibraryServiceImpl implements LibraryService {

    private static final Logger logger = LoggerFactory.getLogger(LibraryServiceImpl.class);

    private final CategoryRepository categoryRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final LibrarianRepository librarianRepository;
    private final BookIssueRepository bookIssueRepository;

    @Autowired
    public LibraryServiceImpl(CategoryRepository categoryRepository,
                               BookRepository bookRepository,
                               MemberRepository memberRepository,
                               LibrarianRepository librarianRepository,
                               BookIssueRepository bookIssueRepository) {
        this.categoryRepository = categoryRepository;
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.librarianRepository = librarianRepository;
        this.bookIssueRepository = bookIssueRepository;
    }

    // ----- Categories -----

    @Override
    @Transactional(readOnly = true)
    public List<Category> findAllCategories() {
        return categoryRepository.findAllByOrderByNameAsc();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Category> findCategoryById(Integer id) {
        return categoryRepository.findById(id);
    }

    @Override
    public Category saveCategory(Category category) {
        logger.info("Saving category: {}", category.getName());
        return categoryRepository.save(category);
    }

    @Override
    public void deleteCategory(Integer id) {
        logger.info("Deleting category id={}", id);
        categoryRepository.deleteById(id);
    }

    // ----- Books -----

    @Override
    @Transactional(readOnly = true)
    public Page<Book> searchBooks(String keyword, Integer categoryId, Pageable pageable) {
        return bookRepository.search(keyword, categoryId, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Book> findBookById(Integer id) {
        return bookRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Book findByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn);
    }

    @Override
    public Book saveBook(Book book) {
        if (book.getAvailableCopies() != null && book.getAvailableCopies() <= 0) {
            book.setStatus(BookStatus.UNAVAILABLE);
        } else if (book.getStatus() == null) {
            book.setStatus(BookStatus.AVAILABLE);
        }
        logger.info("Saving book: {} ({})", book.getTitle(), book.getIsbn());
        return bookRepository.save(book);
    }

    @Override
    public void deleteBook(Integer id) {
        logger.info("Deleting book id={}", id);
        bookRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public long countBooks() {
        return bookRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public long countAvailableCopies() {
        return bookRepository.sumAvailableCopies();
    }

    @Override
    @Transactional(readOnly = true)
    public long countIssuedCopies() {
        return bookIssueRepository.countByStatus(IssueStatus.ISSUED);
    }

    // ----- Members -----

    @Override
    @Transactional(readOnly = true)
    public Page<Member> searchMembers(String keyword, Pageable pageable) {
        return memberRepository.search(keyword, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Member> findMemberById(Integer id) {
        return memberRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Member findMemberByEmail(String email) {
        return memberRepository.findByEmail(email);
    }

    @Override
    public Member saveMember(Member member) {
        logger.info("Saving member: {}", member.getFullName());
        return memberRepository.save(member);
    }

    @Override
    public void deleteMember(Integer id) {
        logger.info("Deleting member id={}", id);
        memberRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public long countMembers() {
        return memberRepository.count();
    }

    // ----- Librarians -----

    @Override
    @Transactional(readOnly = true)
    public List<Librarian> findAllLibrarians() {
        return librarianRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Librarian> findLibrarianById(Integer id) {
        return librarianRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Librarian findLibrarianByUsername(String username) {
        return librarianRepository.findByUsername(username);
    }

    @Override
    public Librarian saveLibrarian(Librarian librarian) {
        // Only re-hash the password if it does not already look like a 64-char SHA-256 hex digest,
        // so that editing an existing librarian without touching the password field is safe.
        String password = librarian.getPassword();
        if (password != null && !password.matches("^[a-f0-9]{64}$")) {
            librarian.setPassword(PasswordUtils.hash(password));
        }
        logger.info("Saving librarian: {}", librarian.getUsername());
        return librarianRepository.save(librarian);
    }

    @Override
    public void deleteLibrarian(Integer id) {
        logger.info("Deleting librarian id={}", id);
        librarianRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Librarian authenticate(String username, String rawPassword) {
        Librarian librarian = librarianRepository.findByUsername(username);
        if (librarian == null || !librarian.isEnabled()) {
            return null;
        }
        return PasswordUtils.matches(rawPassword, librarian.getPassword()) ? librarian : null;
    }

    // ----- Book Issues -----

    @Override
    @Transactional(readOnly = true)
    public Page<BookIssue> searchIssues(String keyword, String status, Pageable pageable) {
        IssueStatus statusEnum = null;
        if (status != null && !status.isEmpty()) {
            statusEnum = IssueStatus.valueOf(status);
        }
        return bookIssueRepository.search(keyword, statusEnum, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<BookIssue> findIssueById(Integer id) {
        return bookIssueRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookIssue> findIssueHistoryForMember(Integer memberId) {
        return bookIssueRepository.findByMemberIdOrderByIssueDateDesc(memberId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookIssue> findRecentIssues() {
        return bookIssueRepository.findTop10ByOrderByIssueDateDesc();
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookIssue> findOverdueIssues() {
        return bookIssueRepository.findOverdue(LocalDate.now());
    }

    @Override
    @Transactional(readOnly = true)
    public long countOverdueIssues() {
        return bookIssueRepository.countOverdue(LocalDate.now());
    }

    @Override
    @Transactional(readOnly = true)
    public long countIssuedBooks() {
        return bookIssueRepository.countByStatus(IssueStatus.ISSUED);
    }

    @Override
    public BookIssue issueBook(Integer bookId, Integer memberId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new LibraryBusinessException("Book not found"));
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new LibraryBusinessException("Member not found"));

        if (!book.isIssuable()) {
            throw new LibraryBusinessException("No available copies of \"" + book.getTitle() + "\" to issue");
        }
        if (member.getMembershipStatus() != com.library.management.model.MembershipStatus.ACTIVE) {
            throw new LibraryBusinessException("Member \"" + member.getFullName() + "\" is not an active member");
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        if (book.getAvailableCopies() <= 0) {
            book.setStatus(BookStatus.UNAVAILABLE);
        }
        bookRepository.save(book);

        BookIssue issue = new BookIssue();
        issue.setBook(book);
        issue.setMember(member);
        issue.setIssueDate(LocalDate.now());
        issue.setDueDate(LocalDate.now().plusDays(BookIssue.getLoanPeriodDays()));
        issue.setStatus(IssueStatus.ISSUED);
        logger.info("Issuing book '{}' to member '{}'", book.getTitle(), member.getFullName());
        return bookIssueRepository.save(issue);
    }

    @Override
    public BookIssue returnBook(Integer issueId) {
        BookIssue issue = bookIssueRepository.findById(issueId)
                .orElseThrow(() -> new LibraryBusinessException("Issue record not found"));

        if (issue.getStatus() == IssueStatus.RETURNED) {
            throw new LibraryBusinessException("This book has already been returned");
        }

        issue.setReturnDate(LocalDate.now());
        BigDecimal fine = issue.calculateFine();
        issue.setFineAmount(fine);
        issue.setStatus(IssueStatus.RETURNED);
        bookIssueRepository.save(issue);

        Book book = issue.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        if (book.getAvailableCopies() > 0 && book.getStatus() == BookStatus.UNAVAILABLE) {
            book.setStatus(BookStatus.AVAILABLE);
        }
        bookRepository.save(book);

        logger.info("Returned book '{}' from member '{}', fine={}", book.getTitle(), issue.getMember().getFullName(), fine);
        return issue;
    }

    @Override
    public BookIssue renewBook(Integer issueId) {
        BookIssue issue = bookIssueRepository.findById(issueId)
                .orElseThrow(() -> new LibraryBusinessException("Issue record not found"));

        if (issue.getStatus() != IssueStatus.ISSUED) {
            throw new LibraryBusinessException("Only currently issued books can be renewed");
        }
        if (issue.getRenewedCount() >= 2) {
            throw new LibraryBusinessException("This book has already reached the maximum number of renewals");
        }
        if (issue.getOverdueDays() > 0) {
            throw new LibraryBusinessException("Overdue books must be returned (and any fine paid) before renewal");
        }

        issue.setDueDate(issue.getDueDate().plusDays(BookIssue.getLoanPeriodDays()));
        issue.setRenewedCount(issue.getRenewedCount() + 1);
        logger.info("Renewed issue id={}, new due date={}", issueId, issue.getDueDate());
        return bookIssueRepository.save(issue);
    }
}

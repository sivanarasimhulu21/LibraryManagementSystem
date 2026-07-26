package com.library.management.service;

import com.library.management.model.Book;
import com.library.management.model.BookIssue;
import com.library.management.model.Category;
import com.library.management.model.Librarian;
import com.library.management.model.Member;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * Central facade for all Library Management System business operations
 * (equivalent of ClinicService in the original PetClinic domain).
 */
public interface LibraryService {

    // ----- Categories -----
    List<Category> findAllCategories();

    Optional<Category> findCategoryById(Integer id);

    Category saveCategory(Category category);

    void deleteCategory(Integer id);

    // ----- Books -----
    Page<Book> searchBooks(String keyword, Integer categoryId, Pageable pageable);

    Optional<Book> findBookById(Integer id);

    Book findByIsbn(String isbn);

    Book saveBook(Book book);

    void deleteBook(Integer id);

    long countBooks();

    long countAvailableCopies();

    long countIssuedCopies();

    // ----- Members -----
    Page<Member> searchMembers(String keyword, Pageable pageable);

    Optional<Member> findMemberById(Integer id);

    Member findMemberByEmail(String email);

    Member saveMember(Member member);

    void deleteMember(Integer id);

    long countMembers();

    // ----- Librarians -----
    List<Librarian> findAllLibrarians();

    Optional<Librarian> findLibrarianById(Integer id);

    Librarian findLibrarianByUsername(String username);

    Librarian saveLibrarian(Librarian librarian);

    void deleteLibrarian(Integer id);

    Librarian authenticate(String username, String rawPassword);

    // ----- Book Issues -----
    Page<BookIssue> searchIssues(String keyword, String status, Pageable pageable);

    Optional<BookIssue> findIssueById(Integer id);

    List<BookIssue> findIssueHistoryForMember(Integer memberId);

    List<BookIssue> findRecentIssues();

    List<BookIssue> findOverdueIssues();

    long countOverdueIssues();

    long countIssuedBooks();

    BookIssue issueBook(Integer bookId, Integer memberId);

    BookIssue returnBook(Integer issueId);

    BookIssue renewBook(Integer issueId);
}

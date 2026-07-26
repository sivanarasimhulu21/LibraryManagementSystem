package com.library.management.service;

import com.library.management.model.*;
import com.library.management.repository.BookIssueRepository;
import com.library.management.repository.BookRepository;
import com.library.management.repository.CategoryRepository;
import com.library.management.repository.LibrarianRepository;
import com.library.management.repository.MemberRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LibraryServiceImplTest {

    @Mock
    private CategoryRepository categoryRepository;
    @Mock
    private BookRepository bookRepository;
    @Mock
    private MemberRepository memberRepository;
    @Mock
    private LibrarianRepository librarianRepository;
    @Mock
    private BookIssueRepository bookIssueRepository;

    private LibraryServiceImpl service;

    private Book book;
    private Member member;

    @BeforeEach
    void setUp() {
        service = new LibraryServiceImpl(categoryRepository, bookRepository, memberRepository,
                librarianRepository, bookIssueRepository);

        Category category = new Category();
        category.setId(1);
        category.setName("Fiction");

        book = new Book();
        book.setId(10);
        book.setTitle("Test Driven Development");
        book.setIsbn("1234567890");
        book.setCategory(category);
        book.setQuantity(3);
        book.setAvailableCopies(1);
        book.setStatus(BookStatus.AVAILABLE);

        member = new Member();
        member.setId(20);
        member.setFirstName("Ada");
        member.setLastName("Lovelace");
        member.setEmail("ada@example.com");
        member.setMembershipStatus(MembershipStatus.ACTIVE);
    }

    @Test
    void issueBook_decrementsAvailableCopiesAndCreatesIssue() {
        when(bookRepository.findById(10)).thenReturn(Optional.of(book));
        when(memberRepository.findById(20)).thenReturn(Optional.of(member));
        when(bookIssueRepository.save(any(BookIssue.class))).thenAnswer(inv -> inv.getArgument(0));

        BookIssue issue = service.issueBook(10, 20);

        assertThat(book.getAvailableCopies()).isEqualTo(0);
        assertThat(book.getStatus()).isEqualTo(BookStatus.UNAVAILABLE);
        assertThat(issue.getBook()).isEqualTo(book);
        assertThat(issue.getMember()).isEqualTo(member);
        assertThat(issue.getStatus()).isEqualTo(IssueStatus.ISSUED);
        assertThat(issue.getDueDate()).isEqualTo(LocalDate.now().plusDays(BookIssue.getLoanPeriodDays()));
    }

    @Test
    void issueBook_throwsWhenNoAvailableCopies() {
        book.setAvailableCopies(0);
        book.setStatus(BookStatus.UNAVAILABLE);
        when(bookRepository.findById(10)).thenReturn(Optional.of(book));
        when(memberRepository.findById(20)).thenReturn(Optional.of(member));

        assertThatThrownBy(() -> service.issueBook(10, 20))
                .isInstanceOf(LibraryBusinessException.class)
                .hasMessageContaining("No available copies");
    }

    @Test
    void issueBook_throwsWhenMemberNotActive() {
        member.setMembershipStatus(MembershipStatus.SUSPENDED);
        when(bookRepository.findById(10)).thenReturn(Optional.of(book));
        when(memberRepository.findById(20)).thenReturn(Optional.of(member));

        assertThatThrownBy(() -> service.issueBook(10, 20))
                .isInstanceOf(LibraryBusinessException.class)
                .hasMessageContaining("not an active member");
    }

    @Test
    void returnBook_incrementsAvailableCopiesAndCalculatesFine() {
        BookIssue issue = new BookIssue();
        issue.setId(99);
        issue.setBook(book);
        issue.setMember(member);
        issue.setIssueDate(LocalDate.now().minusDays(20));
        issue.setDueDate(LocalDate.now().minusDays(6));
        issue.setStatus(IssueStatus.OVERDUE);

        when(bookIssueRepository.findById(99)).thenReturn(Optional.of(issue));
        when(bookIssueRepository.save(any(BookIssue.class))).thenAnswer(inv -> inv.getArgument(0));
        when(bookRepository.save(any(Book.class))).thenAnswer(inv -> inv.getArgument(0));

        BookIssue result = service.returnBook(99);

        assertThat(result.getStatus()).isEqualTo(IssueStatus.RETURNED);
        assertThat(result.getReturnDate()).isEqualTo(LocalDate.now());
        assertThat(result.getFineAmount()).isEqualByComparingTo("30.00");
        assertThat(book.getAvailableCopies()).isEqualTo(2);
        assertThat(book.getStatus()).isEqualTo(BookStatus.AVAILABLE);
    }

    @Test
    void returnBook_throwsWhenAlreadyReturned() {
        BookIssue issue = new BookIssue();
        issue.setId(99);
        issue.setStatus(IssueStatus.RETURNED);
        when(bookIssueRepository.findById(99)).thenReturn(Optional.of(issue));

        assertThatThrownBy(() -> service.returnBook(99))
                .isInstanceOf(LibraryBusinessException.class)
                .hasMessageContaining("already been returned");
    }

    @Test
    void renewBook_extendsDueDateAndIncrementsRenewalCount() {
        BookIssue issue = new BookIssue();
        issue.setId(55);
        issue.setBook(book);
        issue.setMember(member);
        issue.setDueDate(LocalDate.now().plusDays(2));
        issue.setStatus(IssueStatus.ISSUED);
        issue.setRenewedCount(0);

        when(bookIssueRepository.findById(55)).thenReturn(Optional.of(issue));
        when(bookIssueRepository.save(any(BookIssue.class))).thenAnswer(inv -> inv.getArgument(0));

        LocalDate expectedDueDate = issue.getDueDate().plusDays(BookIssue.getLoanPeriodDays());
        BookIssue result = service.renewBook(55);

        assertThat(result.getRenewedCount()).isEqualTo(1);
        assertThat(result.getDueDate()).isEqualTo(expectedDueDate);
    }

    @Test
    void renewBook_throwsWhenMaxRenewalsReached() {
        BookIssue issue = new BookIssue();
        issue.setId(55);
        issue.setDueDate(LocalDate.now().plusDays(2));
        issue.setStatus(IssueStatus.ISSUED);
        issue.setRenewedCount(2);
        when(bookIssueRepository.findById(55)).thenReturn(Optional.of(issue));

        assertThatThrownBy(() -> service.renewBook(55))
                .isInstanceOf(LibraryBusinessException.class)
                .hasMessageContaining("maximum number of renewals");
    }
}

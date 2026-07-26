package com.library.management.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * A book loan transaction linking a {@link Member} to a {@link Book}
 * (equivalent of Visit in the original PetClinic domain).
 */
@Entity
@Table(name = "book_issues")
public class BookIssue extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private static final int LOAN_PERIOD_DAYS = 14;
    private static final BigDecimal FINE_PER_DAY = new BigDecimal("5.00");

    @NotNull(message = "Book is required")
    @ManyToOne
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @NotNull(message = "Member is required")
    @ManyToOne
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Column(name = "issue_date", nullable = false)
    private LocalDate issueDate = LocalDate.now();

    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate = LocalDate.now().plusDays(LOAN_PERIOD_DAYS);

    @Column(name = "return_date")
    private LocalDate returnDate;

    @Column(name = "renewed_count", nullable = false)
    private Integer renewedCount = 0;

    @Column(name = "fine_amount", precision = 10, scale = 2)
    private BigDecimal fineAmount = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private IssueStatus status = IssueStatus.ISSUED;

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public Integer getRenewedCount() {
        return renewedCount;
    }

    public void setRenewedCount(Integer renewedCount) {
        this.renewedCount = renewedCount;
    }

    public BigDecimal getFineAmount() {
        return fineAmount;
    }

    public void setFineAmount(BigDecimal fineAmount) {
        this.fineAmount = fineAmount;
    }

    public IssueStatus getStatus() {
        return status;
    }

    public void setStatus(IssueStatus status) {
        this.status = status;
    }

    /** Number of days between the due date and today (or the return date, once returned). */
    public long getOverdueDays() {
        LocalDate reference = this.returnDate != null ? this.returnDate : LocalDate.now();
        if (reference.isAfter(this.dueDate)) {
            return java.time.temporal.ChronoUnit.DAYS.between(this.dueDate, reference);
        }
        return 0;
    }

    /** Calculates the fine owed at a flat rate per day overdue. */
    public BigDecimal calculateFine() {
        long overdueDays = getOverdueDays();
        if (overdueDays <= 0) {
            return BigDecimal.ZERO;
        }
        return FINE_PER_DAY.multiply(BigDecimal.valueOf(overdueDays));
    }

    public static int getLoanPeriodDays() {
        return LOAN_PERIOD_DAYS;
    }

    public static BigDecimal getFinePerDay() {
        return FINE_PER_DAY;
    }
}

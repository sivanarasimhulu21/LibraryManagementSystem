package com.library.management.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class BookIssueTest {

    @Test
    void overdueDays_isZero_whenNotYetDue() {
        BookIssue issue = new BookIssue();
        issue.setDueDate(LocalDate.now().plusDays(3));

        assertThat(issue.getOverdueDays()).isZero();
        assertThat(issue.calculateFine()).isEqualByComparingTo(BigDecimal.ZERO);
    }

    @Test
    void overdueDays_calculatesAgainstToday_whenNotReturned() {
        BookIssue issue = new BookIssue();
        issue.setDueDate(LocalDate.now().minusDays(4));

        assertThat(issue.getOverdueDays()).isEqualTo(4);
        assertThat(issue.calculateFine()).isEqualByComparingTo("20.00");
    }

    @Test
    void overdueDays_calculatesAgainstReturnDate_whenReturned() {
        BookIssue issue = new BookIssue();
        issue.setDueDate(LocalDate.now().minusDays(10));
        issue.setReturnDate(LocalDate.now().minusDays(5));

        assertThat(issue.getOverdueDays()).isEqualTo(5);
        assertThat(issue.calculateFine()).isEqualByComparingTo("25.00");
    }
}

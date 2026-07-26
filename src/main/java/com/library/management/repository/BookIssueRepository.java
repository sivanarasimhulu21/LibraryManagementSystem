package com.library.management.repository;

import com.library.management.model.BookIssue;
import com.library.management.model.IssueStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface BookIssueRepository extends JpaRepository<BookIssue, Integer> {

    List<BookIssue> findByMemberIdOrderByIssueDateDesc(Integer memberId);

    List<BookIssue> findByBookIdAndStatus(Integer bookId, IssueStatus status);

    long countByStatus(IssueStatus status);

    @Query("SELECT bi FROM BookIssue bi WHERE bi.status IN ('ISSUED', 'OVERDUE') AND bi.returnDate IS NULL AND bi.dueDate < :today")
    List<BookIssue> findOverdue(@Param("today") LocalDate today);

    @Query("SELECT COUNT(bi) FROM BookIssue bi WHERE bi.status IN ('ISSUED', 'OVERDUE') AND bi.returnDate IS NULL AND bi.dueDate < :today")
    long countOverdue(@Param("today") LocalDate today);

    @Query("SELECT bi FROM BookIssue bi WHERE " +
            "(:status IS NULL OR bi.status = :status) AND " +
            "(:keyword IS NULL OR :keyword = '' OR " +
            " LOWER(bi.book.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            " LOWER(bi.member.firstName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            " LOWER(bi.member.lastName) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
            "ORDER BY bi.issueDate DESC")
    Page<BookIssue> search(@Param("keyword") String keyword, @Param("status") IssueStatus status, Pageable pageable);

    List<BookIssue> findTop10ByOrderByIssueDateDesc();
}

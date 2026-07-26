package com.library.management.service;

import com.library.management.model.BookIssue;
import com.library.management.model.IssueStatus;
import com.library.management.repository.BookIssueRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

/**
 * Nightly job that flips ISSUED loans past their due date to OVERDUE so
 * dashboard counters and reports stay accurate without needing to recompute on every read.
 */
@Component
public class OverdueStatusScheduler {

    private static final Logger logger = LoggerFactory.getLogger(OverdueStatusScheduler.class);

    private final BookIssueRepository bookIssueRepository;

    @Autowired
    public OverdueStatusScheduler(BookIssueRepository bookIssueRepository) {
        this.bookIssueRepository = bookIssueRepository;
    }

    @Scheduled(cron = "0 5 0 * * *")
    @Transactional
    public void markOverdueIssues() {
        List<BookIssue> overdue = bookIssueRepository.findOverdue(LocalDate.now());
        for (BookIssue issue : overdue) {
            issue.setStatus(IssueStatus.OVERDUE);
        }
        bookIssueRepository.saveAll(overdue);
        logger.info("Marked {} issue(s) as OVERDUE", overdue.size());
    }
}

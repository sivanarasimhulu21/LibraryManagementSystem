package com.library.management.web;

import com.library.management.model.Book;
import com.library.management.model.BookIssue;
import com.library.management.model.Category;
import com.library.management.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Reports module: issued books, available books, overdue books, member history, books by category.
 */
@Controller
@RequestMapping("/reports")
public class ReportController {

    private final LibraryService libraryService;

    @Autowired
    public ReportController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping
    public String reportsHome() {
        return "reports/reportsHome";
    }

    @GetMapping("/issued-books")
    public String issuedBooks(Model model) {
        model.addAttribute("issues", libraryService.searchIssues(null, "ISSUED", PageRequest.of(0, 500)).getContent());
        return "reports/issuedBooksReport";
    }

    @GetMapping("/available-books")
    public String availableBooks(Model model) {
        List<Book> available = new ArrayList<>();
        for (Book book : libraryService.searchBooks(null, null, PageRequest.of(0, 1000)).getContent()) {
            if (book.isIssuable()) {
                available.add(book);
            }
        }
        model.addAttribute("books", available);
        return "reports/availableBooksReport";
    }

    @GetMapping("/overdue-books")
    public String overdueBooks(Model model) {
        model.addAttribute("issues", libraryService.findOverdueIssues());
        return "reports/overdueBooksReport";
    }

    @GetMapping("/books-by-category")
    public String booksByCategory(Model model) {
        Map<Category, Long> counts = new LinkedHashMap<>();
        for (Category category : libraryService.findAllCategories()) {
            long total = libraryService.searchBooks(null, category.getId(), PageRequest.of(0, 1)).getTotalElements();
            counts.put(category, total);
        }
        model.addAttribute("counts", counts);
        return "reports/booksByCategoryReport";
    }

    @GetMapping("/member-history/{memberId}")
    public String memberHistory(@org.springframework.web.bind.annotation.PathVariable Integer memberId, Model model) {
        List<BookIssue> history = libraryService.findIssueHistoryForMember(memberId);
        model.addAttribute("history", history);
        libraryService.findMemberById(memberId).ifPresent(member -> model.addAttribute("member", member));
        return "reports/memberHistoryReport";
    }
}

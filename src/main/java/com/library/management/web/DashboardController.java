package com.library.management.web;

import com.library.management.model.Category;
import com.library.management.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Renders the admin dashboard: totals, recent activity, and chart data
 * (Dashboard module: total/available/issued books, members, categories, overdue books, recent issues, charts).
 */
@Controller
public class DashboardController {

    private final LibraryService libraryService;

    @Autowired
    public DashboardController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {
        model.addAttribute("totalBooks", libraryService.countBooks());
        model.addAttribute("availableBooks", libraryService.countAvailableCopies());
        model.addAttribute("issuedBooks", libraryService.countIssuedBooks());
        model.addAttribute("totalMembers", libraryService.countMembers());
        model.addAttribute("totalCategories", libraryService.findAllCategories().size());
        model.addAttribute("overdueBooks", libraryService.countOverdueIssues());

        model.addAttribute("recentIssues", libraryService.findRecentIssues());
        model.addAttribute("overdueIssues", libraryService.findOverdueIssues());

        // Chart: books per category
        Map<String, Long> booksByCategory = new LinkedHashMap<>();
        List<Category> categories = libraryService.findAllCategories();
        for (Category category : categories) {
            long count = libraryService.searchBooks(null, category.getId(),
                    org.springframework.data.domain.PageRequest.of(0, 1)).getTotalElements();
            booksByCategory.put(category.getName(), count);
        }
        model.addAttribute("booksByCategoryLabels", booksByCategory.keySet());
        model.addAttribute("booksByCategoryValues", booksByCategory.values());

        return "dashboard";
    }
}

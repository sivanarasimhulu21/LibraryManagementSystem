package com.library.management.web;

import com.library.management.model.BookIssue;
import com.library.management.service.LibraryBusinessException;
import com.library.management.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Issue / return / renew workflow and issue history (Book Issue module).
 */
@Controller
@RequestMapping("/issues")
public class BookIssueController {

    private final LibraryService libraryService;

    @Autowired
    public BookIssueController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping
    public String list(@RequestParam(value = "keyword", required = false) String keyword,
                        @RequestParam(value = "status", required = false) String status,
                        @RequestParam(value = "page", defaultValue = "0") int page,
                        @RequestParam(value = "size", defaultValue = "10") int size,
                        Model model) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "issueDate"));
        Page<BookIssue> issues = libraryService.searchIssues(keyword, status, pageable);

        model.addAttribute("issues", issues);
        model.addAttribute("keyword", keyword);
        model.addAttribute("status", status);
        return "issues/issueList";
    }

    @GetMapping("/new")
    public String issueForm(Model model) {
        model.addAttribute("books", libraryService.searchBooks(null, null, PageRequest.of(0, 1000)).getContent());
        model.addAttribute("members", libraryService.searchMembers(null, PageRequest.of(0, 1000)).getContent());
        return "issues/issueForm";
    }

    @PostMapping("/new")
    public String issue(@RequestParam("bookId") Integer bookId,
                         @RequestParam("memberId") Integer memberId,
                         RedirectAttributes redirectAttributes) {
        try {
            BookIssue issue = libraryService.issueBook(bookId, memberId);
            redirectAttributes.addFlashAttribute("successMessage",
                    "\"" + issue.getBook().getTitle() + "\" issued to " + issue.getMember().getFullName()
                            + ". Due date: " + issue.getDueDate());
        } catch (LibraryBusinessException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/issues";
    }

    @PostMapping("/{id}/return")
    public String returnBook(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            BookIssue issue = libraryService.returnBook(id);
            String message = "\"" + issue.getBook().getTitle() + "\" returned successfully.";
            if (issue.getFineAmount() != null && issue.getFineAmount().signum() > 0) {
                message += " Fine due: $" + issue.getFineAmount();
            }
            redirectAttributes.addFlashAttribute("successMessage", message);
        } catch (LibraryBusinessException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/issues";
    }

    @PostMapping("/{id}/renew")
    public String renew(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            BookIssue issue = libraryService.renewBook(id);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Renewed. New due date: " + issue.getDueDate());
        } catch (LibraryBusinessException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/issues";
    }
}

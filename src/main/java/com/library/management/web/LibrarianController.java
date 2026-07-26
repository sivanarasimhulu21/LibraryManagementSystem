package com.library.management.web;

import com.library.management.model.Librarian;
import com.library.management.model.LibrarianRole;
import com.library.management.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Validator;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/**
 * CRUD for {@link Librarian} staff accounts. Restricted to users with the ADMIN role
 * (Librarian module + Role-Based Access).
 */
@Controller
@RequestMapping("/librarians")
public class LibrarianController {

    private final LibraryService libraryService;
    private final Validator validator;

    @Autowired
    public LibrarianController(LibraryService libraryService,
                                @org.springframework.beans.factory.annotation.Qualifier("validator") Validator validator) {
        this.libraryService = libraryService;
        this.validator = validator;
    }

    @InitBinder("librarian")
    public void initBinder(WebDataBinder binder) {
        binder.setDisallowedFields("id");
    }

    private boolean isAdmin(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return false;
        }
        Object value = session.getAttribute(AuthenticationInterceptor.SESSION_LIBRARIAN_KEY);
        return value instanceof Librarian && ((Librarian) value).getRole() == LibrarianRole.ADMIN;
    }

    @GetMapping
    public String list(Model model, HttpServletRequest request, RedirectAttributes redirectAttributes) {
        if (!isAdmin(request)) {
            redirectAttributes.addFlashAttribute("errorMessage", "Only administrators can manage librarian accounts");
            return "redirect:/dashboard";
        }
        model.addAttribute("librarians", libraryService.findAllLibrarians());
        return "librarians/librarianList";
    }

    @GetMapping("/new")
    public String createForm(Model model, HttpServletRequest request, RedirectAttributes redirectAttributes) {
        if (!isAdmin(request)) {
            redirectAttributes.addFlashAttribute("errorMessage", "Only administrators can manage librarian accounts");
            return "redirect:/dashboard";
        }
        model.addAttribute("librarian", new Librarian());
        return "librarians/librarianForm";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Integer id, Model model, HttpServletRequest request, RedirectAttributes redirectAttributes) {
        if (!isAdmin(request)) {
            redirectAttributes.addFlashAttribute("errorMessage", "Only administrators can manage librarian accounts");
            return "redirect:/dashboard";
        }
        return libraryService.findLibrarianById(id).map(librarian -> {
            librarian.setPassword("");
            model.addAttribute("librarian", librarian);
            return "librarians/librarianForm";
        }).orElseGet(() -> {
            redirectAttributes.addFlashAttribute("errorMessage", "Librarian not found");
            return "redirect:/librarians";
        });
    }

    /**
     * NOTE: validation is performed manually (rather than via {@code @Valid}/{@code @Validated} on the
     * method parameter) because the "leave password blank to keep the existing one" rule for edits has
     * to run BEFORE the {@code @NotBlank} check on the password field — annotation-driven validation
     * would otherwise reject a legitimate edit that doesn't change the password.
     */
    @PostMapping({"/new", "/{id}/edit"})
    public String save(@PathVariable(required = false) Integer id,
                        @ModelAttribute("librarian") Librarian librarian,
                        BindingResult result,
                        HttpServletRequest request,
                        RedirectAttributes redirectAttributes) {
        if (!isAdmin(request)) {
            redirectAttributes.addFlashAttribute("errorMessage", "Only administrators can manage librarian accounts");
            return "redirect:/dashboard";
        }
        if (id != null) {
            librarian.setId(id);
            if (librarian.getPassword() == null || librarian.getPassword().isEmpty()) {
                libraryService.findLibrarianById(id).ifPresent(existing -> librarian.setPassword(existing.getPassword()));
            }
        }

        validator.validate(librarian, result);
        if (result.hasErrors()) {
            return "librarians/librarianForm";
        }
        libraryService.saveLibrarian(librarian);
        redirectAttributes.addFlashAttribute("successMessage", "Librarian \"" + librarian.getUsername() + "\" saved successfully");
        return "redirect:/librarians";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Integer id, HttpServletRequest request, RedirectAttributes redirectAttributes) {
        if (!isAdmin(request)) {
            redirectAttributes.addFlashAttribute("errorMessage", "Only administrators can manage librarian accounts");
            return "redirect:/dashboard";
        }
        libraryService.deleteLibrarian(id);
        redirectAttributes.addFlashAttribute("successMessage", "Librarian deleted successfully");
        return "redirect:/librarians";
    }
}


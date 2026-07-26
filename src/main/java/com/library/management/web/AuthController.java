package com.library.management.web;

import com.library.management.model.Librarian;
import com.library.management.service.LibraryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/**
 * Handles admin/librarian authentication, session management, and logout
 * (Authentication + Admin Login + Logout + Session Management module).
 */
@Controller
public class AuthController {

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    private final LibraryService libraryService;

    @Autowired
    public AuthController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping("/login")
    public String loginForm(HttpSession session) {
        if (session.getAttribute(AuthenticationInterceptor.SESSION_LIBRARIAN_KEY) != null) {
            return "redirect:/dashboard";
        }
        return "auth/login";
    }

    @PostMapping("/login")
    public String login(@RequestParam("username") String username,
                         @RequestParam("password") String password,
                         HttpServletRequest request,
                         Model model) {
        Librarian librarian = libraryService.authenticate(username, password);
        if (librarian == null) {
            model.addAttribute("error", "Invalid username or password");
            return "auth/login";
        }
        HttpSession session = request.getSession(true);
        session.setAttribute(AuthenticationInterceptor.SESSION_LIBRARIAN_KEY, librarian);
        session.setMaxInactiveInterval(30 * 60);
        logger.info("Librarian '{}' logged in", librarian.getUsername());
        return "redirect:/dashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            Object librarian = session.getAttribute(AuthenticationInterceptor.SESSION_LIBRARIAN_KEY);
            if (librarian instanceof Librarian) {
                logger.info("Librarian '{}' logged out", ((Librarian) librarian).getUsername());
            }
            session.invalidate();
        }
        return "redirect:/login";
    }
}

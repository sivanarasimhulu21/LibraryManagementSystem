package com.library.management.web;

import com.library.management.model.Librarian;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/**
 * Exposes the currently logged-in librarian (for role-based UI decisions such as
 * hiding the Librarians admin menu from non-ADMIN users) to every JSP view.
 */
@ControllerAdvice(basePackages = "com.library.management.web")
public class GlobalControllerAdvice {

    @ModelAttribute("currentLibrarian")
    public Librarian currentLibrarian(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return null;
        }
        Object value = session.getAttribute(AuthenticationInterceptor.SESSION_LIBRARIAN_KEY);
        return value instanceof Librarian ? (Librarian) value : null;
    }
}

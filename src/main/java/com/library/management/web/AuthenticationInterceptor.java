package com.library.management.web;

import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Guards every controller endpoint (except the login page and static resources) behind a
 * valid logged-in session, redirecting anonymous requests to the login page.
 */
public class AuthenticationInterceptor extends HandlerInterceptorAdapter {

    public static final String SESSION_LIBRARIAN_KEY = "loggedInLibrarian";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession(false);
        boolean loggedIn = session != null && session.getAttribute(SESSION_LIBRARIAN_KEY) != null;

        if (!loggedIn) {
            response.sendRedirect(request.getContextPath() + "/login");
            return false;
        }
        return true;
    }
}

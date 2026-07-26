package com.library.management.service;

/**
 * Thrown for business rule violations (e.g. issuing a book with no available copies).
 * Mapped to a friendly error page by the MVC exception resolver.
 */
public class LibraryBusinessException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public LibraryBusinessException(String message) {
        super(message);
    }
}

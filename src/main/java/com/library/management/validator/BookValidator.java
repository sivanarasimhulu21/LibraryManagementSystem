package com.library.management.validator;

import com.library.management.model.Book;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

/**
 * Extra cross-field validation for {@link Book} that cannot be expressed with bean-validation annotations alone.
 */
@Component
public class BookValidator implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        return Book.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Book book = (Book) target;

        if (book.getQuantity() != null && book.getAvailableCopies() != null
                && book.getAvailableCopies() > book.getQuantity()) {
            errors.rejectValue("availableCopies", "invalid",
                    "Available copies cannot exceed the total quantity");
        }

        if (book.getIsbn() != null && !book.getIsbn().matches("^[0-9Xx-]+$")) {
            errors.rejectValue("isbn", "invalid",
                    "ISBN may only contain digits, hyphens, and an optional trailing X");
        }
    }
}

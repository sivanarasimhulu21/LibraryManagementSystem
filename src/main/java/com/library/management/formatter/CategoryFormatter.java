package com.library.management.formatter;

import com.library.management.model.Category;
import com.library.management.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.Formatter;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.util.List;
import java.util.Locale;

/**
 * Converts between a {@link Category}'s database id (as submitted by an HTML &lt;select&gt;)
 * and the corresponding managed entity, and vice versa for rendering.
 */
@Component
public class CategoryFormatter implements Formatter<Category> {

    private final CategoryRepository categoryRepository;

    @Autowired
    public CategoryFormatter(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public String print(Category category, Locale locale) {
        return category != null ? category.getName() : "";
    }

    @Override
    public Category parse(String text, Locale locale) throws ParseException {
        try {
            Integer id = Integer.valueOf(text);
            return categoryRepository.findById(id)
                    .orElseThrow(() -> new ParseException("Category not found: " + text, 0));
        } catch (NumberFormatException e) {
            List<Category> matches = categoryRepository.findByNameContainingIgnoreCase(text);
            if (!matches.isEmpty()) {
                return matches.get(0);
            }
            throw new ParseException("Category not found: " + text, 0);
        }
    }
}

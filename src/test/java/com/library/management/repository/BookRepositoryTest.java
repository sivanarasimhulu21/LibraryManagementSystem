package com.library.management.repository;

import com.library.management.model.Book;
import com.library.management.model.BookStatus;
import com.library.management.model.Category;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Exercises the Spring Data JPA repositories against an in-memory H2 database,
 * proving the entity mappings and custom @Query methods are valid.
 */
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = "classpath:spring/test-datasource-config.xml")
@Transactional
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void saveAndFindByIsbn() {
        Category category = new Category();
        category.setName("Fiction");
        category = categoryRepository.save(category);

        Book book = new Book();
        book.setTitle("Dune");
        book.setAuthor("Frank Herbert");
        book.setIsbn("9780441172719");
        book.setCategory(category);
        book.setQuantity(5);
        book.setAvailableCopies(5);
        book.setStatus(BookStatus.AVAILABLE);
        bookRepository.save(book);

        Book found = bookRepository.findByIsbn("9780441172719");
        assertThat(found).isNotNull();
        assertThat(found.getTitle()).isEqualTo("Dune");
    }

    @Test
    void search_filtersByKeywordAndCategory() {
        Category fiction = categoryRepository.save(newCategory("Fiction"));
        Category science = categoryRepository.save(newCategory("Science"));

        bookRepository.save(newBook("Foundation", "Isaac Asimov", "1111111111", fiction));
        bookRepository.save(newBook("Brief History of Time", "Stephen Hawking", "2222222222", science));

        Page<Book> results = bookRepository.search("foundation", null, PageRequest.of(0, 10));

        assertThat(results.getTotalElements()).isEqualTo(1);
        assertThat(results.getContent().get(0).getAuthor()).isEqualTo("Isaac Asimov");

        Page<Book> byCategory = bookRepository.search(null, science.getId(), PageRequest.of(0, 10));
        assertThat(byCategory.getTotalElements()).isEqualTo(1);
        assertThat(byCategory.getContent().get(0).getTitle()).isEqualTo("Brief History of Time");
    }

    private Category newCategory(String name) {
        Category category = new Category();
        category.setName(name);
        return category;
    }

    private Book newBook(String title, String author, String isbn, Category category) {
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setIsbn(isbn);
        book.setCategory(category);
        book.setQuantity(2);
        book.setAvailableCopies(2);
        book.setStatus(BookStatus.AVAILABLE);
        return book;
    }
}

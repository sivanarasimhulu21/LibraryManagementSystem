package com.library.management.web;

import com.library.management.model.Book;
import com.library.management.service.LibraryService;
import com.library.management.validator.BookValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

/**
 * CRUD + search + pagination + sorting + image upload for {@link Book} (Book module).
 */
@Controller
@RequestMapping("/books")
public class BookController {

    private static final Logger logger = LoggerFactory.getLogger(BookController.class);
    private static final String[] ALLOWED_IMAGE_TYPES = {"image/jpeg", "image/png", "image/gif", "image/webp"};

    private final LibraryService libraryService;
    private final BookValidator bookValidator;

    @Autowired
    public BookController(LibraryService libraryService, BookValidator bookValidator) {
        this.libraryService = libraryService;
        this.bookValidator = bookValidator;
    }

    @InitBinder("book")
    public void initBinder(WebDataBinder binder) {
        binder.addValidators(bookValidator);
        binder.setDisallowedFields("id");
    }

    @GetMapping
    public String list(@RequestParam(value = "keyword", required = false) String keyword,
                        @RequestParam(value = "categoryId", required = false) Integer categoryId,
                        @RequestParam(value = "page", defaultValue = "0") int page,
                        @RequestParam(value = "size", defaultValue = "10") int size,
                        @RequestParam(value = "sortBy", defaultValue = "title") String sortBy,
                        @RequestParam(value = "sortDir", defaultValue = "asc") String sortDir,
                        Model model) {

        Sort sort = Sort.by(sortDir.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC, sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Book> books = libraryService.searchBooks(keyword, categoryId, pageable);

        model.addAttribute("books", books);
        model.addAttribute("categories", libraryService.findAllCategories());
        model.addAttribute("keyword", keyword);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("sortDir", sortDir);
        return "books/bookList";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        Book book = new Book();
        model.addAttribute("book", book);
        model.addAttribute("categories", libraryService.findAllCategories());
        return "books/bookForm";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Integer id, Model model, RedirectAttributes redirectAttributes) {
        return libraryService.findBookById(id).map(book -> {
            model.addAttribute("book", book);
            model.addAttribute("categories", libraryService.findAllCategories());
            return "books/bookForm";
        }).orElseGet(() -> {
            redirectAttributes.addFlashAttribute("errorMessage", "Book not found");
            return "redirect:/books";
        });
    }

    @GetMapping("/{id}")
    public String view(@PathVariable Integer id, Model model, RedirectAttributes redirectAttributes) {
        return libraryService.findBookById(id).map(book -> {
            model.addAttribute("book", book);
            return "books/bookDetails";
        }).orElseGet(() -> {
            redirectAttributes.addFlashAttribute("errorMessage", "Book not found");
            return "redirect:/books";
        });
    }

    @PostMapping({"/new", "/{id}/edit"})
    public String save(@PathVariable(required = false) Integer id,
                        @org.springframework.validation.annotation.Validated @ModelAttribute("book") Book book,
                        BindingResult result,
                        @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
                        Model model,
                        HttpServletRequest request,
                        RedirectAttributes redirectAttributes) {

        if (id != null) {
            book.setId(id);
        }

        if (result.hasErrors()) {
            model.addAttribute("categories", libraryService.findAllCategories());
            return "books/bookForm";
        }

        try {
            if (imageFile != null && !imageFile.isEmpty()) {
                String storedFileName = storeImage(imageFile, request);
                book.setImagePath(storedFileName);
            } else if (id != null) {
                libraryService.findBookById(id).ifPresent(existing -> book.setImagePath(existing.getImagePath()));
            }
        } catch (IOException e) {
            logger.error("Failed to store uploaded book image", e);
            model.addAttribute("categories", libraryService.findAllCategories());
            model.addAttribute("uploadError", "Could not save the uploaded image. Please try again.");
            return "books/bookForm";
        }

        libraryService.saveBook(book);
        redirectAttributes.addFlashAttribute("successMessage", "Book \"" + book.getTitle() + "\" saved successfully");
        return "redirect:/books";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        libraryService.deleteBook(id);
        redirectAttributes.addFlashAttribute("successMessage", "Book deleted successfully");
        return "redirect:/books";
    }

    private String storeImage(MultipartFile imageFile, HttpServletRequest request) throws IOException {
        String contentType = imageFile.getContentType();
        boolean allowed = false;
        for (String type : ALLOWED_IMAGE_TYPES) {
            if (type.equalsIgnoreCase(contentType)) {
                allowed = true;
                break;
            }
        }
        if (!allowed) {
            throw new IOException("Unsupported image type: " + contentType);
        }

        String uploadDir = System.getProperty("catalina.base", System.getProperty("java.io.tmpdir")) + File.separator + "library-uploads";
        Path uploadPath = Path.of(uploadDir);
        Files.createDirectories(uploadPath);

        String originalName = imageFile.getOriginalFilename();
        String extension = (originalName != null && originalName.contains(".")) ? originalName.substring(originalName.lastIndexOf('.')) : "";
        String fileName = UUID.randomUUID() + extension;

        Path target = uploadPath.resolve(fileName);
        Files.copy(imageFile.getInputStream(), target);
        return fileName;
    }
}

package com.library.management.web;

import com.library.management.model.Category;
import com.library.management.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * CRUD for {@link Category} (Category module).
 */
@Controller
@RequestMapping("/categories")
public class CategoryController {

    private final LibraryService libraryService;

    @Autowired
    public CategoryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @InitBinder("category")
    public void initBinder(WebDataBinder binder) {
        binder.setDisallowedFields("id");
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("categories", libraryService.findAllCategories());
        return "categories/categoryList";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("category", new Category());
        return "categories/categoryForm";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Integer id, Model model, RedirectAttributes redirectAttributes) {
        return libraryService.findCategoryById(id).map(category -> {
            model.addAttribute("category", category);
            return "categories/categoryForm";
        }).orElseGet(() -> {
            redirectAttributes.addFlashAttribute("errorMessage", "Category not found");
            return "redirect:/categories";
        });
    }

    @PostMapping({"/new", "/{id}/edit"})
    public String save(@PathVariable(required = false) Integer id,
                        @org.springframework.validation.annotation.Validated @ModelAttribute("category") Category category,
                        BindingResult result,
                        RedirectAttributes redirectAttributes) {
        if (id != null) {
            category.setId(id);
        }
        if (result.hasErrors()) {
            return "categories/categoryForm";
        }
        libraryService.saveCategory(category);
        redirectAttributes.addFlashAttribute("successMessage", "Category \"" + category.getName() + "\" saved successfully");
        return "redirect:/categories";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            libraryService.deleteCategory(id);
            redirectAttributes.addFlashAttribute("successMessage", "Category deleted successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Cannot delete this category while books are still assigned to it");
        }
        return "redirect:/categories";
    }
}

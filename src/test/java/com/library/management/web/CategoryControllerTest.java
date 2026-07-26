package com.library.management.web;

import com.library.management.model.Category;
import com.library.management.service.LibraryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class CategoryControllerTest {

    @Mock
    private LibraryService libraryService;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        CategoryController controller = new CategoryController(libraryService);
        mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setViewResolvers((viewName, locale) -> (model, request, response) -> response.setStatus(200))
                .build();
    }

    @Test
    void list_returnsCategoryListView() throws Exception {
        Category fiction = new Category();
        fiction.setId(1);
        fiction.setName("Fiction");
        when(libraryService.findAllCategories()).thenReturn(Arrays.asList(fiction));

        mockMvc.perform(get("/categories"))
                .andExpect(status().isOk())
                .andExpect(view().name("categories/categoryList"))
                .andExpect(model().attributeExists("categories"));

        verify(libraryService).findAllCategories();
    }

    @Test
    void save_newCategory_redirectsToList() throws Exception {
        Category saved = new Category();
        saved.setId(2);
        saved.setName("Science");
        when(libraryService.saveCategory(any())).thenReturn(saved);

        mockMvc.perform(post("/categories/new")
                        .param("name", "Science")
                        .param("description", "Popular science books"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/categories"));

        verify(libraryService).saveCategory(any(Category.class));
    }

    @Test
    void editForm_whenCategoryMissing_redirectsWithError() throws Exception {
        when(libraryService.findCategoryById(99)).thenReturn(Optional.empty());

        mockMvc.perform(get("/categories/99/edit"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/categories"));
    }
}

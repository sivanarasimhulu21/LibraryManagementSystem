package com.library.management.repository;

import com.library.management.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Integer> {

    List<Category> findByNameContainingIgnoreCase(@Param("name") String name);

    List<Category> findAllByOrderByNameAsc();
}

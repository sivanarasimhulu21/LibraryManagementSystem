package com.library.management.repository;

import com.library.management.model.Librarian;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibrarianRepository extends JpaRepository<Librarian, Integer> {

    Librarian findByUsername(String username);

    boolean existsByUsername(String username);
}

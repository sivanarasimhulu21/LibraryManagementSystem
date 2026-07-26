package com.library.management.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * A staff account able to log in to the administration console
 * (equivalent of Vet in the original PetClinic domain).
 */
@Entity
@Table(name = "librarians")
public class Librarian extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @NotBlank(message = "Full name is required")
    @Size(max = 80)
    @Column(name = "full_name", nullable = false, length = 80)
    private String fullName;

    @NotBlank(message = "Username is required")
    @Size(min = 4, max = 40)
    @Column(name = "username", nullable = false, unique = true, length = 40)
    private String username;

    /** Stored as a SHA-256 hex digest, never in clear text. */
    @NotBlank(message = "Password is required")
    @Column(name = "password", nullable = false, length = 255)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false, length = 20)
    private LibrarianRole role = LibrarianRole.LIBRARIAN;

    @Column(name = "enabled", nullable = false)
    private boolean enabled = true;

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LibrarianRole getRole() {
        return role;
    }

    public void setRole(LibrarianRole role) {
        this.role = role;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    @Override
    public String toString() {
        return this.username;
    }
}

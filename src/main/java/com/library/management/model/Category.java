package com.library.management.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * A book category (equivalent of PetType in the original PetClinic domain).
 */
@Entity
@Table(name = "categories")
public class Category extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @NotBlank(message = "Category name is required")
    @Size(max = 80)
    @Column(name = "name", nullable = false, unique = true, length = 80)
    private String name;

    @Size(max = 255)
    @Column(name = "description", length = 255)
    private String description;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return this.name;
    }
}

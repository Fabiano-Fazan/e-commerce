package com.projetos.e_commerce.catalog.category;

public class DuplicateCategoryException extends RuntimeException {
    public DuplicateCategoryException(String name) {
        super("Category with name '" + name + "' already exists.");
    }
}

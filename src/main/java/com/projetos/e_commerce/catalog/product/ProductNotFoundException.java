package com.projetos.e_commerce.catalog.product;

import java.util.UUID;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(UUID id) {
        super("Product not found with ID: " + id);
    }
}
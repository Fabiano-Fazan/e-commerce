package com.projetos.e_commerce.catalog.category;

import java.util.UUID;

public class LinkedCategoryException extends RuntimeException {
    public LinkedCategoryException(UUID categoryId) {
        super("Cannot delete category with id '" + categoryId + "' because it is linked to other products.");
    }
}

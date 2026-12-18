package com.projetos.e_commerce.catalog;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public CategoryResponse create(CategoryRequest categoryRequest) {
       if (categoryRepository.existsByName(categoryRequest.name())) {
            throw new DuplicateCategoryException(categoryRequest.name());
        }
        Category category = Category.of(categoryRequest.name().trim(), categoryRequest.description().trim());
        Category savedCategory = categoryRepository.save(category);
        return CategoryResponse.from(savedCategory);
    }

    public List<CategoryResponse> findAll () {
        return categoryRepository.findAll().stream()
                .map(CategoryResponse::from)
                .toList();
    }

    public CategoryResponse findById (UUID id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));
        return CategoryResponse.from(category);
    }

    @Transactional
    public CategoryResponse update(UUID id, CategoryRequest categoryRequest) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));
        if (categoryRepository.existsByName(categoryRequest.name()) && !category.getName().equals(categoryRequest.name())) {
            throw new DuplicateCategoryException(categoryRequest.name());
        }
        category.setName(categoryRequest.name().trim());
        category.setDescription(categoryRequest.description().trim());
        Category updatedCategory = categoryRepository.save(category);
        return CategoryResponse.from(updatedCategory);
    }

    @Transactional
    public void delete(UUID id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));
        if (categoryRepository.existsByProducts_Id(id)) {
            throw new IllegalStateException("Cannot delete category with associated products.");
        }
        categoryRepository.delete(category);
    }
}

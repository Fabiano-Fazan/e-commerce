package com.projetos.e_commerce.catalog.category;

import com.projetos.e_commerce.catalog.LinkedCategoryException;
import com.projetos.e_commerce.catalog.product.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public CategoryService(CategoryRepository categoryRepository, ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public CategoryResponse create(CategoryRequest categoryRequest) {
        var categoryName = categoryRequest.name().trim();
        var  categoryDescription = categoryRequest.description() != null ? categoryRequest.description().trim() : null;
       if (categoryRepository.existsByName(categoryName)) {
            throw new DuplicateCategoryException(categoryName);
        }
        Category category = Category.of(categoryName, categoryDescription);
        return CategoryResponse.from(categoryRepository.save(category));
    }

    @Transactional(readOnly = true)
    public List<CategoryResponse> findAll () {
        return categoryRepository.findAll().stream()
                .map(CategoryResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public CategoryResponse findById (UUID id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));
        return CategoryResponse.from(category);
    }

    @Transactional
    public CategoryResponse update(UUID id, CategoryRequest categoryRequest) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));
        var categoryName = categoryRequest.name().trim();
        var categoryDescription = categoryRequest.description() != null ? categoryRequest.description().trim() : null;
        if (categoryRepository.existsByName(categoryName) && !category.getName().equals(categoryName)) {
            throw new DuplicateCategoryException(categoryName);
        }
        category.setName(categoryName);
        if (categoryDescription != null) {
            category.setDescription(categoryDescription);
        }
        return CategoryResponse.from(categoryRepository.save(category));
    }

    @Transactional
    public void delete(UUID id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));
        if (productRepository.existsByCategoryId(id)) {
            throw new LinkedCategoryException(id);
        }
        categoryRepository.delete(category);
    }
}

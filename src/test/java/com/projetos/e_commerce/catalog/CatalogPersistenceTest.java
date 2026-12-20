package com.projetos.e_commerce.catalog;

import com.projetos.e_commerce.TestcontainersConfiguration;
import com.projetos.e_commerce.catalog.category.Category;
import com.projetos.e_commerce.catalog.category.CategoryRepository;
import com.projetos.e_commerce.catalog.product.Product;
import com.projetos.e_commerce.catalog.product.ProductRepository;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;

import java.math.BigDecimal;
import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(TestcontainersConfiguration.class)
public class CatalogPersistenceTest {

    @Autowired
    CategoryRepository categoryRepository;

    @Autowired
    ProductRepository productRepository;

    @Autowired
    EntityManager entityManager;

    @Test
    void shouldSaveAndFindCategory() {
        Category category = Category.of("Electronics", "Electronic devices and gadgets");
        Category savedCategory = categoryRepository.save(category);
        entityManager.flush();
        entityManager.clear();
        Category foundCategory = categoryRepository.findById(savedCategory.getId()).orElseThrow();
        assertThat(foundCategory.getName()).isEqualTo("Electronics");
        assertThat(foundCategory.getId()).isNotNull();
    }

    @Test
    void shouldSaveAndFindProduct() {
        Category category1 = Category.of("Electronics", "Electronic devices");
        Category category2 = Category.of("higiene pessoal", "Produtos de higiene pessoal");
        Category savedCategory = categoryRepository.save(category1);
        Category savedCategory2 = categoryRepository.save(category2);
        Product p1 = Product.of("Notebook", BigDecimal.valueOf(1000), BigDecimal.valueOf(800), savedCategory);
        Product p2 = Product.of("Shampoo", BigDecimal.valueOf(20), BigDecimal.valueOf(10), savedCategory2);
        Product savedProduct = productRepository.save(p1);
        Product savedProduct2 = productRepository.save(p2);
        entityManager.flush();
        entityManager.clear();
        Product foundProduct = productRepository.findById(savedProduct.getId()).orElseThrow();
        Product foundProduct2 = productRepository.findById(savedProduct2.getId()).orElseThrow();
        assertThat(foundProduct.getName()).isEqualTo("Notebook");
        assertThat(foundProduct.getId()).isNotNull();
        assertThat(foundProduct2.getName()).isEqualTo("Shampoo");
        assertThat(foundProduct2.getId()).isNotNull();
    }

    @Test
    void shouldFindProductsByCategory() {
        Category c1 = Category.of("Electronics", "Electronic devices");
        Category c2 = Category.of("higiene pessoal", "Produtos");
        Category savedCategory1 = categoryRepository.save(c1);
        Category savedCategory2 = categoryRepository.save(c2);
        Product p1 = Product.of("Notebook", BigDecimal.valueOf(1000), BigDecimal.valueOf(800), savedCategory1);
        Product p2 = Product.of("Shampoo", BigDecimal.valueOf(20), BigDecimal.valueOf(10), savedCategory2);
        Product p3 = Product.of("Smartphone", BigDecimal.valueOf(500), BigDecimal.valueOf(400), savedCategory1);
        productRepository.save(p1);
        productRepository.save(p2);
        productRepository.save(p3);
        entityManager.flush();
        entityManager.clear();
        assertThat(productRepository.findByCategoryId(savedCategory1.getId())).hasSize(2);
        assertThat(productRepository.findByCategoryId(savedCategory2.getId())).hasSize(1);
        assertThat(productRepository.findByCategoryId(savedCategory1.getId()))
                .extracting(Product::getName)
                .containsExactlyInAnyOrder("Notebook", "Smartphone");
    }

    @Test
    void shouldChangeUpdatedAtWhenCategoryIsUpdated() {
        Category c1 = Category.of("Electronics", "Electronic devices");
        Category savedCategory1 = categoryRepository.save(c1);
        entityManager.flush();
        entityManager.clear();
        Category foundCategory = categoryRepository.findById(savedCategory1.getId()).orElseThrow();
        Instant updatedAtBeforeUpdate = foundCategory.getUpdatedAt();
        foundCategory.setName("Updated Electronics");
        entityManager.flush();
        entityManager.clear();
        Category reloaded = categoryRepository.findById(foundCategory.getId()).orElseThrow();
        assertThat(reloaded.getUpdatedAt()).isAfter(updatedAtBeforeUpdate);
    }

    @Test
    void shouldThrowExceptionWhenSavingCategoryWithSameName() {
        Category c1 = Category.of("Electronics", "Electronic devices");
        categoryRepository.save(c1);
        entityManager.flush();
        Category c2 = Category.of("Electronics", "Another description");
        assertThatThrownBy(() -> categoryRepository.saveAndFlush(c2))
                .isInstanceOf(DataIntegrityViolationException.class);
    }
}

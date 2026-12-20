package com.projetos.e_commerce.catalog.product;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
    Optional<Product> findByName(String name);
    List<Product> findByCategoryId(UUID categoryId);
    boolean existsByCategoryId(UUID categoryId);

}

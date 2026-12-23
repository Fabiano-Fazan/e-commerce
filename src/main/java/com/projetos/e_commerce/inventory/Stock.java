package com.projetos.e_commerce.inventory;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "stock")
public class Stock {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private Integer quantity = 0;

    @Column(name = "product_id", nullable = false, unique = true)
    private UUID productId;

    @Column(name = "created_at", nullable = false, updatable = false)
    private final Instant createdAt = Instant.now();

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt = Instant.now();

    protected Stock() {
    }

    private Stock(UUID productId) {
        this.productId = productId;
    }

    public static Stock of (UUID productId) {
        return new Stock(productId);

    }

    public Integer getQuantity() {
        return quantity;
    }

    public UUID getProductId() {
        return productId;
    }

    public UUID getId() {
        return id;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    @PreUpdate
    void onUpdate() {
        this.updatedAt = Instant.now();
    }

    public void increaseQuantity(int quantityToIncrease) {
        if (quantityToIncrease <= 0) {
            throw new IllegalArgumentException("The quantity must be positive");

        }
        this.quantity += quantityToIncrease;
    }

    public void decreaseQuantity(int quantityToDecrease) {
        if (quantityToDecrease <= 0) {
            throw new IllegalArgumentException("The quantity must be positive");
        }
        if (this.quantity - quantityToDecrease < 0) {
            throw new InsufficientStockException("The quantity cannot be bigger than quantity in stock");
        }
        this.quantity -= quantityToDecrease;
    }
}

package com.projetos.e_commerce.inventory;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "stock_movement")
public class StockMovement {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "product_id", nullable = false)
    private UUID productId;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private MovementType type;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private MovementOrigin origin;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal costPrice;

    @Column(name = "created_at", nullable = false, updatable = false)
    private final Instant createdAt = Instant.now();

    protected  StockMovement() {
    }

    private StockMovement(UUID productId,MovementType type, MovementOrigin origin, BigDecimal price, BigDecimal costPrice, Integer quantity) {
        this.productId = productId;
        this.type = type;
        this.origin = origin;
        this.price = price;
        this.costPrice = costPrice;
        this.quantity = quantity;
    }

public static StockMovement of (UUID productId,MovementType type, MovementOrigin origin, BigDecimal price, BigDecimal costPrice, Integer quantity) {
        if (price != null && price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("The price must be positive");
        }
        if (costPrice != null && costPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw  new IllegalArgumentException("The cost price must be positive");
        }

        return  new StockMovement(productId, type, origin, price, costPrice,quantity );
    }

    public UUID getProductId() {
        return productId;
    }

    public UUID getId() {
        return id;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public MovementType getType() {
        return type;
    }

    public MovementOrigin getOrigin() {
        return origin;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public BigDecimal getCostPrice() {
        return costPrice;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

}

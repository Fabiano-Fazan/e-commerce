package com.projetos.e_commerce.catalog.product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductRequest(
        @NotBlank @Size(max = 300) String name,
        @NotNull @Positive BigDecimal price,
        @NotNull @Positive BigDecimal costPrice,
        @NotNull UUID categoryId
) {}

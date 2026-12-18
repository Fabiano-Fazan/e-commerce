package com.projetos.e_commerce.catalog;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoryRequest(
       @NotBlank @Size(max = 100) String name,
       @Size(max = 200) String description
) {}

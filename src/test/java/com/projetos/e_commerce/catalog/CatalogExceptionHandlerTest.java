package com.projetos.e_commerce.catalog;

import com.projetos.e_commerce.TestcontainersConfiguration;
import com.projetos.e_commerce.catalog.category.CategoryRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
@WithMockUser
public class CatalogExceptionHandlerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CategoryRepository categoryRepository;

    private UUID id = UUID.randomUUID();


    @Test
    void shouldReturn400WhenIdIsNotUuid() throws  Exception {
        mockMvc.perform(get("/v1/products/invalid-uuid"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Invalid parameter type."));
    }

    @Test
    void shouldReturn404WhenProductNotFound() throws Exception {
        mockMvc.perform(get("/v1/products/" + id))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Product not found with ID: " + id));
    }

    @Test
    void shouldReturn400WhenRequestBodyIsInvalid() throws  Exception {
        mockMvc.perform(post("/v1/products").with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Invalid request body."));

    }

    @Test
    void shouldReturn409WhenCategoryNameIsDuplicated() throws   Exception {
        String name = "Electronics" + UUID.randomUUID();
        mockMvc.perform(post("/v1/categories").with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\": \"" + name + "\"}"))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/v1/categories").with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\": \"" + name + "\"}"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.message").value("Category with name '" + name + "' already exists."));
    }

    @Test
    void shouldReturn409WhenDeletingCategoryWithProducts() throws  Exception {
        String name = "Electronics" + UUID.randomUUID();
        mockMvc.perform(post("/v1/categories").with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\": \"" + name + "\"}"))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/v1/products").with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\": \"Smartphone\", \"categoryId\": \"" + categoryRepository.findByName(name).get().getId() + "\", \"costPrice\": 999.99, \"price\": 1299.99}"))
                .andExpect(status().isCreated());

        mockMvc.perform(delete("/v1/categories/" + categoryRepository.findByName(name).get().getId())
                        .with(csrf()))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.message").value("Cannot delete category with id '"
                        + categoryRepository.findByName(name).get().getId() + "' because it is linked to other products."));
    }

}

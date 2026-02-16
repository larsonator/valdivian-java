package com.larson.valdivian_java.product;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.larson.valdivian_java.product.dto.ProductRequestDTO;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {
  @Autowired
  private MockMvc mockMvc;

  @MockitoBean
  private ProductService productService;

  private final ObjectMapper objectMapper = new ObjectMapper();

  @Test
  void addProduct_shouldReturnProduct() throws Exception {
    ProductRequestDTO dto = new ProductRequestDTO();
    dto.setName("Test");
    dto.setDescription("Desc");
    dto.setPrice(BigDecimal.TEN);

    var response = new com.larson.valdivian_java.product.dto.ProductResponseDTO();
    response.setId(1L);
    response.setName(dto.getName());
    response.setDescription(dto.getDescription());
    response.setPrice(dto.getPrice());

    Mockito.when(productService.addProduct(any(ProductRequestDTO.class))).thenReturn(response);

    mockMvc.perform(post("/api/products")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(dto)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value(1L))
        .andExpect(jsonPath("$.name").value("Test"));
  }

  @Test
  void searchProducts_shouldReturnPage() throws Exception {
    var response = new com.larson.valdivian_java.product.dto.ProductResponseDTO();
    response.setId(1L);
    response.setName("Test");
    response.setDescription("Desc");
    response.setPrice(BigDecimal.TEN);
    Page<com.larson.valdivian_java.product.dto.ProductResponseDTO> page = new PageImpl<>(
        Collections.singletonList(response), PageRequest.of(0, 10), 1);
    Mockito.when(productService.searchProducts(anyString(), anyInt(), anyInt())).thenReturn(page);

    mockMvc.perform(get("/api/products?name=Test&page=0&size=10"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.content[0].name").value("Test"));
  }
}

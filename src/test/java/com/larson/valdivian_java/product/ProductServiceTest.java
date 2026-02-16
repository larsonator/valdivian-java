package com.larson.valdivian_java.product;

import com.larson.valdivian_java.product.dto.ProductRequestDTO;
import com.larson.valdivian_java.product.dto.ProductResponseDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class ProductServiceTest {
  @Mock
  private ProductRepository productRepository;

  @InjectMocks
  private ProductService productService;

  @BeforeEach
  void setUp() {
    MockitoAnnotations.openMocks(this);
  }

  @Test
  void addProduct_shouldReturnSavedProduct() {
    ProductRequestDTO dto = new ProductRequestDTO();
    dto.setName("Test");
    dto.setDescription("Desc");
    dto.setPrice(BigDecimal.TEN);

    Product saved = new Product();
    saved.setId(1L);
    saved.setName(dto.getName());
    saved.setDescription(dto.getDescription());
    saved.setPrice(dto.getPrice());

    when(productRepository.save(any(Product.class))).thenReturn(saved);

    ProductResponseDTO result = productService.addProduct(dto);
    assertEquals(saved.getId(), result.getId());
    assertEquals(saved.getName(), result.getName());
    assertEquals(saved.getDescription(), result.getDescription());
    assertEquals(saved.getPrice(), result.getPrice());
  }

  @Test
  void searchProducts_shouldReturnPage() {
    Product product = new Product();
    product.setId(1L);
    product.setName("Test");
    product.setDescription("Desc");
    product.setPrice(BigDecimal.TEN);
    Page<Product> page = new PageImpl<>(Collections.singletonList(product));
    when(productRepository.findByNameContainingIgnoreCase(anyString(), any(Pageable.class))).thenReturn(page);

    Page<ProductResponseDTO> result = productService.searchProducts("Test", 0, 10);
    assertEquals(1, result.getTotalElements());
    assertEquals("Test", result.getContent().get(0).getName());
  }
}

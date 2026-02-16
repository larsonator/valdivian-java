package com.larson.valdivian_java.product;

import com.larson.valdivian_java.product.dto.ProductRequestDTO;
import com.larson.valdivian_java.product.dto.ProductResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
  private final ProductRepository productRepository;

  @Autowired
  public ProductService(ProductRepository productRepository) {
    this.productRepository = productRepository;
  }

  public ProductResponseDTO addProduct(ProductRequestDTO dto) {
    Product product = new Product();
    product.setName(dto.getName());
    product.setDescription(dto.getDescription());
    product.setPrice(dto.getPrice());
    Product saved = productRepository.save(product);
    return toResponseDTO(saved);
  }

  public Page<ProductResponseDTO> searchProducts(String name, int page, int size) {
    Pageable pageable = PageRequest.of(page, size);
    return productRepository.findByNameContainingIgnoreCase(name, pageable)
        .map(this::toResponseDTO);
  }

  private ProductResponseDTO toResponseDTO(Product product) {
    ProductResponseDTO dto = new ProductResponseDTO();
    dto.setId(product.getId());
    dto.setName(product.getName());
    dto.setDescription(product.getDescription());
    dto.setPrice(product.getPrice());
    return dto;
  }
}

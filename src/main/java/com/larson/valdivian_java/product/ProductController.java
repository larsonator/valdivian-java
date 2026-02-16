package com.larson.valdivian_java.product;

import com.larson.valdivian_java.product.dto.ProductRequestDTO;
import com.larson.valdivian_java.product.dto.ProductResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {
  private final ProductService productService;

  @Autowired
  public ProductController(ProductService productService) {
    this.productService = productService;
  }

  @PostMapping
  public ProductResponseDTO addProduct(@RequestBody ProductRequestDTO dto) {
    return productService.addProduct(dto);
  }

  @GetMapping
  public Page<ProductResponseDTO> searchProducts(
      @RequestParam(defaultValue = "") String name,
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "10") int size) {
    return productService.searchProducts(name, page, size);
  }
}

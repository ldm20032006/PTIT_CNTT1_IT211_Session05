package org.example.b3.controller;

import lombok.RequiredArgsConstructor;
import org.example.b3.entity.Product;
import org.example.b3.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductService productService;
    @GetMapping
    public ResponseEntity<List<Product>> findAll() {
        return ResponseEntity.ok(productService.findAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Product> findById(@PathVariable Long id) {
        Product product = productService.findById(id);
        if (product == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(product);
    }
    @PostMapping
    public ResponseEntity<?> save(@RequestBody Product product) {
        if(product.getName() == null || product.getName().equals("")) {
            return new ResponseEntity<>("Product name cannot be empty", HttpStatus.BAD_REQUEST);
        }
        if (product.getPrice() < 0) {
            return new ResponseEntity<>("Price cannot be negative", HttpStatus.BAD_REQUEST);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.save(product));
    }
}

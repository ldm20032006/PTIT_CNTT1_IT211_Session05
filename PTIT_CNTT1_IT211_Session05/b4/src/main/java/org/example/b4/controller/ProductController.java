package org.example.b4.controller;

import lombok.RequiredArgsConstructor;
import org.example.b4.entity.Product;
import org.example.b4.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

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
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id,@RequestBody Product product) {
        Product product1 = productService.findById(id);
        if (product1 == null) {
            return ResponseEntity.notFound().build();
        }
        if(product.getName() == null || product.getName().equals("")) {
            return new ResponseEntity<>("Product name cannot be empty", HttpStatus.BAD_REQUEST);
        }
        if (product.getPrice() < 0) {
            return new ResponseEntity<>("Price cannot be negative", HttpStatus.BAD_REQUEST);
        }
        product1.setName(product.getName());
        product1.setPrice(product.getPrice());
        return ResponseEntity.ok(productService.save(product1));
    }
    @PatchMapping("/{id}")
    public ResponseEntity<Product> patch(@PathVariable Long id, @RequestBody Map<String,Object> map) {
        Product product = productService.findById(id);
        if (product == null) {
            return ResponseEntity.notFound().build();
        }
        if (map.containsKey("name")) {
            product.setName((String) map.get("name"));
        }

        if (map.containsKey("price")) {
            product.setPrice(Double.parseDouble(map.get("price").toString()));
        }
        return ResponseEntity.ok(productService.save(product));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        Product product = productService.findById(id);
        if (product == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}

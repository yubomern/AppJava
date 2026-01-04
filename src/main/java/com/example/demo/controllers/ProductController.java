package com.example.demo.controllers;


import com.example.demo.dtos.products.ProductDtos;
import com.example.demo.models.Category;
import com.example.demo.models.Product;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.service.FileUploadService;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/Api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private FileUploadService fileUploadService;

    // Get all products
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // Get product by ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return productService.getProductById(id)
                .map(product -> ResponseEntity.ok(product))
                .orElse(ResponseEntity.notFound().build());
    }

    // Create product
    @PostMapping
    public Product createProduct(@RequestBody ProductDtos product) {
        Product prod  = new Product();
        Category ct = categoryRepository.findById(product.getCategory_id()).orElseThrow();
        prod.setCategory(ct);
        prod.setProdName(product.getProdName());
        prod.setSerie(prod.getSerie());
        prod.setSerialNumber(prod.getSerialNumber());
        prod.setDescription(product.getDescription());
        prod.setType(product.getType());
        prod.setLigneNumber(product.getLigneNumber());
        prod.setLigne12(product.getLigne12());
        prod.setReference(product.getReference());
        return productService.createProduct(prod);
    }

    // Update product
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        Product updatedProduct = productService.updateProduct(id, product);
        return updatedProduct != null ? ResponseEntity.ok(updatedProduct) : ResponseEntity.notFound().build();
    }

    // Delete product
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    // Upload a single image for product
    @PostMapping("/{id}/upload")
    public ResponseEntity<String> uploadFile(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        try {
            String fileName = fileUploadService.uploadFile(file);
            // Optionally, attach image to product here
            return ResponseEntity.ok("File uploaded successfully: " + fileName);
        } catch (IOException e) {
            return ResponseEntity.status(500).body("File upload failed: " + e.getMessage());
        }
    }

    // Upload multiple images for product
    @PostMapping("/{id}/uploadMultiple")
    public ResponseEntity<String> uploadMultipleFiles(@PathVariable Long id, @RequestParam("files") MultipartFile[] files) {
        try {
            for (MultipartFile file : files) {
                fileUploadService.uploadFile(file);
                // Optionally, save each image reference to ProductImage table
            }
            return ResponseEntity.ok("Files uploaded successfully.");
        } catch (IOException e) {
            return ResponseEntity.status(500).body("File upload failed: " + e.getMessage());
        }
    }
}


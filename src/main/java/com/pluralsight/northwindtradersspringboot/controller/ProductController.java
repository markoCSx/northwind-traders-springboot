package com.pluralsight.northwindtradersspringboot.controller;

import com.pluralsight.northwindtradersspringboot.model.Product;
import com.pluralsight.northwindtradersspringboot.service.ProductService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;

    @Autowired
    public ProductController (ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts () {
        List<Product> products = this.productService.getAllProducts();
        return ResponseEntity.status(HttpStatus.OK).body(products);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById (@PathVariable Long id) {
        Product productById = null;
        try {
            productById = this.productService.getProductById(id);
        }
        catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(productById);
    }

    @PostMapping
    public ResponseEntity<Product> addNewProduct (@RequestBody Product newProduct) {
        if (newProduct.getProductId() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        if (this.productService.existsByName(newProduct.getName())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "That name already exists.");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(this.productService.addNewProduct(newProduct));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProductById (@RequestBody Product updatedProduct, @PathVariable Long id) {
        if (updatedProduct.getProductId() != null){
            if (!updatedProduct.getProductId().equals(id)){
                return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
            }
        }

        Product productById = null;
        try {
            productById = this.productService.updateProduct(updatedProduct, id);
        }
        catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        return ResponseEntity.status(HttpStatus.OK).body(productById);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProductById (@PathVariable Long id){
        try {
            this.productService.deleteProductById(id);
        }
        catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }


}

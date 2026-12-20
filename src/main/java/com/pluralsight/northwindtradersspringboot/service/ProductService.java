package com.pluralsight.northwindtradersspringboot.service;

import com.pluralsight.northwindtradersspringboot.model.Product;
import com.pluralsight.northwindtradersspringboot.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService (ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts () {
        return this.productRepository.findAll();
    }

    public Product getProductById (Long id) {
        Product productById = this.productRepository.findById(id).orElse(null);
        if (productById == null) {
            throw new EntityNotFoundException("ID not found");
        }
        return productById;
    }

    public Product addNewProduct (Product newProduct) {
        return this.productRepository.save(newProduct);
    }

    public Product updateProduct (Product updatedProduct, Long id) {
        Product originalProduct = this.productRepository.findById(id).orElse(null);
        if (originalProduct == null) {
            throw new EntityNotFoundException("ID not found");
        }
        originalProduct.setPrice(updatedProduct.getPrice());

        return this.productRepository.save(originalProduct);
    }

    public void deleteProductById (Long id) {
        Product productById = this.productRepository.findById(id).orElse(null);
        if (productById == null) {
            throw new EntityNotFoundException("ID not found");
        }
        this.productRepository.delete(productById);
    }

    public boolean existsByName(String name) {
        return this.productRepository.findByNameContainingIgnoreCase(name);
    }
}

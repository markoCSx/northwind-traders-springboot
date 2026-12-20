package com.pluralsight.northwindtradersspringboot.service;

import com.pluralsight.northwindtradersspringboot.model.Product;
import com.pluralsight.northwindtradersspringboot.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;


import java.math.BigDecimal;
import java.util.List;


@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final DiscountService discountService;

    public ProductService (ProductRepository productRepository,
                           StandardDiscountService discountService) {
        this.productRepository = productRepository;
        this.discountService = discountService;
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

    public List<Product> findByCategoryContainingIgnoreCase (String category) {
        List<Product> productsWithinCategory = this.productRepository.findAll().stream()
                .filter(i -> i.getCategory().toLowerCase().contains(category))
                .toList();

        if (productsWithinCategory.isEmpty()) {
            throw new EntityNotFoundException("ID not found");
        }
        return productsWithinCategory;
    }

    public List<Product> findByPriceBetween (BigDecimal minPrice, BigDecimal maxPrice) {
        List<Product> productsWithinPrices = this.productRepository.findAll().stream()
                .filter(i -> i.getPrice().compareTo(minPrice) >= 0)
                .filter(i -> i.getPrice().compareTo(maxPrice) <= 0)
                .toList();

        if (productsWithinPrices.isEmpty()) {
            throw new EntityNotFoundException("ID not found");
        }
        return productsWithinPrices;
    }
}

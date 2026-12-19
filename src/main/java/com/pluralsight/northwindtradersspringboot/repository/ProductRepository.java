package com.pluralsight.northwindtradersspringboot.repository;

import com.pluralsight.northwindtradersspringboot.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategoryContainingIgnoreCase(String category);

    List<Product> findByPriceBetween(BigDecimal priceBefore, BigDecimal priceAfter);

    List<Product> findByNameContainingIgnoreCase(String name);


}

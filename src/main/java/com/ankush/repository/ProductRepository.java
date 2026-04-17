package com.ankush.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ankush.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}

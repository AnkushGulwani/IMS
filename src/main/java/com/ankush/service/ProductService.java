package com.ankush.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ankush.model.Product;
import com.ankush.repository.ProductRepository;

@Service
public class ProductService {
	@Autowired
	public ProductRepository repo;

	public Product addProd(Product prod) {
		return repo.save(prod);
	}

	public void deleteProduct(Long id) {
		repo.deleteById(id);
	}

	public List<Product> getAllProducts() {
		return repo.findAll();
	}

	public Product updateProducts(Long id, Product updateProduct) {
		Product product = repo.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));

		product.setQuantity(updateProduct.getQuantity());

		return repo.save(product);

	}
}

package com.ankush.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ankush.model.Product;
import com.ankush.service.ProductService;

@RestController
@RequestMapping("/api")
public class ProductController {

	@Autowired 
	public ProductService service;
	
	@PostMapping
	public Product addProd(@RequestBody Product prod) {
		return service.addProd(prod);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
		service.deleteProduct(id);
		return ResponseEntity.ok("Product deleted successfully");
	}
	
	@GetMapping
	public List<Product> getAllProd(){
		return service.getAllProducts();
	}
	
	@PutMapping("/{id}")
	public Product updateProd(@PathVariable Long id, @RequestBody Product updatedProd) {
	    return service.updateProducts(id, updatedProd);
	}
	
	
	
}

package com.study.store.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.study.store.Product;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {
	
	private final List<Product> products = List.of(
		new Product(1L, "Mechanical Keyboard", 120000),
		new Product(2L, "Wireless Mouse", 65000),
		new Product(3L, "USB-C Hub", 45000)
	);
	
	@GetMapping
	public List<Product> getAllProducts() {
		return products;
	}
	
	@GetMapping("/{id}")
	public Product getProductById(@PathVariable Long id) {
		return products.stream()
				.filter(p -> p.id.equals(id))
				.findFirst()
				.orElseThrow(() -> new RuntimeException("Product not found: " + id));
	}
}

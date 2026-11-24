package com.study.store.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import jakarta.persistence.Entity;

import com.study.store.entity.Product;
import com.study.store.repository.ProductRepository;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {
	
	private final ProductRepository productRepository;
	
	public ProductController(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}
	
	@GetMapping
	public List<Product> getAllProducts() {
		return productRepository.findAll();
	}
	
	@GetMapping("/{id}")
	public Product getProductById(@PathVariable Long id) {
		return productRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Product not found: " + id));
	}
	
	static class UploadRequest {
		private String name;
		private int price;
		
		public UploadRequest(){}
		public UploadRequest(String name, int price) {
			this.name = name;
			this.price = price;
		}
		
		public String getName() { return name; }
		public int getPrice() { return price; }
		
		public void setName(String name) { this.name = name; }
		public void setPrice(int price) { this.price = price; }
	}
	
	@PostMapping("/upload")
	public void addProduct(@RequestBody UploadRequest uploadRequest) {
		System.out.println("upload request. name=" + uploadRequest.getName() + 
				", price=" + uploadRequest.getPrice());
		
		Product new_product = new Product(uploadRequest.getName(), uploadRequest.getPrice());
		
		productRepository.save(new_product);
	}
}

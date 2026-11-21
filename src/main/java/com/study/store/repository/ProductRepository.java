package com.study.store.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.study.store.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

}

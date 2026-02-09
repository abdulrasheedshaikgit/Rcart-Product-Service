package com.rcart.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rcart.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {
	
	public Product findProductByProductCategory(String category);

}

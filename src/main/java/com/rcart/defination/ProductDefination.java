package com.rcart.defination;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.rcart.dto.ProductDTO;
import com.rcart.exception.NoRecordFoundException;
import com.rcart.exception.ProductBodyShouldNotBeNull;
import com.rcart.exception.ProductIdShouldNotBeNull;
import com.rcart.model.Product;

@RequestMapping("/api")
public interface ProductDefination {
	
	@PostMapping("/addProduct")
	public ResponseEntity saveProduct(@RequestBody ProductDTO product) throws ProductBodyShouldNotBeNull;
	
	@GetMapping("/getProduct/{id}")
	public ResponseEntity getProductById(@PathVariable Integer id) throws ProductBodyShouldNotBeNull;

	@GetMapping("/getProduct")
	public ResponseEntity getProductByCategory(@RequestParam(value = "category") String category )throws ProductBodyShouldNotBeNull;
	
	@PutMapping("/updateProduct/{id}")
	public ResponseEntity updateProduct(@PathVariable("id") Integer id,@RequestBody ProductDTO p) throws ProductIdShouldNotBeNull,NoRecordFoundException;
	
	@DeleteMapping("/deleteById/{id}")
	public ResponseEntity deleteById(@PathVariable("id") Integer id) throws NoRecordFoundException;

}

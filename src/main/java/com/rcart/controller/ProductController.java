package com.rcart.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.rcart.defination.ProductDefination;
import com.rcart.dto.ProductDTO;
import com.rcart.exception.NoRecordFoundException;
import com.rcart.exception.ProductBodyShouldNotBeNull;
import com.rcart.exception.ProductIdShouldNotBeNull;
import com.rcart.model.Product;
import com.rcart.service.ProductService;

@RestController
public class ProductController implements ProductDefination {
	
	@Autowired
	private ProductService productService;
	
	@Override
	public ResponseEntity saveProduct(ProductDTO product) throws ProductBodyShouldNotBeNull
	{
		ProductDTO p=productService.saveProduct(product);
		return new ResponseEntity(p,HttpStatusCode.valueOf(200));
	}
	
	@Override
	public ResponseEntity getProductById(Integer id) throws ProductBodyShouldNotBeNull  {
		return new ResponseEntity(productService.getProductById(id),HttpStatusCode.valueOf(200));
	}

	@Override
	public ResponseEntity getProductByCategory(String category) throws ProductBodyShouldNotBeNull {
		// TODO Auto-generated method stub
		return new ResponseEntity(productService.getProductByCategory(category),HttpStatusCode.valueOf(200));
	}

	@Override
	public ResponseEntity updateProduct(Integer id, ProductDTO p) throws ProductIdShouldNotBeNull,NoRecordFoundException
	{
		return new ResponseEntity(productService.updateProductById(id, p),HttpStatusCode.valueOf(200));
	}

	@Override
	public ResponseEntity deleteById(Integer id) throws NoRecordFoundException {
		
		productService.deleteById(id);
		return new ResponseEntity(HttpStatusCode.valueOf(204));
	}
	
	

}

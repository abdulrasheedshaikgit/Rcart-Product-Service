package com.rcart.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ProductEntireException {
	
@ExceptionHandler(value = ProductBodyShouldNotBeNull.class)
public ProductException productBodyShouldNotBeNull(ProductBodyShouldNotBeNull productBodyShouldNotBeNull)
{
	ProductException exp = new ProductException();
	exp.setStatus(403);
	exp.setMessage(productBodyShouldNotBeNull.getMessage());
	return exp;
}
}

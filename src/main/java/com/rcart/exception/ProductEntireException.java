package com.rcart.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ProductEntireException {
	
@ExceptionHandler(value = ProductBodyShouldNotBeNull.class)
@ResponseStatus(HttpStatus.BAD_REQUEST)
public ProductException productBodyShouldNotBeNull(ProductBodyShouldNotBeNull productBodyShouldNotBeNull)
{
	ProductException exp = new ProductException();
	exp.setStatus(403);
	exp.setMessage(productBodyShouldNotBeNull.getMessage());
	return exp;
}

@ExceptionHandler(value = ProductIdShouldNotBeNull.class)
@ResponseStatus(HttpStatus.BAD_REQUEST)
public ProductException productIdShouldNotBeNull(ProductIdShouldNotBeNull productIdShouldNotBeNull)
{
	ProductException exp = new ProductException();
	exp.setStatus(400);
	exp.setMessage(productIdShouldNotBeNull.getMessage());
	return exp;
}

@ExceptionHandler(value = NoRecordFoundException.class)
@ResponseStatus(HttpStatus.BAD_REQUEST)
public ProductException noRecordFoundException(NoRecordFoundException noRecordFoundException)
{
	ProductException exp = new ProductException();
	
	    exp.setMessage(noRecordFoundException.getMessage());
	    exp.setStatus(400);
	 	return exp;
}
}

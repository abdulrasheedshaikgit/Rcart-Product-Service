package com.rcart.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.rcart.exception.ProductBodyShouldNotBeNull;
import com.rcart.model.Product;
import com.rcart.repository.ProductRepository;

@Component
public class ProductService {
	
	@Autowired
	private ProductRepository productRepository;

	public Product saveProduct(Product product) throws ProductBodyShouldNotBeNull{
		if(product!=null)
		{
			if(product.getDealerDetails()!=null)
			{
				productRepository.save(product);
			}
			else
			{
				throw new ProductBodyShouldNotBeNull("Dealer id Should Not Be Null");
			}
		}
		else
			throw new ProductBodyShouldNotBeNull("Product Body Should Not Be Null");
		return null;
	}
	
	public Optional<Product> getProductById(Integer id) throws ProductBodyShouldNotBeNull
	{
		if(id==null)
		{
			throw new ProductBodyShouldNotBeNull("Dealer id Should Not Be Null");
		}
		else
			return productRepository.findById(id);
	}
	
	public Product getProductByCategory(String category) throws ProductBodyShouldNotBeNull
	{
		if(category == null)
		{
			throw new ProductBodyShouldNotBeNull("Dealer id Should Not Be Null");
		}
		else
			return productRepository.findProductByProductCategory(category);
	}

}

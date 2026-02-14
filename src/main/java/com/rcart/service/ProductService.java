package com.rcart.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.rcart.exception.NoRecordFoundException;
import com.rcart.exception.ProductBodyShouldNotBeNull;
import com.rcart.exception.ProductIdShouldNotBeNull;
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
				return productRepository.save(product);
			}
			else
			{
				throw new ProductBodyShouldNotBeNull("Dealer id Should Not Be Null");
			}
		}
		else
			throw new ProductBodyShouldNotBeNull("Product Body Should Not Be Null");
	}
	
	public Product getProductById(Integer id) throws ProductBodyShouldNotBeNull
	{
		if(id==null)
		{
			throw new ProductBodyShouldNotBeNull("Dealer id Should Not Be Null");
		}
		else
		{
			Optional<Product> product = productRepository.findById(id);
			return product.get();
		}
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

	public Product updateProductById(Integer id,Product product) throws ProductIdShouldNotBeNull,NoRecordFoundException
	{
		if(id==null)
		{
			throw new ProductIdShouldNotBeNull("Product Id Should Not Be Null");
		}
		else
		{
			 Optional<Product> productFromDb=productRepository.findById(id);
			 if(productFromDb.isEmpty())
			 {
				 throw new NoRecordFoundException("No Records Present in DB");
			 }
			 else
			 {
				 Product p = productFromDb.get();
				 p.setAddedDate(product.getAddedDate());
				 p.setDealerDetails(product.getDealerDetails());
				 p.setProductCategory(product.getProductCategory());
				 p.setProductName(product.getProductName());
				 p.setQuantity(product.getQuantity());
				 return productRepository.save(p);
			 }
		}
	}
	
	public void deleteById(Integer id) throws NoRecordFoundException
	{
		Optional<Product> productFromDb=productRepository.findById(id);
		if(productFromDb.isPresent())
		{
			productRepository.deleteById(id);
		}
		else
			throw new NoRecordFoundException("No Recors with id:"+id +" Present in DB");
			
	}
}

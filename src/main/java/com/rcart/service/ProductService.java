package com.rcart.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.rcart.dto.ProductDTO;
import com.rcart.exception.NoRecordFoundException;
import com.rcart.exception.ProductBodyShouldNotBeNull;
import com.rcart.exception.ProductIdShouldNotBeNull;
import com.rcart.model.Product;
import com.rcart.repository.ProductRepository;

@Component
public class ProductService {
	
	@Autowired
	private ProductRepository productRepository;

	public ProductDTO saveProduct(ProductDTO productDTO) throws ProductBodyShouldNotBeNull{
		if(productDTO!=null)
		{
			Product product = convertProductDTOToProduct(productDTO);
			if(product.getDealerDetails()!=null)
			{
				Product receivedProduct = productRepository.save(product);
				return convertProductToProductDTO(receivedProduct);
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

	public ProductDTO updateProductById(Integer id,ProductDTO product) throws ProductIdShouldNotBeNull,NoRecordFoundException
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
				 p.setAddedDate(product.addedDate());
				 p.setDealerDetails(product.dealerDetails());
				 p.setProductCategory(product.productCategory());
				 p.setProductName(product.productName());
				 p.setQuantity(product.quantity());
				 Product updatedProduct = productRepository.save(p);
				 return convertProductToProductDTO(updatedProduct);			 }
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
	
	public Product convertProductDTOToProduct(ProductDTO productDto)
	{
		Product p = new Product();
		p.setProductName(productDto.productName());
		p.setAddedDate(productDto.addedDate());
		p.setDealerDetails(productDto.dealerDetails());
		p.setPrice(productDto.price());
		p.setProductCategory(productDto.productCategory());
		p.setQuantity(productDto.quantity());
		return p;
		
	}
	public ProductDTO convertProductToProductDTO(Product product)
	{
		ProductDTO productDTO = new ProductDTO(product.getId(),product.getProductName(),product.getProductCategory(),product.getQuantity(),product.getAddedDate(),product.getDealerDetails(),product.getPrice());
		return productDTO;
	}
}

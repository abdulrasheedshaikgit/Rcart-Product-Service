package com.rcart;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import java.util.Date;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.rcart.dto.ProductDTO;
import com.rcart.exception.ProductBodyShouldNotBeNull;
import com.rcart.model.Product;
import com.rcart.repository.ProductRepository;
import com.rcart.service.ProductService;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {
	
	@Mock
	private ProductRepository productRepository;

	@InjectMocks
	public ProductService productService;
	
	
	public Product setup() throws ProductBodyShouldNotBeNull
	{
		Product p=new Product(1,"Test Dealer","Test Dealer",5,new Date(),"Test Product",685D);
		return p;
	}
	
	@Test
	public void addProductTest() throws ProductBodyShouldNotBeNull {
		Product p =setup();
		when(productRepository.save(p)).thenReturn(p);
		ProductDTO p1=productService.saveProduct(productService.convertProductToProductDTO(p));
		assertNotNull(p1);
		assertEquals(p.getDealerDetails(), p1.dealerDetails());

	}
	
	@Test
	public void getProductById() throws ProductBodyShouldNotBeNull {
		Product p =setup();
		when(productRepository.findById(p.getId())).thenReturn(Optional.of(p));
		Product p1=productService.getProductById(p.getId());
		assertNotNull(p1);
		assertEquals(p.getId(), p1.getId());

	}
	@Test
	public void getProductByByCategory() throws ProductBodyShouldNotBeNull {
		Product p =setup();
		when(productRepository.findProductByProductCategory(p.getProductCategory())).thenReturn(p);
		Product p1=productService.getProductByCategory(p.getProductCategory());
		assertNotNull(p1);
		assertEquals(p.getId(), p1.getId());

	}
	
}

package com.flipkart.service;

import java.util.List;

import com.flipkart.dto.request.AddProductDeatailsRequestDTO;
import com.flipkart.dto.response.AddProductsDetailsResponseDTO;
import com.flipkart.dto.response.ProductDetailsResponseDTO;

public interface ProductService {

	public AddProductsDetailsResponseDTO addProduct(AddProductDeatailsRequestDTO requestDTO);
	
	public List<ProductDetailsResponseDTO> getAllProducts();
}

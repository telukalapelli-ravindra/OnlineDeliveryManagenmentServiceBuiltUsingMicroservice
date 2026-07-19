package com.flipkart.controllers;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flipkart.dto.request.AddProductDeatailsRequestDTO;
import com.flipkart.dto.response.AddProductsDetailsResponseDTO;
import com.flipkart.dto.response.ProductDetailsResponseDTO;
import com.flipkart.service.ProductService;



@RestController
@RequestMapping("/product")
public class ProductsController {

	@Autowired
	ProductService productService;
	
	@PostMapping("/add")
	private AddProductsDetailsResponseDTO addProduct(@RequestBody AddProductDeatailsRequestDTO requestDto) {
		
		return productService.addProduct(requestDto);
	}
	
	@GetMapping("/allProducts")
	private List<ProductDetailsResponseDTO> getAllProducts(){
		
		return productService.getAllProducts();
		
	}
}

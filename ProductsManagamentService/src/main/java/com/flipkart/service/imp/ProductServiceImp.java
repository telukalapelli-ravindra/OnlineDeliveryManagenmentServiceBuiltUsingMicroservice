package com.flipkart.service.imp;



import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flipkart.dto.request.AddProductDeatailsRequestDTO;
import com.flipkart.dto.response.AddProductsDetailsResponseDTO;
import com.flipkart.dto.response.ProductDetailsResponseDTO;
import com.flipkart.entity.ProductsDetails;
import com.flipkart.repository.ProductsRepository;
import com.flipkart.service.ProductService;

@Service
public class ProductServiceImp implements ProductService{
	
	@Autowired
	private ProductsRepository productRepo;
	
	private static Logger logger=LoggerFactory.getLogger(ProductServiceImp.class);
	
	@Override
	public AddProductsDetailsResponseDTO addProduct(AddProductDeatailsRequestDTO requestDTO) {
		
		ProductsDetails product=new ProductsDetails();
		
		BeanUtils.copyProperties(requestDTO, product);
		
		logger.debug("DTO is Copied to ProductEntity:{}",product);
		
		ProductsDetails savedProductDetails = productRepo.save(product);
		
		AddProductsDetailsResponseDTO responseDto=new AddProductsDetailsResponseDTO();
		
		BeanUtils.copyProperties(savedProductDetails, responseDto);
		
		return responseDto;
	}

	@Override
	public List<ProductDetailsResponseDTO> getAllProducts() {
		
		List<ProductsDetails> listOfProducts = productRepo.findAll();
		
		List<ProductDetailsResponseDTO> listProductResponseDto = listOfProducts.stream()
			.map(product -> {
				
				ProductDetailsResponseDTO responseDto=new ProductDetailsResponseDTO();
				BeanUtils.copyProperties(product, responseDto);
				
				return responseDto;
					
			}).toList();
			
			
			
		
		return listProductResponseDto;
	}

}

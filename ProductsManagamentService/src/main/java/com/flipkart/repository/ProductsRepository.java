package com.flipkart.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flipkart.entity.ProductsDetails;

public interface ProductsRepository extends JpaRepository<ProductsDetails, Integer>{

}

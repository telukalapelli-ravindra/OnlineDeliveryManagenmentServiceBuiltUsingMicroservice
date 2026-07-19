package com.flipkart.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flipkart.entity.Orders;

public interface OrdersRepository extends JpaRepository<Orders, Integer> {

}

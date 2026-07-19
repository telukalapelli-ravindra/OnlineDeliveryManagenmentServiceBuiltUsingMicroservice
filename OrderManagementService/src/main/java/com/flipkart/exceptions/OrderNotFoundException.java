package com.flipkart.exceptions;


public class OrderNotFoundException extends RuntimeException{

	public OrderNotFoundException() {
		
		super("Order for give id is not found");
		
	}
	
}

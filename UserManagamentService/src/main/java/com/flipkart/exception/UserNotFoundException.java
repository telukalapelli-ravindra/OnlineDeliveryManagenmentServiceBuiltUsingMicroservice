package com.flipkart.exception;

public class UserNotFoundException extends RuntimeException{

	public UserNotFoundException() {
		
		super("UserDetails not Found given useerId");
	}
}

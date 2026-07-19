package com.flipkart.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flipkart.entity.dto.request.UserSignUpDTO;
import com.flipkart.entity.dto.response.UserResponseDTO;
import com.flipkart.entity.dto.response.UserSignUpResponseDTO;
import com.flipkart.service.interfaces.UserDetailsService;




@RestController
@RequestMapping("/user")
public class UserDetailsController {

	@Autowired
	private UserDetailsService userService;
	
	@PostMapping("/signup")
	private UserSignUpResponseDTO signUp(@RequestBody UserSignUpDTO requestDto) {
		
		System.out.println(requestDto.getEmailId());
		
		return userService.saveUser(requestDto);
		
	}
	
	@GetMapping("/get/{id}")
	private ResponseEntity<UserResponseDTO> getById(@PathVariable(name="id") int userId) {
		
		return ResponseEntity.ok(userService.getById(userId));
		
	}
	
}

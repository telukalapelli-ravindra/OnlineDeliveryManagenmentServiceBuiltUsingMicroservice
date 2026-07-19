package com.flipkart.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Builder;
import lombok.Data;
import jakarta.persistence.Column;
import lombok.NoArgsConstructor;
import jakarta.persistence.Table;

@Table(name="adhress")
@Entity
@Data
@NoArgsConstructor
@Builder
public class Adhress {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="adhressId")
	private int adhressId;
	
	private String street;
	
	private String city;
	
	private int pincode;
	
	private String state;

	public Adhress(int adhressId, String street, String city, int pincode, String state) {
		super();
		this.adhressId = adhressId;
		this.street = street;
		this.city = city;
		this.pincode = pincode;
		this.state = state;
	}

	public Adhress(String street, String city, int pincode, String state) {
		super();
		this.street = street;
		this.city = city;
		this.pincode = pincode;
		this.state = state;
	}
	
	
	
	
}

package com.flipkart.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@NoArgsConstructor
@Table(name="userdetails")
@Builder
public class UserDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int userId;
	
	private String username;
	
	@Column(name="emailId")
	private String emailId;
	
	private String password;
	
	private long phoneNumber;
	
	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "adhressId" ,referencedColumnName = "adhressId")
	private Adhress addhress;
	

	public UserDetails(String username, String emailId, String password, long phoneNumber, Adhress addhress) {
		super();
		this.username = username;
		this.emailId = emailId;
		this.password = password;
		this.phoneNumber = phoneNumber;
		this.addhress = addhress;
	}


	public UserDetails(int userId, String username, String emailId, String password, long phoneNumber,
			Adhress addhress) {
		super();
		this.userId = userId;
		this.username = username;
		this.emailId = emailId;
		this.password = password;
		this.phoneNumber = phoneNumber;
		this.addhress = addhress;
	}

	
	
	
}

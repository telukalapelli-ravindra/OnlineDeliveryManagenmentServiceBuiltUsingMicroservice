package com.flipkart.entity;

import java.util.Date;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.annotation.Generated;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="orders")
@Builder
@NoArgsConstructor
@Data
@AllArgsConstructor
public class Orders {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int orderId;
	
	private int userId;
	private double totalPrice;
	private int totalQuantity;
	
	@CreationTimestamp
	@Column(insertable = false, updatable = false)
	private Date orderedDate;
	private String status;
	private ShippingAddress shippingAddress;
	
	@OneToMany(mappedBy ="orders", cascade = CascadeType.ALL, fetch = FetchType.EAGER )
	private List<OrderItems> ordersItems;
	
}

package com.flipkart.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.flipkart.entity.UserDetails;

@Repository
public interface UserDetailsRepo  extends JpaRepository<UserDetails, Integer>{

}

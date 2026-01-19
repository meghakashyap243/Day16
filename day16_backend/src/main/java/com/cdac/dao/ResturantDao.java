package com.cdac.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cdac.entities.Restaurant;

public interface ResturantDao extends JpaRepository<Restaurant, Long> {

	List<Restaurant> findByStatusTrue();
	
	
	//check  if restaurant with same name already exists!
   boolean existsByName(String restaurantName); // derived query jpql is derived 

}

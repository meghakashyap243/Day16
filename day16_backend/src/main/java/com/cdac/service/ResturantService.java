package com.cdac.service;

import java.util.List;

import com.cdac.entities.Restaurant;

public interface ResturantService {

	List<Restaurant> getAvailableResturants();
	
	//adding resturant
    String addResturant(Restaurant newRestaurant);
    
    //delete resturant details
	String deleteDetails(Long restaurantId);
	

}

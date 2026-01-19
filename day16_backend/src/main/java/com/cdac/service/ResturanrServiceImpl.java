package com.cdac.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cdac.dao.ResturantDao;
import com.cdac.entities.Restaurant;
import com.cdac.exception.ResourceAlreadyExists;
import com.cdac.exception.ResourceNotFoundException;

@Service
@Transactional
public class ResturanrServiceImpl implements ResturantService {
	
@Autowired
private ResturantDao resturantDao;

@Override
public List<Restaurant> getAvailableResturants()
{
	return resturantDao.findByStatusTrue();
}

@Override
public String addResturant(Restaurant newRestaurant) {
	//check  if restaurant with same name already exists!
	if(resturantDao.existsByName(newRestaurant.getName())) {
		//dup resturant name
		//return "Restaurant with same name already exists choose another name for your restaurant";
		//dup resturant name ->throw custom exception unchecked
		throw new ResourceAlreadyExists("Restaurant with same name already exists choose another name for your restaurant");
 
	}
	//=> new resturant name ->set status true
	newRestaurant.setStatus(true);
	
	//save details
	Restaurant persestientResturant= resturantDao.save(newRestaurant); //transient->returns persisitent
	return "added new restaurant successfully wirh ID="+ persestientResturant.getId();
}

@Override
public String deleteDetails(Long restaurantId) {
	//validate id
	Restaurant restaurat = resturantDao.findById(restaurantId)
			.orElseThrow(()->new ResourceNotFoundException("Invalid resturant id!!"));
	//=>resturant : persistent 
	//call setter to set the status to false
	restaurat.setStatus(false);
	return "soft deleted resturant details...";
} //returning from transaction annoted method //no exc ->tx.commit->DMl - update ->session close ->returns to dbcp(hikari) then l1 cache is release
}

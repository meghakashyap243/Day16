package com.cdac.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.cdac.Day16BackendApplication;
import com.cdac.entities.Restaurant;
import com.cdac.service.ResturantService;

@RestController
@RequestMapping("/resturants")
public class ResturantController {

    private final TestController testController;

    private final Day16BackendApplication day16BackendApplication;
	
	@Autowired
	private ResturantService resturantService;
	
	public ResturantController(Day16BackendApplication day16BackendApplication, TestController testController) {
		System.out.println("in ctor of "+getClass());
		this.day16BackendApplication = day16BackendApplication;
		this.testController = testController;
	}
	
//	@GetMapping
//	public List<?> getAvailableResturants(){
//		System.out.println("in get available resturant");
//		return resturantService.getAvailableResturants();
//	}
	@GetMapping
    public ResponseEntity<?> getAvailableResturants(){
		List<Restaurant> listofresturants = resturantService.getAvailableResturants();
		if(listofresturants.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT)
					.build();  //Status code 204
	}
		//non empty
		return ResponseEntity.ok(listofresturants);//sc 200,body-list
	
	}
	/*Desc Add new resturant
	 * Url ->http://host:port/resturant
	 * Method -POST
	 * Resp -String(Success |-201(new resource created)+ success mesg)
	 * Ststus code - 400+ error message
	 * pura responce packet bhejana hai so rsponse entity
	 * */
	@PostMapping
	public ResponseEntity<?> addNewRestaurant(@RequestBody Restaurant newRestaurant){
		//json data from client -unmarshalling deserilization 
		System.out.println("in add new resturant" + newRestaurant);
		
		//invoke service layer method 
		//resturantService.addResturant(newRestaurant);
		try {
			//invoke service layer method
			String message = resturantService.addResturant(newRestaurant);
			return ResponseEntity.status(HttpStatus.CREATED).body("message");
		}catch(RuntimeException e) {
			System.out.println("error "+e);
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(e.getMessage());
		}
	}
	/*Desc delete existing resturant
	 * Url ->http://host:port/resturants/{restaurantId}
	 * Method -DELETE
	 * Resp -String(Success |-200 success mesg)
	 * StATus code - 404  error message
	 * */
	
	@DeleteMapping("/{restaurantId}")  //uri varible because it appers as a path //pathvarible name should math wih method annotation name
	public ResponseEntity<?> deleteRestaurantDetails(@PathVariable Long restaurantId){
	 
		System.out.println("in delete details "+ restaurantId);
		//controller will call service layer 
		try{
			return ResponseEntity.ok(resturantService.deleteDetails(restaurantId));
			//resturantService.deleteDetails(restaurantId);
		}
		catch(RuntimeException e) {
			System.out.println("erroe"+e);
			return ResponseEntity.notFound().build(); //notfound:404
		}
			
	}
	
	


}

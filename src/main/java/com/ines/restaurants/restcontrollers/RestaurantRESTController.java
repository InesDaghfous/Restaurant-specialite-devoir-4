package com.ines.restaurants.restcontrollers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.ines.restaurants.dto.RestaurantDTO;
import com.ines.restaurants.entities.Restaurant;
import com.ines.restaurants.service.RestaurantService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class RestaurantRESTController {
	@Autowired
	RestaurantService restaurantService;
	
	@RequestMapping(method = RequestMethod.GET)
	public List<RestaurantDTO> getAllRestaurants() {
		return restaurantService.getAllRestaurants();
	 } 		
	
	@RequestMapping(value="/{id}",method = RequestMethod.GET)
	public RestaurantDTO getRestaurantById(@PathVariable("id") Long id) {	
		return restaurantService.getRestaurant(id);
    }
	
	@RequestMapping(method = RequestMethod.POST)
	public RestaurantDTO createRestaurant(@RequestBody RestaurantDTO restaurantDTO) {
		return restaurantService.saveRestaurant(restaurantDTO);
	}

	@RequestMapping(method = RequestMethod.PUT)
	public RestaurantDTO updateRestaurant(@RequestBody RestaurantDTO restaurantDTO) {
		return restaurantService.updateRestaurant(restaurantDTO);
	}

	@RequestMapping(value="/{id}",method = RequestMethod.DELETE)
	public void deleteRestaurant(@PathVariable("id") Long id)
	{
		restaurantService.deleteRestaurantById(id);
	}
	
	@RequestMapping(value="/restosspec/{idCat}",method = RequestMethod.GET)
	public List<Restaurant> getRestaurantsBySpecId(@PathVariable("idSpec") Long idSpec) {
		return restaurantService.findBySpecialiteIdSpec(idSpec);
	 }


	
	

}

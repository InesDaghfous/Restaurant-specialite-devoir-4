package com.ines.restaurants.dto;

import java.util.Date;

import com.ines.restaurants.entities.Specialite;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RestaurantDTO {
	private Long idRestaurant;
	private String nomRestaurant;
	private Double noteRestaurant;
	private Date dateOuverture;
	private Specialite specialite;
	private String nomSpec;


}

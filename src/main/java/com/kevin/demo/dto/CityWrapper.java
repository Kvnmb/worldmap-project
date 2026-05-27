package com.kevin.demo.dto;

import java.util.List;

import com.kevin.demo.model.City;

public class CityWrapper {
    private List<City> cities;
    
    // Getters and Setters
    public List<City> getCities() { return cities; }
    public void setCities(List<City> cities) { this.cities = cities; }
	public void saveAll(List<City> cities) {
		// TODO Auto-generated method stub
		
	}
}

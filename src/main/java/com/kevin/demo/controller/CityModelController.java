package com.kevin.demo.controller;



//public class CityModelController {
//
//}

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.kevin.demo.dto.CityDto;
import com.kevin.demo.dto.CityWrapper;
import com.kevin.demo.model.City;
import com.kevin.demo.model.UserEntity;
import com.kevin.demo.repository.CityRepository;
import com.kevin.demo.services.CityServices;

//import java.util.Arrays;
import java.util.List;
//@CrossOrigin(origins = "http://2.24.79.137:3000", allowCredentials = "true")
//@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
@CrossOrigin(origins = "http://2.24.79.137:8080", allowCredentials = "true")

@Controller
public class CityModelController {

	
    private final CityRepository cityRepository;
    //private final CityServices cityServices;
    
    public CityModelController(CityRepository cityRepository) {
        //this.cityServices = cityServices;
        this.cityRepository = cityRepository;
    }
    
//	@GetMapping("/cities")
//    public String getCities(Model model) {
//        List<City> cities = Arrays.asList(
//            new City(1L, "Saigon", "Hà Nội", "Vietnam", true),
//            new City(2L, "London", null, "England", true),
//            new City(10L, "Seattle", null, "US", false)
//            // ... add others here ...
//        );

	@GetMapping("/cities")
	public String getCities(Model model) {
//	        List<City> cities = cityRepository.findAll();
//	        
//	        if (!cities.isEmpty()) {
//	            // Get the first city (index 0)
//	            City firstCity = cities.get(0);
//	            System.out.println("First City Name: " + firstCity.getEnglishName());
//	        }
	            // ... add others here ...
//	
//	        List<City> citiesListNew = new ArrayList<>();
//	        for (City inputCity : cities) {
//	        	
//	        	City cityLocal = new City();
//	        	cityLocal.setId(inputCity.getId());
//	        	cityLocal.setEnglishName(inputCity.getEnglishName());
//	        	cityLocal.setOriginalName(inputCity.getOriginalName());
//	        	cityLocal.setCountry(inputCity.getCountry());
//	        	cityLocal.setIsCapital(inputCity.getIsCapital());
//	        	
//	        	citiesListNew.add(cityLocal);
//	        }

		
		List<CityDto> cities = cityRepository.findAllCities();

		model.addAttribute("cities", cities);
		return "city-list"; // points to city-list.html
		
//		if (null != cities) {
//			model.addAttribute("cities", cities);
//			return "city-list"; // points to city-list.html
//		}
		

	}
	
	@GetMapping("/create-cities")
	public String showCreateForm(Model model) {
	    model.addAttribute("city", new City());
	    return "create-city";
	}
	
	@PostMapping("/create-cities")
    public String registerCity(City city) {
        cityRepository.save(city);
        return "redirect:/cities?success"; // Redirect to login after signup
    }
//	
//	@GetMapping("/cities/save")
//	public String showCreateForm() {
//	    return "cities/";
//	}
//	
//	@PostMapping("/cities/save")
//    public String saveCity(City city) {
//        cityRepository.save(city);
//        return "redirect:/cities?success"; // Redirect to login after signup
//    }

	
	// Show the list with editable fields
	@GetMapping("/city-list-edit")
	public String listCities(Model model) {
	    CityWrapper wrapper = new CityWrapper();
	    wrapper.setCities(cityRepository.findAll()); // Your findAll() function
	    model.addAttribute("wrapper", wrapper);
	    return "city-list-edit";
	}

	// Save all updated cities
	@PostMapping("/cities/update-all")
	public String updateAllCities(@ModelAttribute("wrapper") CityWrapper wrapper) {
	    cityRepository.saveAll(wrapper.getCities()); // Bulk save
	    return "redirect:/cities";
	}
	
	@GetMapping("/cities/delete/{id}")
	public String deleteCity(@PathVariable("id") Long id) {
	    // Check if record exists first to avoid errors
	    if (cityRepository.existsById(id)) {
	        cityRepository.deleteById(id);
	    }
	    return "redirect:/cities";
	}



}

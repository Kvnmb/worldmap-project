package com.kevin.demo.services;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.kevin.demo.model.City;
import com.kevin.demo.repository.CityRepository;

@Service
public class CityServices {
    private final CityRepository cityRepository;

    // Constructor injection is preferred over @Autowired on fields
    public CityServices(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    public City updateCity(Long id, City updatedCity) {
        return cityRepository.findById(id)
            .map(city -> {
                city.setEnglishName(updatedCity.getEnglishName());
                city.setOriginalName(updatedCity.getOriginalName());
                city.setCountry(updatedCity.getCountry());
                return cityRepository.save(city);
            })
            .orElseThrow(() -> new RuntimeException("City not found with id " + id));
    }
    
    public City patchCity(Long id, Map<String, Object> updates) {
        City city = cityRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Id not found"));

        // Check if the map contains the key before updating
        if (updates.containsKey("englishName")) {
            city.setEnglishName((String) updates.get("englishName"));
        }
        if (updates.containsKey("originalName")) {
            city.setOriginalName((String) updates.get("originalName"));
        }
        if (updates.containsKey("country")) {
            city.setCountry((String) updates.get("country"));
        }
        
        return cityRepository.save(city);
    }

    public void deleteCity(Long id) {
        if (!cityRepository.existsById(id)) {
            throw new RuntimeException("City not found with id " + id);
        }
        cityRepository.deleteById(id);
    }
}

package com.kevin.demo.services;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.kevin.demo.model.Airport;

import com.kevin.demo.repository.AirportRepository;

@Service
public class AirportServices {
    private final AirportRepository airportRepository;

    public AirportServices() {
		this.airportRepository = null; };
    
    // Constructor injection is preferred over @Autowired on fields
    public AirportServices(AirportRepository airportRepository) {
        this.airportRepository = airportRepository;
    }

    public Airport updateAirport(Integer id, Airport updatedAirport) {
        return airportRepository.findById(id)
            .map(airport -> {
                airport.setAirportName(updatedAirport.getAirportName());
                airport.setCityId(updatedAirport.getCityId());
                airport.setWeatherId(updatedAirport.getWeatherId());
                return airportRepository.save(airport);
            })
            .orElseThrow(() -> new RuntimeException("Airport not found with id " + id));
    }
    
    public Airport patchAirport(Integer id, Map<String, Object> updates) {
        Airport airport = airportRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Id not found"));

        // Check if the map contains the key before updating
        if (updates.containsKey("airportName")) {
            airport.setAirportName((String) updates.get("airportName"));
        }
        if (updates.containsKey("cityId")) {
            airport.setCityId((Integer) updates.get("cityId"));
        }
        if (updates.containsKey("country")) {
            airport.setWeatherId((Long) updates.get("weatherId"));
        }
        
        return airportRepository.save(airport);
    }

    public void deleteAirport(Integer id) {
        if (!airportRepository.existsById(id)) {
            throw new RuntimeException("Airport not found with id " + id);
        }
        airportRepository.deleteById(id);
    }
}

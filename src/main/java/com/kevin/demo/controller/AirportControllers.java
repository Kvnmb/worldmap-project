package com.kevin.demo.controller;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//
//public class CapitalsControllers {
//
//}
import com.kevin.demo.model.Airport;
import com.kevin.demo.repository.AirportRepository;
import com.kevin.demo.services.AirportServices;


@RestController
@RequestMapping("/api/airport")
public class AirportControllers {

    @Autowired
    private AirportRepository repository;

    private final AirportServices airportServices;
    
    public AirportControllers(AirportServices airportServices) {
        this.airportServices = airportServices;
    }
    
    @GetMapping
    public List<Airport> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public ResponseEntity<Airport> create(@RequestBody Airport airport) {
        return new ResponseEntity<>(repository.save(airport), HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Airport> getById(@PathVariable Integer id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Airport> updateAirport(@PathVariable Integer id, @RequestBody Airport updatedAirport) {
        // Logic to find the city by 'id' and update it
        // Often you delegate this to a Service layer
        Airport savedAirport = airportServices.updateAirport(id, updatedAirport);
        
        return ResponseEntity.ok(savedAirport);
    }
    
    @PatchMapping("/{id}")
    public ResponseEntity<Airport> partialUpdate(@PathVariable Integer id, @RequestBody Map<String, Object> updates) {
        return ResponseEntity.ok(airportServices.patchAirport(id, updates));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAirport(@PathVariable Integer id) {
        airportServices.deleteAirport(id);
        // Returning 204 No Content is the standard for successful deletions
        return ResponseEntity.noContent().build();
    }

}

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
import com.kevin.demo.model.City;
import com.kevin.demo.repository.CityRepository;
import com.kevin.demo.services.CityServices;


@RestController
@RequestMapping("/api/city")
public class CityControllers {

    @Autowired
    private CityRepository repository;

    private final CityServices cityServices;
    
    public CityControllers(CityServices cityServices) {
        this.cityServices = cityServices;
    }
    
    @GetMapping
    public List<City> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public ResponseEntity<City> create(@RequestBody City city) {
        return new ResponseEntity<>(repository.save(city), HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<City> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<City> updateCity(@PathVariable Long id, @RequestBody City updatedCity) {
        // Logic to find the city by 'id' and update it
        // Often you delegate this to a Service layer
        City savedCity = cityServices.updateCity(id, updatedCity);
        
        return ResponseEntity.ok(savedCity);
    }
    
    @PatchMapping("/{id}")
    public ResponseEntity<City> partialUpdate(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        return ResponseEntity.ok(cityServices.patchCity(id, updates));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCity(@PathVariable Long id) {
        cityServices.deleteCity(id);
        // Returning 204 No Content is the standard for successful deletions
        return ResponseEntity.noContent().build();
    }

}

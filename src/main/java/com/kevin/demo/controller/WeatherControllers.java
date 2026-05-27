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

import com.kevin.demo.model.Weather;

//
//public class CapitalsControllers {
//
//}

import com.kevin.demo.repository.WeatherRepository;

import com.kevin.demo.services.WeatherServices;


@RestController
@RequestMapping("/api/weather")
public class WeatherControllers {

    @Autowired
    private WeatherRepository repository;

    private final WeatherServices weatherServices;
    
    public WeatherControllers(WeatherServices weatherServices) {
        this.weatherServices = weatherServices;
    }
    
    @GetMapping
    public List<Weather> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public ResponseEntity<Weather> create(@RequestBody Weather weather) {
        return new ResponseEntity<>(repository.save(weather), HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Weather> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Weather> updateWeather(@PathVariable Long id, @RequestBody Weather updatedWeather) {
        // Logic to find the city by 'id' and update it
        // Often you delegate this to a Service layer
        Weather savedWeather = weatherServices.updateWeather(id, updatedWeather);
        
        return ResponseEntity.ok(savedWeather);
    }
    
    @PatchMapping("/{id}")
    public ResponseEntity<Weather> partialUpdate(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        return ResponseEntity.ok(weatherServices.patchWeather(id, updates));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWeather(@PathVariable Long id) {
        weatherServices.deleteWeather(id);
        // Returning 204 No Content is the standard for successful deletions
        return ResponseEntity.noContent().build();
    }

}

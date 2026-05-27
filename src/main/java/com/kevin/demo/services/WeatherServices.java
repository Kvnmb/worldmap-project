package com.kevin.demo.services;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.kevin.demo.model.Weather;
import com.kevin.demo.repository.WeatherRepository;



@Service
public class WeatherServices {
    private final WeatherRepository weatherRepository;

    // Constructor injection is preferred over @Autowired on fields
    public WeatherServices(WeatherRepository weatherRepository) {
        this.weatherRepository = weatherRepository;
    }

    public Weather updateWeather(Long id, Weather updatedWeather) {
        return weatherRepository.findById(id)
            .map(weather -> {
                weather.setForecast(updatedWeather.getForecast());
                weather.setTemperatureCelsius(updatedWeather.getTemperatureCelsius());
                weather.setCityId(updatedWeather.getCityId());
                return weatherRepository.save(weather);
            })
            .orElseThrow(() -> new RuntimeException("Weather not found with id " + id));
    }
    
    public Weather patchWeather(Long id, Map<String, Object> updates) {
        Weather weather = weatherRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Id not found"));

        // Check if the map contains the key before updating
        if (updates.containsKey("forecast")) {
            weather.setForecast((String) updates.get("forecast"));
        }
        if (updates.containsKey("cityId")) {
            weather.setCityId((Integer) updates.get("cityId"));
        }
        if (updates.containsKey("country")) {
            weather.setTemperatureCelsius((Integer) updates.get("temperatureCelsius"));
        }
        
        return weatherRepository.save(weather);
    }

    public void deleteWeather(Long id) {
        if (!weatherRepository.existsById(id)) {
            throw new RuntimeException("Weather not found with id " + id);
        }
        weatherRepository.deleteById(id);
    }
}

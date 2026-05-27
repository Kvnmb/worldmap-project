package com.kevin.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name = "weather")
public class Weather {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long weatherId;

    @Column(name = "forecast", nullable = false)
    private String forecast;

    @Column(name = "temperature_celsius")
    private Integer temperatureCelsius;
    
    @CreationTimestamp
    @Column(name = "created_at", updatable = false, insertable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "city_id", nullable = false)
    private Integer cityId;

	public Long getWeatherId() {
		return weatherId;
	}

	public void setWeatherId(Long weatherId) {
		this.weatherId = weatherId;
	}

	public String getForecast() {
		return forecast;
	}

	public void setForecast(String forecast) {
		this.forecast = forecast;
	}

	public Integer getTemperatureCelsius() {
		return temperatureCelsius;
	}

	public void setTemperatureCelsius(Integer temperatureCelsius) {
		this.temperatureCelsius = temperatureCelsius;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public Integer getCityId() {
		return cityId;
	}

	public void setCityId(Integer cityId) {
		this.cityId = cityId;
	}
    
    
}

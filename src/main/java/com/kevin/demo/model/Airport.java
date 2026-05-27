package com.kevin.demo.model;
//
//import java.time.OffsetDateTime;



import jakarta.persistence.*;

@Entity
@Table(name = "airport")
public class Airport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "airport_name", nullable = false, length = 50)
    private String airportName;

    @Column(name = "city_id", nullable = false)
    private Integer cityId;

    // Use columnDefinition if you want to explicitly match the 'TEXT' type
    @Column(name = "weather_id", nullable = true)
    private Long weatherId;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getAirportName() {
		return airportName;
	}

	public void setAirportName(String airportName) {
		this.airportName = airportName;
	}

	public Integer getCityId() {
		return cityId;
	}

	public void setCityId(Integer cityId) {
		this.cityId = cityId;
	}

	public Long getWeatherId() {
		return weatherId;
	}

	public void setWeatherId(Long weatherId) {
		this.weatherId = weatherId;
	}
    

    
    
}

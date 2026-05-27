package com.kevin.demo.model;
//
//import java.time.OffsetDateTime;

//public class Capitals {
//	private int id;
//	private String english_name;
//	private String original_name;
//	private String country;
//	private OffsetDateTime created_at;
//}

import jakarta.persistence.*;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name = "city")
public class City {
	
	public City() {};
	
	public City(Long id, String englishName, String originalName, 
			String country, Boolean isCapital) {
		this.id = id;
		this.englishName = englishName;
		this.originalName = originalName;
		this.country = country;
		this.isCapital = isCapital;
	};

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "english_name", nullable = false, length = 50)
    private String englishName;

    @Column(name = "original_name", nullable = true, length = 50)
    private String originalName;

    // Use columnDefinition if you want to explicitly match the 'TEXT' type
    @Column(columnDefinition = "TEXT", nullable = false)
    private String country;
    
    @Column(name = "is_capital", columnDefinition = "TINYINT(1)")
    private Boolean isCapital;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false, insertable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "weather_id", nullable = true)
    private Long weatherId;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEnglishName() { return englishName; }
    public void setEnglishName(String englishName) { this.englishName = englishName; }

    public String getOriginalName() { return originalName; }
    public void setOriginalName(String originalName) { this.originalName = originalName; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    
	public Boolean getIsCapital() {
		return isCapital;
	}
	
	public void setIsCapital(Boolean isCapital) {
		this.isCapital = isCapital;
	}
    
    
    
}

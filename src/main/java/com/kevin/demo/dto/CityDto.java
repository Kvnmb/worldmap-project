package com.kevin.demo.dto;


//public class CityDto {

//	private Long id;
//    private String englishName;
//    private String originalName;
//    private String country;
//    private Boolean isCapital;
//    
//	public CityDto(Long id, String englishName, String originalName, 
//			String country, Boolean isCapital) {
//		this.id = id;
//		this.englishName = englishName;
//		this.originalName = originalName;
//		this.country = country;
//		this.isCapital = isCapital;
//	}
//
//	public Long getId() {
//		return id;
//	}
//
//	public String getEnglishName() {
//		return englishName;
//	}
//
//	public String getOriginalName() {
//		return originalName;
//	}
//
//	public String getCountry() {
//		return country;
//	}
//
//	public Boolean getIsCapital() {
//		return isCapital;
//	};
 
//}

public record CityDto(Long id, String englishName, String originalName, 
		String country, Boolean isCapital) {
}
package com.kevin.demo.repository;

import java.util.List;

//
//public class CapitalsRepository {
//
//}


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.kevin.demo.dto.CityDto;
import com.kevin.demo.model.City;

@Repository
public interface CityRepository extends JpaRepository<City, Long> {
    // You can add custom finders here, for example:
    // Optional<Capital> findByEnglishName(String name);
	
	@Query("SELECT NEW com.kevin.demo.dto.CityDto(c.id, c.englishName, c.originalName, c.country, c.isCapital) " +
		       "FROM City c ")
	List<CityDto> findAllCities();
}

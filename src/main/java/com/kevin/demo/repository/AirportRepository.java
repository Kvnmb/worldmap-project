package com.kevin.demo.repository;

//
//public class CapitalsRepository {
//
//}


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kevin.demo.model.Airport;

@Repository
public interface AirportRepository extends JpaRepository<Airport, Integer> {
    // You can add custom finders here, for example:
    // Optional<Capital> findByEnglishName(String name);
}

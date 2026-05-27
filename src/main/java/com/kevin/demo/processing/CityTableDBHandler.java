package com.kevin.demo.processing;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.kevin.demo.model.City;

public class CityTableDBHandler {
	public void addCity(City city) {
        String sql = "INSERT INTO city (english_name, original_name, country, is_capital) VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/world_map", "kevin", "kevin1234");
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            // Bind values to placeholders (index starts at 1)
            pstmt.setString(1, city.getEnglishName());
            pstmt.setString(2, city.getOriginalName());
            pstmt.setString(3, city.getCountry());
            
            Integer capitalVal = 0;
            if (city.getIsCapital()) capitalVal = 1;
            
            pstmt.setString(4, capitalVal.toString());
            
            int rowsInserted = pstmt.executeUpdate();
            System.out.println("Rows inserted: " + rowsInserted);
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

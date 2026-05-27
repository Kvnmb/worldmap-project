package com.kevin.demo.processing;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import com.kevin.demo.model.City;

public class CityCollection {
	public List<String> readAllLines(String filePath) throws IOException {
        Path path = Paths.get(filePath);
        return Files.readAllLines(path);
    }
	
	public List<City> cityProcessing(List<String> cityListStr){
		List<City> list = new ArrayList<>();
		for (String city: cityListStr) {
			String[] splitCity = city.split(",");
			City cityObj = new City();
			cityObj.setEnglishName(splitCity[0]);
			
			if (!splitCity[1].trim().isEmpty())
			 cityObj.setOriginalName(splitCity[1]);
			
			 cityObj.setCountry(splitCity[2]);
			 
			 if (splitCity[3].trim().equals("1"))
				 cityObj.setIsCapital(true);
			 else cityObj.setIsCapital(false);
			 
			list.add(cityObj);
		}
		return list;
	}
}

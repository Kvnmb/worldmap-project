package com.kevin.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {
	
	public static void main(String[] args) {
		
//		String filePath = "C:/Users/Kevin/Documents/cityList.csv";
//		
//		CityCollection input = new CityCollection();
//		try {
//			List<City> local = input.cityProcessing(input.readAllLines(filePath));
//			System.out.println(local.toString());
//			
//			for (Integer i = 1; i < local.size(); i++) {
//				CityTableDBHandler cityTable = new CityTableDBHandler();
//		
//				cityTable.addCity(local.get(i));
//			}
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		
		
		SpringApplication.run(DemoApplication.class, args);
	}

}

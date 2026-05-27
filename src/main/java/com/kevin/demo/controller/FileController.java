package com.kevin.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;

@Controller
public class FileController {

	@PostMapping("/upload")
	public String handleFileUpload(@RequestParam("file") MultipartFile file) {
		if (!file.isEmpty()) {
			File fileObj = new File("./");


			System.out.println("Absolute Path: " + fileObj.getAbsolutePath());
			
			// Specify your local directory path here
			//
			
			try {
//				String uploadDir = fileObj.getCanonicalPath();
//				System.out.println("Canonical Path: " + fileObj.getCanonicalPath());
//				File dest = new File(uploadDir + file.getOriginalFilename());
//
//				// Save the file to the local machine
//				file.transferTo(dest);

				// Inside your controller
				String uploadDir = "/uploads/"; // Use the container-side path from the yaml
				File dest = new File(uploadDir + file.getOriginalFilename());
				file.transferTo(dest);
				
				return "city-list"; // Redirect to a success page
			} catch (IOException e) {

				System.out.println("Absolute Path ex: " + fileObj.getAbsolutePath());
				e.printStackTrace();
				return "login";
			}
		}
		return "redirect:/";
	}

	@GetMapping("/upload")
	public String showUploadPage() {
		return "upload"; // The name of your HTML file
	}

}

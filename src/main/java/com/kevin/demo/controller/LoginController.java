package com.kevin.demo.controller;

//public class LoginController {
//
//}


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {
    @GetMapping("/login")
    public String login() {
    	System.out.println("\nTEST_1\n");
        return "login"; // Points to login.html
    }
    
    @GetMapping("/")
    public String index() {
    	
    	System.out.println("\nTEST_1\n");
        return "index";
    }

    
}

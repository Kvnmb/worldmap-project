package com.kevin.demo.config;

import java.util.Arrays;
import java.util.List;

//public class SecurityService {
//
//}

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    	
    	System.out.println("\nTEST_4\n");
        http
        	.csrf(csrf -> csrf.disable())
        	.cors(cors -> cors.configurationSource(corsConfigurationSource()))
        	.httpBasic(Customizer.withDefaults())
            .authorizeHttpRequests(auth -> auth
            	.requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
            	.requestMatchers("/create-user","/create-cities","/city-list-edit","/cities/update-all").hasRole("ADMIN")
            	//.requestMatchers("/create-user","/create-cities").permitAll()
                .requestMatchers("/","/login","/register","/upload","/css/**").permitAll() // Publicly accessible
                .anyRequest().authenticated() 
                )
            .formLogin(form -> form
                .loginPage("/login")                            // Your custom login URL
                .defaultSuccessUrl("/cities", true)             // Where to go after login
                .permitAll()
            )
            .logout(logout -> logout.permitAll())
        	.exceptionHandling(exception -> exception
                .authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)));// Everything else requires login
        return http.build();
    }
    
    // ADD OR CHECK THIS BEAN:
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    // 6. Explicitly define what origins and headers are allowed
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        
        // Match this perfectly with your local React URL
        configuration.setAllowedOrigins(List.of("http://localhost:8081")); 
        
        // Allow common API methods
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        
        // Accept crucial standard headers along with 'Authorization'
        configuration.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type", "X-Requested-With"));
        
        // Essential if you want to store auth states or cookies later
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}



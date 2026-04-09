package com.example.main.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) {
		http.
			authorizeHttpRequests(req -> 
				req.requestMatchers("/public").permitAll()
				.anyRequest().authenticated()
					)
			.oauth2Login(Customizer.withDefaults());
		return http.build();
	}

}

package com.example.blog.management.system.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class securityconfig {
	 @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		 http
	        .csrf(csrf -> csrf.disable())
	        .authorizeHttpRequests(auth -> auth
	            .requestMatchers("/api/**").permitAll() // ✅ allow API
	            .anyRequest().authenticated()           // secure others
	        )
	        .formLogin(login -> login.defaultSuccessUrl("/", true));

	    return http.build();
	}
	}
	
	


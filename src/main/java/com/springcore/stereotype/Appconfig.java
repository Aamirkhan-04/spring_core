package com.springcore.stereotype;

import java.util.Arrays; 
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.springcore.stereotype")
public class Appconfig {

    @Bean
    public List<String> address(){
		return Arrays.asList(
				"Mumbai",
				"Thane",
				"Pune",
				"Delhi"
				);
	}
}

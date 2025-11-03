package com.codehunt.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ui.ModelMap;

@Configuration
public class Mapper {
	@Bean
	public ModelMapper model() {
		return new ModelMapper();
	}
	

}

package com.demo.codingshuttle.springboot_deployement_with_ci.cd.week_8.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public ModelMapper modelMapper(){return new ModelMapper();}
}

package com.example.Contact_list.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DefaultConfiguration {

    @Bean(name = "i1")
    Integer getIntegerBean() { return 100; }

    @Bean(name = "i2")
    Integer getSecondIntegerBean() { return 200; }
}

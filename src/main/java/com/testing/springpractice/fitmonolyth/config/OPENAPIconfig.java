package com.testing.springpractice.fitmonolyth.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class OPENAPIconfig {
   @Bean
    public OpenAPI conf(){
       return new OpenAPI().info(new Info().title("MyFitness"));

    }
}

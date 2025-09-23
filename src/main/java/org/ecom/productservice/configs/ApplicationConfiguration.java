package org.ecom.productservice.configs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;


@Configuration //Spring need to know that this class is a configuration to go inside this and create beans.
public class ApplicationConfiguration {

    @Bean
    public RestTemplate createRestTemplate(){
        return new RestTemplate(); //This bean is a singleton and spring will add it into the application context and use it when ever we need.
    }
}

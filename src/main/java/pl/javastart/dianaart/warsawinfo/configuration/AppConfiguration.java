package pl.javastart.dianaart.warsawinfo.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.web.config.EnableSpringDataWebSupport;
import org.springframework.web.client.RestTemplate;
@Configuration
@EnableSpringDataWebSupport

public class AppConfiguration {
    @Bean
    RestTemplate restTemplate(){
        return new RestTemplate();
    }
}

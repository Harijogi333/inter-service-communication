package com.demo.consumer.restclient;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean
    public RestClient.Builder restClientBuilder() {
        return RestClient.builder();
    }

    @Bean
    public RestClient getRestClientInstance(RestClient.Builder builder)
    {
        builder.baseUrl("http://localhost:8080");
        return builder.build();
    }
}

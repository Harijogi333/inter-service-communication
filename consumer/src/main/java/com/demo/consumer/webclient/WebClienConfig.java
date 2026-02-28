package com.demo.consumer.webclient;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClienConfig {

    @Bean
    @LoadBalanced
    public WebClient.Builder builder()
    {
        return WebClient.builder();
    }


    @Bean
    @Primary
    public WebClient.Builder builderMain()
    {
        return WebClient.builder();
    }

    @Bean
    public WebClient getWebClient(@Qualifier("builder") WebClient.Builder builder)
    {
        return builder.baseUrl("http://producer")
                .build();
    }
}

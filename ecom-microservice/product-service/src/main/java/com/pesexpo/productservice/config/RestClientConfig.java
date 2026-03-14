package com.pesexpo.productservice.config;

import com.pesexpo.productservice.client.OrderClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class RestClientConfig {

    @Value("${services.order-service.url:http://localhost:9003}")
    private String orderServiceUrl;

    @Bean
    public OrderClient orderClient() {
        RestClient restClient = RestClient.builder()
                .baseUrl(orderServiceUrl)
                .build();

        HttpServiceProxyFactory factory = HttpServiceProxyFactory
                .builderFor(RestClientAdapter.create(restClient))
                .build();

        return factory.createClient(OrderClient.class);
    }
}

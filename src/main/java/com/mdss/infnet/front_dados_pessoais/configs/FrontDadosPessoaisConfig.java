package com.mdss.infnet.front_dados_pessoais.configs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class FrontDadosPessoaisConfig {
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}

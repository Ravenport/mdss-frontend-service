package com.mdss.infnet.front_dados_pessoais.services;

import com.mdss.infnet.front_dados_pessoais.models.DadosPessoaisCompletosDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class DadosPessoaisService {
    RestTemplate restTemplate;

    @Value("${API_URL}")
    private String apiUrl;

    public DadosPessoaisService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public DadosPessoaisCompletosDTO getDadosPessoais(String cpf) {
        try {
            ParameterizedTypeReference<DadosPessoaisCompletosDTO> typeReference = new ParameterizedTypeReference<>() {};
            DadosPessoaisCompletosDTO dadosPessoais = restTemplate.exchange(
                    apiUrl + "/api/dados-pessoais",
                    HttpMethod.GET,
                    null,
                    typeReference,
                    cpf
            ).getBody();

            return dadosPessoais;
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public void createDadosPessoais(DadosPessoaisCompletosDTO dadosPessoais) {
        try {
            ParameterizedTypeReference<DadosPessoaisCompletosDTO> typeReference = new ParameterizedTypeReference<>() {};
            restTemplate.exchange(
                    apiUrl + "/api/dados-pessoais",
                    HttpMethod.POST,
                    null,
                    typeReference,
                    dadosPessoais
            );
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}

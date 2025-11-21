package com.acme.pedidos_api.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class EnvioPedidoClient {

    private final RestTemplate restTemplate;

    @Value("${acme.mocky.url}")
    private String mockyUrl;

    public EnvioPedidoClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String enviarPedido(String xmlRequest) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_XML);

        HttpEntity<String> entity = new HttpEntity<>(xmlRequest, headers);
        ResponseEntity<String> response = restTemplate.exchange(
                mockyUrl,
                HttpMethod.POST,
                entity,
                String.class
        );

        return response.getBody();
    }
}

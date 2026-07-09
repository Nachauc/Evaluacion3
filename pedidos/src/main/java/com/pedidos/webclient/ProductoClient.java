package com.pedidos.webclient;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Component
public class ProductoClient {
    private final WebClient webClient;

    public ProductoClient(WebClient.Builder webClientBuilder){
        this.webClient = webClientBuilder.baseUrl("http://productos").build();
    }

    public Map<String, Object> obtenerProductoId(Long id){
        return this.webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .replacePath("/api/v1/productos/{id}")
                        .build(id))
                .retrieve()
                .onStatus(status -> status.is4xxClientError(),
                        response -> response.bodyToMono(String.class)
                                .map(body -> new RuntimeException("Producto no encontrado")))
                .bodyToMono(Map.class)
                .block();
    }
}
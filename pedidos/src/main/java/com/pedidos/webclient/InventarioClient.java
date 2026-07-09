package com.pedidos.webclient;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;

@Component
public class InventarioClient {
    private final WebClient webClient;

    public InventarioClient(WebClient.Builder webClientBuilder){
        this.webClient = webClientBuilder.baseUrl("http://inventario").build();
    }

    public Map<String, Object> modificarStock(Long idProducto, Integer cantidad) {
        return this.webClient.put()
                .uri(uriBuilder -> uriBuilder
                        .replacePath("/api/v1/inventario/productos/{id}/modificar")
                        .queryParam("cantidad", cantidad)
                        .build(idProducto))
                .retrieve()
                .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(),
                        response -> response.bodyToMono(String.class)
                                .flatMap(body -> Mono.error(new RuntimeException("Error en Inventario: " + body))))
                .bodyToMono(Map.class)
                .block();
    }
}
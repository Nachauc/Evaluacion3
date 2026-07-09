package com.envio.envio.webClient;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Component
public class PedidoClient {
    private final WebClient webClient;

    public PedidoClient(WebClient.Builder webClientBuilder){
        this.webClient = webClientBuilder.baseUrl("http://pedidos").build();
    }

    public Map<String, Object> obtenerPedidoId(Long id, String token){
        return this.webClient.get()
                .uri("/{id}", id)
                .retrieve()
                .onStatus(status -> status.is4xxClientError(),
                        response -> response.bodyToMono(String.class)
                                .map(body -> new RuntimeException("Pedido no encontrado")))
                .bodyToMono(Map.class)
                .block();
    }
}
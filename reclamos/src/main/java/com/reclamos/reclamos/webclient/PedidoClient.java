package com.reclamos.reclamos.webclient;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Component
public class PedidoClient {

    private static final Logger log = LoggerFactory.getLogger(PedidoClient.class);

    private final WebClient webClient;

    public PedidoClient(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("http://pedidos").build();
    }

    public Map<String, Object> obtenerPedidoPorId(Long id) {
        try {
            return this.webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .replacePath("/api/v1/pedidos/{id}")
                            .build(id))
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();
        } catch (Exception e) {
            log.error("Error al consultar el servicio de pedidos para id {}: {}", id, e.getMessage());
            return null;
        }
    }
}

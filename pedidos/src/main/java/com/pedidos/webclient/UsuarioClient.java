package com.pedidos.webclient;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.Map;

@Component
public class UsuarioClient {

    private static final Logger log = LoggerFactory.getLogger(UsuarioClient.class);

    private final WebClient webClient;

    public UsuarioClient(WebClient.Builder webClientBuilder){
        this.webClient = webClientBuilder.baseUrl("http://usuarios").build();
    }

    public Map<String, Object> obtenerUsuarioId(Long id){
        try {
            return this.webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .replacePath("/api/v1/usuarios/{id}")
                            .build(id))
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();
        } catch (Exception e) {
            log.error("Error crítico al consultar el servicio de usuarios para id {}: {}", id, e.getMessage());
            return null;
        }
    }
}
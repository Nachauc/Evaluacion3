package com.resena.resena.webclient;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Component
public class UsuarioClient {
    private final WebClient webClient;

    public UsuarioClient(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("http://usuarios").build();
    }

    public Map<String, Object> obtenerUsuarioId(Long id, String token) {
        return this.webClient.get()
                .uri("/{id}", id)
                .header("Authorization", token) // Mantiene la propagación de seguridad/token
                .retrieve()
                .onStatus(status -> status.is4xxClientError(),
                        response -> response.bodyToMono(String.class)
                                .map(body -> new RuntimeException("Usuario no encontrado")))
                .bodyToMono(Map.class)
                .block();
    }
}
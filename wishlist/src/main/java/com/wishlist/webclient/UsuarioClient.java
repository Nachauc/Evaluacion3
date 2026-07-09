package com.wishlist.webclient;

import com.wishlist.exception.ResourceNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;

@Component
public class UsuarioClient {
    private final WebClient webClient;

    public UsuarioClient(WebClient.Builder webClientBuilder){
        this.webClient = webClientBuilder.baseUrl("http://usuarios").build();
    }

    @SuppressWarnings("unchecked")
    public Map<String, Object> obtenerUsuarioId(Long id) {
        return this.webClient.get()
                .uri("/{id}", id)
                .retrieve()
                .onStatus(status -> status.is4xxClientError(),
                        response -> response.bodyToMono(String.class)
                                .flatMap(body -> Mono.error(new ResourceNotFoundException("Usuario no encontrado con el ID: " + id))))
                .bodyToMono(Map.class)
                .block();
    }
}
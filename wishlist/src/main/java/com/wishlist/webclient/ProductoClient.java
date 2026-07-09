package com.wishlist.webclient;

import com.wishlist.exception.ResourceNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;

@Component
public class ProductoClient {
    private final WebClient webClient;

    public ProductoClient(WebClient.Builder webClientBuilder){
        this.webClient = webClientBuilder.baseUrl("http://productos").build();
    }


    public Map<String, Object> obtenerProductoId(Long id) {
        return this.webClient.get()
                .uri("/{id}", id)
                .retrieve()
                .onStatus(status -> status.is4xxClientError(),
                        response -> response.bodyToMono(String.class)
                                .flatMap(body -> Mono.error(new ResourceNotFoundException("Producto no encontrado con el ID: " + id))))
                .bodyToMono(Map.class)
                .block();
    }
}
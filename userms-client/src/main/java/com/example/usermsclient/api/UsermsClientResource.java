package com.example.usermsclient.api;

import com.example.usermsclient.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
public class UsermsClientResource {

    @Autowired
    private WebClient webClient;

    @GetMapping("/users-client")
    public Mono<ResponseEntity<List<User>>> getAllUsersFromUserms() {
//        List<User>.class;
        Mono<ResponseEntity<List<User>>> responseEntityMono = webClient.get().uri("/users").retrieve().toEntity(
                new ParameterizedTypeReference<List<User>>() {
                }
        );

        return responseEntityMono;
    }

    @GetMapping("/hello-client")
    public String getHelloFromClient() {
        return "Hello Client";
    }
}

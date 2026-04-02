package com.propelrr.userenrichmenttool.external;

import com.propelrr.userenrichmenttool.core.application.ExternalUserClient;
import com.propelrr.userenrichmenttool.core.application.enricheduser.EnrichedUserReadModel;
import com.propelrr.userenrichmenttool.core.domain.EnrichedUser;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Component
public class ExternalUserClientImplementation implements ExternalUserClient {

    private final WebClient webClient;

    public ExternalUserClientImplementation(WebClient webClient) {
        this.webClient = webClient;
    }

    @Override
    public List<EnrichedUserReadModel> fetchUsers() {
        List<EnrichedUserReadModel> users = webClient.get()
                .uri("/users")
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<EnrichedUserReadModel>>() {})
                .block();

        return Optional.ofNullable(users).orElse(Collections.emptyList());
    }
}

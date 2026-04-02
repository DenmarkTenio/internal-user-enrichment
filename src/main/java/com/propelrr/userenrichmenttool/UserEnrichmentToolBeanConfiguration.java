package com.propelrr.userenrichmenttool;

import com.propelrr.userenrichmenttool.core.application.enricheduser.usecase.FetchExternalUseCase;
import com.propelrr.userenrichmenttool.core.application.ExternalUserClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserEnrichmentToolBeanConfiguration {

    @Bean
    FetchExternalUseCase fetchExternalUseCase(ExternalUserClient externalUserClient) {
        return new FetchExternalUseCase(externalUserClient);
    }
}

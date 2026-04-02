package com.propelrr.userenrichmenttool;

import com.propelrr.userenrichmenttool.core.application.ExternalUserClient;
import com.propelrr.userenrichmenttool.core.application.enricheduser.usecase.CreateEnrichedUserUseCase;
import com.propelrr.userenrichmenttool.core.application.enricheduser.usecase.FetchExternalUseCase;
import com.propelrr.userenrichmenttool.core.application.enricheduser.usecase.GetAllEnrichedUsersUseCase;
import com.propelrr.userenrichmenttool.core.application.repository.EnrichedUserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserEnrichmentToolBeanConfiguration {

    @Bean
    FetchExternalUseCase fetchExternalUseCase(ExternalUserClient externalUserClient) {
        return new FetchExternalUseCase(externalUserClient);
    }

    @Bean
    CreateEnrichedUserUseCase createEnrichedUserUseCase(EnrichedUserRepository enrichedUserRepository) {
        return new CreateEnrichedUserUseCase(enrichedUserRepository);
    }

    @Bean
    GetAllEnrichedUsersUseCase getAllEnrichedUsersUseCase(EnrichedUserRepository enrichedUserRepository) {
        return new GetAllEnrichedUsersUseCase(enrichedUserRepository);
    }
}

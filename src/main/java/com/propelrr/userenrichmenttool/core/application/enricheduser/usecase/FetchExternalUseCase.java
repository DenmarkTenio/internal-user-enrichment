package com.propelrr.userenrichmenttool.core.application.enricheduser.usecase;


import com.propelrr.userenrichmenttool.core.application.enricheduser.EnrichedUserReadModel;
import com.propelrr.userenrichmenttool.core.domain.EnrichedUser;
import com.propelrr.userenrichmenttool.core.application.ExternalUserClient;

import java.util.List;

public class FetchExternalUseCase {

    private final ExternalUserClient externalUserClient;

    public FetchExternalUseCase(ExternalUserClient externalUserClient) {
        this.externalUserClient = externalUserClient;
    }

    public List<EnrichedUserReadModel> execute() {
        return externalUserClient.fetchUsers();
    }
}

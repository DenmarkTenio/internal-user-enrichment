package com.propelrr.userenrichmenttool.core.application.enricheduser.usecase;

import com.propelrr.userenrichmenttool.core.application.enricheduser.EnrichedUserReadModel;
import com.propelrr.userenrichmenttool.core.application.repository.EnrichedUserRepository;

import java.util.List;

public class GetAllEnrichedUsersUseCase {
    private final EnrichedUserRepository enrichedUserRepository;

    public GetAllEnrichedUsersUseCase(EnrichedUserRepository enrichedUserRepository) {
        this.enrichedUserRepository = enrichedUserRepository;
    }

    public List<EnrichedUserReadModel> execute() {
        return enrichedUserRepository.getAll();
    }
}

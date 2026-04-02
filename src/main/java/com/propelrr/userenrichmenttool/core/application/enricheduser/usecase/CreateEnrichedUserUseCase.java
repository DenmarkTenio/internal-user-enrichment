package com.propelrr.userenrichmenttool.core.application.enricheduser.usecase;

import com.propelrr.userenrichmenttool.core.application.enricheduser.EnrichedUserReadModel;
import com.propelrr.userenrichmenttool.core.application.repository.EnrichedUserRepository;
import com.propelrr.userenrichmenttool.core.domain.EnrichedUser;
import com.propelrr.userenrichmenttool.core.domain.command.CreateEnrichedUserCommand;

public class CreateEnrichedUserUseCase {
    private final EnrichedUserRepository enrichedUserRepository;

    public CreateEnrichedUserUseCase(EnrichedUserRepository enrichedUserRepository) {
        this.enrichedUserRepository = enrichedUserRepository;
    }

    public EnrichedUserReadModel execute(CreateEnrichedUserCommand createEnrichedUserCommand) {
        EnrichedUser newEnrichedUser = EnrichedUser.create(
                createEnrichedUserCommand.name(),
                createEnrichedUserCommand.email(),
                createEnrichedUserCommand.department()
        );

        return enrichedUserRepository.create(newEnrichedUser);
    }
}

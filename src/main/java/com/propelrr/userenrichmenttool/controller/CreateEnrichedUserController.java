package com.propelrr.userenrichmenttool.controller;

import com.propelrr.userenrichmenttool.controller.dto.CreateEnrichedUserRequest;
import com.propelrr.userenrichmenttool.controller.dto.CreateEnrichedUserResponse;
import com.propelrr.userenrichmenttool.core.application.enricheduser.EnrichedUserReadModel;
import com.propelrr.userenrichmenttool.core.application.enricheduser.usecase.CreateEnrichedUserUseCase;
import com.propelrr.userenrichmenttool.core.domain.command.CreateEnrichedUserCommand;
import com.propelrr.userenrichmenttool.persistence.dbo.EnrichedUserDbo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CreateEnrichedUserController {

    private final CreateEnrichedUserUseCase useCase;

    public CreateEnrichedUserController(CreateEnrichedUserUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping("/users")
    public CreateEnrichedUserResponse createEnrichedUser(
            @RequestBody CreateEnrichedUserRequest request
    ) {
        CreateEnrichedUserCommand command = new CreateEnrichedUserCommand(
                request.name(),
                request.email(),
                request.department()
        );

        EnrichedUserReadModel result = useCase.execute(command);

        return new CreateEnrichedUserResponse(
                result.id(),
                result.name(),
                result.email(),
                result.department(),
                result.lastUpdated()
        );
    }
}

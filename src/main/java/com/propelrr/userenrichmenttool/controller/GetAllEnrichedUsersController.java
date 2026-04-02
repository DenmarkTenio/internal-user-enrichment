package com.propelrr.userenrichmenttool.controller;

import com.propelrr.userenrichmenttool.controller.dto.EnrichedUserDto;
import com.propelrr.userenrichmenttool.controller.dto.GetAllEnrichedUsersResponse;
import com.propelrr.userenrichmenttool.core.application.enricheduser.EnrichedUserReadModel;
import com.propelrr.userenrichmenttool.core.application.enricheduser.usecase.GetAllEnrichedUsersUseCase;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class GetAllEnrichedUsersController {
    private final GetAllEnrichedUsersUseCase useCase;
    private final EnrichedUserDtoMapper enrichedUserDtoMapper;


    public GetAllEnrichedUsersController(GetAllEnrichedUsersUseCase useCase) {
        this.useCase = useCase;
        this.enrichedUserDtoMapper = new EnrichedUserDtoMapper();
    }

    @GetMapping("/users")
    public GetAllEnrichedUsersResponse getAllEnrichedUsers() {
        List<EnrichedUserReadModel> result = useCase.execute();

        List<EnrichedUserDto> dtos = result.stream()
                .map(enrichedUserDtoMapper::toDto)
                .toList();

        return new GetAllEnrichedUsersResponse(dtos);
    }
}

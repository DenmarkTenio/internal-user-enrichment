package com.propelrr.userenrichmenttool.controller;

import com.propelrr.userenrichmenttool.controller.dto.EnrichedUserDto;
import com.propelrr.userenrichmenttool.controller.dto.FetchExternalUsersResponse;
import com.propelrr.userenrichmenttool.core.application.enricheduser.usecase.FetchExternalUseCase;
import com.propelrr.userenrichmenttool.core.domain.EnrichedUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class FetchExternalUsersController {

    private final FetchExternalUseCase useCase;

    public FetchExternalUsersController(FetchExternalUseCase fetchExternalUseCase) {
        this.useCase = fetchExternalUseCase;
    }

    @GetMapping("/fetch-external")
    public FetchExternalUsersResponse fetchExternalUsers() {
        List<EnrichedUser> fetchedUsers = useCase.execute();
        List<EnrichedUserDto> fetchedUserDtos = fetchedUsers.stream()
                .map(EnrichedUserDto::new)
                .toList();

        return new FetchExternalUsersResponse(fetchedUserDtos);
    }
}

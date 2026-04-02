package com.propelrr.userenrichmenttool.controller;

import com.propelrr.userenrichmenttool.controller.dto.EnrichedUserDto;
import com.propelrr.userenrichmenttool.core.domain.EnrichedUser;

import java.util.List;

public class FetchExternalUsersResponse {
    private List<EnrichedUserDto> enrichedUsers;

    public FetchExternalUsersResponse(List<EnrichedUserDto> enrichedUsers) {
        this.enrichedUsers = enrichedUsers;
    }

    public List<EnrichedUserDto> getEnrichedUsers() {
        return enrichedUsers;
    }
}

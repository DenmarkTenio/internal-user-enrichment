package com.propelrr.userenrichmenttool.controller.dto;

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

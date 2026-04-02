package com.propelrr.userenrichmenttool.controller.dto;

import java.util.List;

public record GetAllEnrichedUsersResponse(
        List<EnrichedUserDto> enrichedUsers
) {
}

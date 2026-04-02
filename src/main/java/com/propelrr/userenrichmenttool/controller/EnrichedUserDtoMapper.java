package com.propelrr.userenrichmenttool.controller;

import com.propelrr.userenrichmenttool.controller.dto.EnrichedUserDto;
import com.propelrr.userenrichmenttool.core.application.enricheduser.EnrichedUserReadModel;
import com.propelrr.userenrichmenttool.core.domain.EnrichedUser;
import org.springframework.stereotype.Component;

@Component
public final class EnrichedUserDtoMapper {

    public EnrichedUserDto toDto(EnrichedUserReadModel enrichedUserReadModel) {
        return new EnrichedUserDto(
                enrichedUserReadModel.id(),
                enrichedUserReadModel.name(),
                enrichedUserReadModel.email(),
                enrichedUserReadModel.department(),
                enrichedUserReadModel.lastUpdated()
        );
    }
}

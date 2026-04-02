package com.propelrr.userenrichmenttool.persistence.dbo;

import com.propelrr.userenrichmenttool.core.application.enricheduser.EnrichedUserReadModel;
import com.propelrr.userenrichmenttool.core.domain.EnrichedUser;
import org.springframework.stereotype.Component;

@Component
public final class EnrichedUserDboMapper {

    public EnrichedUserDbo toDbo(EnrichedUser domain) {
        return new EnrichedUserDbo(
                domain.getName(),
                domain.getEmail(),
                domain.getDepartment(),
                domain.getLastUpdated()
        );
    }

    public EnrichedUserReadModel toReadModel(EnrichedUserDbo dbo) {
        return  new EnrichedUserReadModel(
                dbo.getId(),
                dbo.getName(),
                dbo.getEmail(),
                dbo.getDepartment(),
                dbo.getLastUpdated()
        );
    }
}

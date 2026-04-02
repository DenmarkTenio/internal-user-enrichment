package com.propelrr.userenrichmenttool.core.application.repository;

import com.propelrr.userenrichmenttool.core.application.enricheduser.EnrichedUserReadModel;
import com.propelrr.userenrichmenttool.core.domain.EnrichedUser;

public interface EnrichedUserRepository {
    public EnrichedUserReadModel create(EnrichedUser enrichedUser);
}

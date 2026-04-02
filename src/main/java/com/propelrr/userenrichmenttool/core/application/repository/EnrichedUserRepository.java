package com.propelrr.userenrichmenttool.core.application.repository;

import com.propelrr.userenrichmenttool.core.application.enricheduser.EnrichedUserReadModel;
import com.propelrr.userenrichmenttool.core.domain.EnrichedUser;

import java.util.List;

public interface EnrichedUserRepository {
    EnrichedUserReadModel create(EnrichedUser enrichedUser);

    List<EnrichedUserReadModel> getAll();
}

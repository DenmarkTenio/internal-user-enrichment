package com.propelrr.userenrichmenttool.core.application.enricheduser;

import com.propelrr.userenrichmenttool.core.application.Department;

import java.time.OffsetDateTime;

public record EnrichedUserReadModel(
        Long id,
        String name,
        String email,
        Department department,
        OffsetDateTime lastUpdated
) {
}

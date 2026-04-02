package com.propelrr.userenrichmenttool.controller.dto;

import com.propelrr.userenrichmenttool.core.application.Department;

import java.time.OffsetDateTime;

public record CreateEnrichedUserResponse(
        Long id,
        String name,
        String email,
        Department department,
        OffsetDateTime lastUpdated
) {
}

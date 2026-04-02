package com.propelrr.userenrichmenttool.controller.dto;

import com.propelrr.userenrichmenttool.core.application.Department;

public record CreateEnrichedUserRequest(
        String name,
        String email,
        Department department
) {
}

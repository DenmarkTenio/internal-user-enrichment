package com.propelrr.userenrichmenttool.controller.dto;

import com.propelrr.userenrichmenttool.core.application.Department;

public record CreateEnrichedUserRequest(
        String name,
        String email,
        Department department
) {
    public CreateEnrichedUserRequest {
        if (email == null || email.isBlank() || !email.endsWith("@propelrr.com")) {
            throw new IllegalArgumentException("Invalid email");
        }

        if (department == null) {
            throw new IllegalArgumentException("Department cannot be null");
        }
    }
}

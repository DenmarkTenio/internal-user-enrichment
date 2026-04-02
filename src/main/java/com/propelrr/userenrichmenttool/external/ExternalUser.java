package com.propelrr.userenrichmenttool.external;

import com.propelrr.userenrichmenttool.core.application.Department;

import java.time.OffsetDateTime;

public class ExternalUser {
    private final Long id;
    private String name;
    private String email;
    private Department department;
    private OffsetDateTime lastUpdated;

    public ExternalUser(
            Long id,
            String name,
            String email,
            Department department
    ) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }

        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.lastUpdated = OffsetDateTime.now();
    }
}

package com.propelrr.userenrichmenttool.controller.dto;

import com.propelrr.userenrichmenttool.core.application.Department;
import com.propelrr.userenrichmenttool.core.domain.EnrichedUser;

import java.time.OffsetDateTime;

public class EnrichedUserDto {
    private final Long id;
    private String name;
    private String email;
    private Department department;
    private OffsetDateTime lastUpdated;

    public EnrichedUserDto(
            Long id,
            String name,
            String email,
            Department department,
            OffsetDateTime lastUpdated
    ) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }

        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.lastUpdated = lastUpdated;
    }

    public EnrichedUserDto(EnrichedUser user) {
        this.id = user.getId();
        this.name = user.getName();
        this.email = user.getEmail();
        this.department = user.getDepartment();
        this.lastUpdated = user.getLastUpdated();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Department getDepartment() {
        return department;
    }

    public OffsetDateTime getLastUpdated() {
        return lastUpdated;
    }
}

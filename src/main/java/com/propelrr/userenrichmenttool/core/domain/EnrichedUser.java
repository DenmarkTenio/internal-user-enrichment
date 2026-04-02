package com.propelrr.userenrichmenttool.core.domain;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.propelrr.userenrichmenttool.core.application.Department;

import java.time.OffsetDateTime;

public class EnrichedUser {
    private final Long id;
    private String name;
    private String email;
    private Department department;
    private OffsetDateTime lastUpdated;

    @JsonCreator
    public EnrichedUser(
            @JsonProperty("id") Long id,
            @JsonProperty("name") String name,
            @JsonProperty("email") String email,
            @JsonProperty("department") Department department,
            @JsonProperty("lastUpdated") OffsetDateTime lastUpdated
    ) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.lastUpdated = lastUpdated != null ? lastUpdated : OffsetDateTime.now();
    }

    public EnrichedUser(
            String name,
            String email,
            Department department
    ) {
        this.id = null;
        this.name = name;
        this.email = email;
        this.department = department;
        this.lastUpdated = OffsetDateTime.now();
    }

    public EnrichedUser(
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

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public void setLastUpdated(OffsetDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public EnrichedUser create(
            String name,
            String email,
            Department department
    ) {
        return new EnrichedUser(name, email, department);
    }
}

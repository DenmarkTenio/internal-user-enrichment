package com.propelrr.userenrichmenttool.persistence.dbo;

import com.propelrr.userenrichmenttool.core.application.Department;
import jakarta.persistence.*;

import java.time.OffsetDateTime;

@Entity
public class EnrichedUserDbo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    @Enumerated(EnumType.STRING)
    private Department department;

    private OffsetDateTime lastUpdated;

    protected EnrichedUserDbo() {}

    public EnrichedUserDbo(
            String name,
            String email,
            Department department,
            OffsetDateTime lastUpdated
    ) {
        this.name = name;
        this.email = email;
        this.department = department;
        this.lastUpdated = lastUpdated;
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

    public void setId(Long id) {
        this.id = id;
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
}

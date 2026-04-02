package com.propelrr.userenrichmenttool.core.domain.command;

import com.propelrr.userenrichmenttool.core.application.Department;

public record CreateEnrichedUserCommand(
        String name,
        String email,
        Department department
) { }

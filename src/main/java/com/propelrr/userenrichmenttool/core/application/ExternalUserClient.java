package com.propelrr.userenrichmenttool.core.application;

import com.propelrr.userenrichmenttool.core.domain.EnrichedUser;

import java.util.List;

public interface ExternalUserClient {
    List<EnrichedUser> fetchUsers();
}

package com.propelrr.userenrichmenttool.persistence;

import com.propelrr.userenrichmenttool.core.application.enricheduser.EnrichedUserReadModel;
import com.propelrr.userenrichmenttool.core.application.repository.EnrichedUserRepository;
import com.propelrr.userenrichmenttool.core.domain.EnrichedUser;
import com.propelrr.userenrichmenttool.persistence.dbo.EnrichedUserDbo;
import com.propelrr.userenrichmenttool.persistence.dbo.EnrichedUserDboMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EnrichedUserPersistenceAdapter implements EnrichedUserRepository {
    private final EnrichedUserJpaRepository enrichedUserJpaRepository;
    private final EnrichedUserDboMapper enrichedUserDboMapper;

    private Logger logger = LoggerFactory.getLogger(this.getClass().getSimpleName());

    public EnrichedUserPersistenceAdapter(EnrichedUserJpaRepository enrichedUserJpaRepository, EnrichedUserDboMapper enrichedUserDboMapper) {
        this.enrichedUserJpaRepository = enrichedUserJpaRepository;
        this.enrichedUserDboMapper = enrichedUserDboMapper;
    }

    @Override
    public EnrichedUserReadModel create(EnrichedUser enrichedUser) {
        EnrichedUserDbo dbo = enrichedUserDboMapper.toDbo(enrichedUser);

        EnrichedUserDbo savedUser = enrichedUserJpaRepository.save(dbo);

        logger.info("Enriched user successfully created. ID: {}", savedUser.getId());

        return enrichedUserDboMapper.toReadModel(savedUser);
    }

    @Override
    public List<EnrichedUserReadModel> getAll() {
        List<EnrichedUserDbo> dbos = enrichedUserJpaRepository.findAll();

        return dbos.stream()
                .map(enrichedUserDboMapper::toReadModel)
                .toList();
    }
}

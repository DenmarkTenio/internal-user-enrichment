package com.propelrr.userenrichmenttool.persistence;

import com.propelrr.userenrichmenttool.persistence.dbo.EnrichedUserDbo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnrichedUserJpaRepository extends JpaRepository<EnrichedUserDbo, Long> {
}

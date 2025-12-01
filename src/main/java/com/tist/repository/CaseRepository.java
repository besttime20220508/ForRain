package com.tist.repository;

import com.tist.domain.Case;

import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CaseRepository extends BaseRepository<Case, String> {
    @Query("SELECT c FROM Case c " +
            "WHERE c.number = :number")
    public Optional<Case> findOneByNumber(Long number);
}

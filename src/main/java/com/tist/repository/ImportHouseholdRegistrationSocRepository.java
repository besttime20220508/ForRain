package com.tist.repository;

import com.tist.domain.ImportHouseholdRegistrationSoc;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Map;

@Repository
public interface ImportHouseholdRegistrationSocRepository extends BaseRepository<ImportHouseholdRegistrationSoc, String> {
}

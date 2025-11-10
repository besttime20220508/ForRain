package com.tist.repository;

import com.tist.domain.Announcement;
import com.tist.domain.enum_package.AnnouncementType;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Map;

@Repository
public interface AnnouncementRepository extends BaseRepository<Announcement, String> {

        Page<Announcement> findAll(Map<String, Object> conditions, Pageable pageable);

        @Query("SELECT a FROM Announcement a " +
                        "WHERE (:date IS NULL OR a.date = :date) " +
                        "AND (:type IS NULL OR a.type = :type)")
        Page<Announcement> queryAll(@Param("date") LocalDate date,
                        @Param("type") AnnouncementType type,
                        Pageable pageable);
}

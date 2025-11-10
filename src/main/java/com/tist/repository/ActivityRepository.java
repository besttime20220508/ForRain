package com.tist.repository;

import com.tist.domain.Activity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Map;

@Repository
public interface ActivityRepository extends BaseRepository<Activity, String> {

        @Query("SELECT a FROM Activity a " +
                        "WHERE (:date IS NULL OR a.date = :date) " +
                        "AND (:title IS NULL OR a.title LIKE %:title%)")
        Page<Activity> queryAll(@Param("date") LocalDate date,
                        @Param("title") String title,
                        Pageable pageable);

        Page<Activity> findAll(Map<String, Object> conditions, Pageable pageable);
}

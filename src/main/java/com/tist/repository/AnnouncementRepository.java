package com.tist.repository;

import com.tist.domain.Announcement;
import org.springframework.stereotype.Repository;

@Repository
public interface AnnouncementRepository extends BaseRepository<Announcement, String> {
}

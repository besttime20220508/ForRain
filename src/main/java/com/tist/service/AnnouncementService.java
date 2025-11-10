package com.tist.service;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.tist.domain.Announcement;
import com.tist.domain.enum_package.AnnouncementType;
import com.tist.repository.AnnouncementRepository;

/**
 * @author 柯伯昌
 */
public interface AnnouncementService extends AbstractEntityService<Announcement, AnnouncementRepository> {
    public Page<Announcement> queryAll(Map<String, String> conditions, Pageable pageable);
}

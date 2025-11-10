package com.tist.service;

import com.tist.domain.Activity;
import com.tist.repository.ActivityRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;

public interface ActivityService extends AbstractEntityService<Activity, ActivityRepository> {

    Activity fetchAndUpdateBy(Activity source);

    Page<Activity> queryAll(Map<String, String> conditions, Pageable pageable);

    List<Activity> queryAll(Map<String, String> conditions);
}

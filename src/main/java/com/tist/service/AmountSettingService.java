package com.tist.service;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.tist.domain.AmountSetting;
import com.tist.repository.AmountSettingRepository;

/**
 * @author 柯伯昌
 */
public interface AmountSettingService extends AbstractEntityService<AmountSetting, AmountSettingRepository> {
}

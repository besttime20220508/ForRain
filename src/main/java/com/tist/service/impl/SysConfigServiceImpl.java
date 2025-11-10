package com.tist.service.impl;

import com.tist.domain.SysConfig;
import com.tist.repository.SysConfigRepository;
import com.tist.service.SysConfigService;
import org.springframework.stereotype.Component;

import javax.transaction.Transactional;

@Transactional
@Component("sysConfigService")
public class SysConfigServiceImpl extends GenericSysConfigServiceImpl<SysConfig, SysConfigRepository> implements SysConfigService {

}

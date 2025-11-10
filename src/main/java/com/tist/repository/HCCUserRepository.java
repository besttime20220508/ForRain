package com.tist.repository;

import com.tist.bean.validation.group.Update;
import com.tist.domain.HCCUser;

import javax.validation.constraints.NotEmpty;

public interface HCCUserRepository extends BaseRepository<HCCUser, String> {

    HCCUser findHCCUserByUserId(@NotEmpty(groups = {Update.class}) String userId);
}

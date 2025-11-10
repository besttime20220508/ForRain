//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.tist.service.impl;

import com.tist.bean.QueryContext;
import com.tist.domain.User;
import com.tist.repository.GenericUserRepository;
import com.tist.service.GenericUserService;
import com.tist.util.CrudServiceUtils;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;

public abstract class GenericUserServiceImpl<T extends User, R extends GenericUserRepository<T>> extends SimpleGenericUserServiceImpl<T, R> implements GenericUserService<T, R> {
    public GenericUserServiceImpl() {
    }

    public ResponseEntity<Resource> createExportResponseEntity(QueryContext queryContext) {
        return CrudServiceUtils.createExportExcelResponseEntity(queryContext, this, "使用者帳號清冊.xlsx");
    }
}

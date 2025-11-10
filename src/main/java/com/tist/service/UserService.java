//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.tist.service;

import com.tist.bean.FailBean;
import com.tist.domain.User;
import com.tist.repository.UserRepository;
import org.apache.poi.ss.usermodel.Sheet;
import org.springframework.scheduling.annotation.Async;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public interface UserService extends GenericUserService<User, UserRepository> {

    @Async
    CompletableFuture<FailBean> saveExcel(int start, int end, Sheet sheet, List<FailBean> failBeans);
}

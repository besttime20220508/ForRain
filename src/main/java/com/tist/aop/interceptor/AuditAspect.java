package com.tist.aop.interceptor;

import com.tist.domain.AbstractEntity;
import com.tist.security.SecurityContext;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 底層save方法攔截
 * <p>Edit 2024/12/26 userId欄位從純帳號改成名稱加帳號</p>
 */
@Aspect
@Component("com.tist.aop.interceptor.AuditAspect")
@Order
public class AuditAspect {

    @Pointcut("execution(* com.tist.repository.BaseRepository.save(..)) && args(com.tist.domain.AbstractEntity) && args(source)")
    public void save(AbstractEntity source) {
    }

    @Before(value = "save(source)", argNames = "source")
    public void saveAspect(AbstractEntity source) {
        UserIdentity identity = resolveUserIdentity();
        fillAuditInfo(source, identity.userName, identity.userId);
    }

    @Pointcut("execution(* com.tist.repository.BaseRepository.saveAll(..)) && args(java.util.List) && args(source)")
    public void saveAll(List<AbstractEntity> source) {
    }

    @Before(value = "saveAll(source)", argNames = "source")
    public void saveAllAspect(List<AbstractEntity> source) {
        UserIdentity identity = resolveUserIdentity();
        for (AbstractEntity abstractEntity : source) {
            fillAuditInfo(abstractEntity, identity.userName, identity.userId);
        }
    }

    /**
     * 過濾名稱，重新設置新userName、新userId
     * <p>目前只有過濾機器訪問 = 匿名使用者(anonymousUser)</p>
     *
     * @return 使用者訊息過濾後物件
     */
    private UserIdentity resolveUserIdentity() {
        String userName = SecurityContext.getUsername();
        String userId = SecurityContext.getUserId();

        if ("anonymousUser".equals(userName)) {
            return new UserIdentity("系統建置", "System");
        }
        return new UserIdentity(userName, userId);
    }

    /**
     * 填充建立、編輯者資訊共用邏輯
     *
     * @param entity   實體
     * @param userName 使用者名稱
     * @param userId   使用者帳號
     */
    private void fillAuditInfo(AbstractEntity entity, String userName, String userId) {
        if (entity.isCreateHook() && entity.getId() == null) {
            entity.setCreateTime(LocalDateTime.now());
            entity.setCreateUserId(userName + "(" + userId + ")");
        }
        if (entity.isModifyHook()) {
            entity.setModifyTime(LocalDateTime.now());
            entity.setModifyUserId(userName + "(" + userId + ")");
        }
    }

    /**
     * 內建類別，單純存取使用身分者訊息用
     */
    private static class UserIdentity {
        String userName;
        String userId;

        UserIdentity(String userName, String userId) {
            this.userName = userName;
            this.userId = userId;
        }
    }
}

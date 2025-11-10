package com.tist.web.admin;

import com.tist.bean.QueryContext;
import com.tist.domain.AbstractEntity;
import com.tist.domain.OperationLog;
import com.tist.domain.User;
import com.tist.domain.enum_package.OperationAction;
import com.tist.domain.enum_package.OperationMenu;
import com.tist.security.SecurityContext;
import com.tist.service.OperationLogService;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Objects;

/**
 * 共用控制器
 * <ul>
 *     <li>Controller前綴名稱小寫</li>
 *     <li>設置操作紀錄</li>
 *     <li>查詢前預設條件</li>
 * </ul>
 *
 * @author MingYe
 */
public abstract class BaseController<T extends AbstractEntity> {

    @Resource
    public OperationLogService operationLogService;

    /**
     * Controller前綴名稱小寫
     * 如有使用繼承寫法重用一些Controller Mapping，可拿來判斷當前使用哪個Controller
     */
    protected String controllerLowercaseName;

    @PostConstruct
    public void init() {
        Class<?> clazz = this.getClass();
        controllerLowercaseName = clazz.getSimpleName().replace("Controller", "").toLowerCase();
    }

    /**
     * 設置操作紀錄，方法重載，預設執行
     *
     * @param menu   操作選單
     * @param action 操作動作
     * @param note   詳細操作說明
     */
    protected void addOperationLog(OperationMenu menu, OperationAction action, String note) {
        addOperationLog(menu, action, note, Boolean.TRUE);
    }

    /**
     * 設置操作紀錄
     *
     * @param menu      操作選單
     * @param action    操作動作
     * @param note      詳細操作說明
     * @param isExecute 是否要執行
     */
    protected void addOperationLog(OperationMenu menu, OperationAction action, String note, boolean isExecute) {
        if (isExecute) {
            User currentUser = SecurityContext.getUser();
            HttpServletRequest request = ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder.getRequestAttributes())).getRequest();
            OperationLog operationLog = new OperationLog();
            operationLog.setUserId(Objects.nonNull(currentUser) ? currentUser.getUserId() : "system");
            operationLog.setName(Objects.nonNull(currentUser) ? currentUser.getName() : "system");
            operationLog.setDepartmentName(Objects.nonNull(currentUser) ? currentUser.getDepartment().getName() : "system");
            operationLog.setRemoteIp(request.getRemoteAddr());
            operationLog.setNote(note);
            operationLog.setOperationMenu(menu);
            operationLog.setOperationAction(action);
            operationLogService.save(operationLog);
        }
    }

    /**
     * 查詢前預設條件
     *
     * @param queryContext 查詢物件
     */
    protected void beforeQuery(QueryContext queryContext) {
        queryContext.getSorts().put("createTime", "desc");
    }

}

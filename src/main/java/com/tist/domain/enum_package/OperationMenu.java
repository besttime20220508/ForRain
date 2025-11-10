package com.tist.domain.enum_package;

import com.tist.util.Encodable;
import lombok.RequiredArgsConstructor;

/**
 * 操作選單
 *
 * @author MingYe
 */
@RequiredArgsConstructor
public enum OperationMenu implements Encodable {

    使用者管理("使用者管理"),
    單位管理("單位管理"),
    密碼規則設定("密碼規則設定"),
    登入登出紀錄("登入登出紀錄"),
    活動列表("活動列表"),
    檔案上傳列表("檔案上傳列表"),
    公告列表("公告列表"),
    問答管理("問答管理");

    private String code;

    OperationMenu(String code) {
        this.code = code;
    }

    @Override
    public String getCode() {
        return this.code;
    }

}

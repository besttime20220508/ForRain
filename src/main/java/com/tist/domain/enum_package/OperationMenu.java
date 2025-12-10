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
    問答管理("問答管理"),
    發放金額設定("發放金額設定"),
    新案管理("新案管理"),
    案件管理("案件管理"),
    全部案件查詢("全部案件查詢"),
    案件初審("案件初審"),
    案件複審("案件複審"),
    發放資料匯入社("發放資料匯入社"),
    申請資料匯入社("申請資料匯入社"),
    托補資料匯入社("托補資料匯入社"),
    發放資料匯入教("發放資料匯入教"),
    戶政資料匯出匯入社("戶政資料匯出匯入社"),
    戶政資料匯出匯入教("戶政資料匯出匯入教"),
    監護人清單匯入教("監護人清單匯入教"),
    本月匯入資料比對("本月匯入資料比對"),
    發放作業("發放作業"), 
    鎖帳及產出媒體檔("鎖帳及產出媒體檔"),
    發放清冊("發放清冊"),
    註銷清冊("註銷清冊");

    private String code;

    OperationMenu(String code) {
        this.code = code;
    }

    @Override
    public String getCode() {
        return this.code;
    }

}

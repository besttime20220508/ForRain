package com.tist.domain.enum_package;

import com.tist.util.Encodable;
import lombok.RequiredArgsConstructor;

/**
 * 操作動作
 *
 * @author MingYe
 */
@RequiredArgsConstructor
public enum OperationAction implements Encodable {

    查詢("查詢"),
    新增("新增"),
    編輯("編輯"),
    刪除("刪除"),
    檢視("檢視"),
    複製("複製"),
    匯出("匯出"),
    審核("審核"),
    下載("下載"),
    復原("復原"),
    補件("補件"),
    註銷("註銷")
    ;

    private String code;

    OperationAction(String code) {
        this.code = code;
    }

    @Override
    public String getCode() {
        return this.code;
    }

}

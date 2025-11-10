package com.tist.domain.enum_package;

import com.tist.util.Encodable;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

/**
 * 公告類型
 *
 */
@Getter
@RequiredArgsConstructor
public enum AnnouncementType implements Encodable {
    民眾公告("民眾公告"),
    後台公告("後台公告"),
    一般公告("一般公告"),
    系統訊息("系統訊息");

    @NonNull
    private final String code;
}

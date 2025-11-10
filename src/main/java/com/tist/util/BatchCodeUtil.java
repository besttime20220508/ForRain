package com.tist.util;

import java.time.LocalDateTime;
import java.util.Random;

/**
 * 批次碼產製工具
 * <p>EX:1140101_130101_1234 (日期 + 時間 + 隨機4碼)</p>
 */
public class BatchCodeUtil {

    public static String generateCode() {
        LocalDateTime now = LocalDateTime.now();
        // 民國年（西元年 - 1911）
        int rocYear = now.getYear() - 1911;
        // 民國年月日（補0至7位數）
        String rocDate = String.format("%03d%02d%02d", rocYear, now.getMonthValue(), now.getDayOfMonth());
        // 時分秒
        String time = String.format("%02d%02d%02d", now.getHour(), now.getMinute(), now.getSecond());
        // 隨機4位數字
        int randomNum = new Random().nextInt(10000); // 0 ~ 9999
        String randomCode = String.format("%04d", randomNum);
        // 組合成完整字串
        return rocDate + "_" + time + "_" + randomCode;
    }

}

package com.tist.util;

/**
 * 中文金額 for 報表用
 *
 * @author danicalai
 * @date 2025/10/2
 */
public class MoneyChineseUtils {

    private static final String[] hanArr = {"零", "壹", "貳", "參", "肆", "伍", "陸", "柒", "捌", "玖"};
    private static final String[] unitArr = {"", "拾", "佰", "仟", "萬", "拾", "佰", "仟", "億"};

    public static String convert(int amount) {
        if (amount == 0) return "零元整";

        String numStr = String.valueOf(amount);
        StringBuilder result = new StringBuilder();
        int len = numStr.length();
        boolean zeroFlag = false;

        for (int i = 0; i < len; i++) {
            int num = numStr.charAt(len - 1 - i) - '0';
            String han = hanArr[num];
            String unit = unitArr[i];

            if (num == 0) {
                if (!zeroFlag) {
                    zeroFlag = true;
                    if (i % 4 == 0) { // 萬、億要保留
                        result.insert(0, unit);
                    }
                }
            } else {
                zeroFlag = false;
                result.insert(0, han + unit);
            }
        }

        return result.toString()
                .replaceAll("零+", "零")
                .replaceAll("零萬", "萬")
                .replaceAll("零億", "億")
                .replaceAll("億萬", "億")
                .replaceAll("零$", "")
                + "元整";
    }

}

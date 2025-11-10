package com.tist.util;

public class IdNumberCheckUtil {

    public static boolean checkIdNumber(String number) {
        // 檢查格式是否正確
        if (number == null || !number.matches("^[A-Z][12]\\d{8}$")) {
            return false;
        }

        // 英文字母對應的數值表 (A = 10, B = 11, ..., Z = 35)
        int[] letterValues = {
                10, 11, 12, 13, 14, 15, 16, 17, 34, 18, 19, 20, 21,
                22, 35, 23, 24, 25, 26, 27, 28, 29, 32, 30, 31, 33
        };
        int[] weights = {9, 8, 7, 6, 5, 4, 3, 2, 1, 1};

        // 取得第一碼英文字母的數值
        char firstChar = number.charAt(0);
        int letterValue = letterValues[firstChar - 'A'];

        // 計算檢查碼
        int sum = (letterValue / 10) + (letterValue % 10 * 9);
        for (int i = 1; i <= 9; i++) {
            sum += (number.charAt(i) - '0') * weights[i];
        }

        // 驗證是否能被 10 整除
        return sum % 10 == 0;
    }

    public static boolean checkOldResidentCertificate(String number) {
        // 檢查格式是否正確
        if (number == null || !number.matches("^[A-Z][A-D]\\d{8}$")) {
            return false;
        }

        // 英文字母對應的數值表 (A = 10, B = 11, ..., Z = 35)
        int[] letterValues = {
                10, 11, 12, 13, 14, 15, 16, 17, 34, 18, 19, 20, 21,
                22, 35, 23, 24, 25, 26, 27, 28, 29, 32, 30, 31, 33
        };
        int[] weights = {9, 8, 7, 6, 5, 4, 3, 2, 1, 1};

        // 取得第一碼英文字母的數值
        char firstChar = number.charAt(0);
        int letterFirstValue = letterValues[firstChar - 'A'];
        // 取得第二碼英文字母的數值
        char secondChar = number.charAt(0);
        int letterSecondValue = letterValues[secondChar - 'A'];
        // 只取其個位數
        letterSecondValue = letterSecondValue % 10;

        // 計算檢查碼
        int sum = (letterFirstValue / 10) + (letterFirstValue % 10 * 9);
        sum += letterSecondValue * 8;
        for (int i = 2; i <= 9; i++) {
            sum += (number.charAt(i) - '0') * weights[i];
        }

        // 驗證是否能被 10 整除
        return sum % 10 == 0;
    }

    public static boolean checkNewResidentCertificate(String number) {
        // 檢查格式是否正確
        if (number == null || !number.matches("^[A-Z][89]\\d{8}$")) {
            return false;
        }

        // 英文字母對應的數值表 (A = 10, B = 11, ..., Z = 35)
        int[] letterValues = {
                10, 11, 12, 13, 14, 15, 16, 17, 34, 18, 19, 20, 21,
                22, 35, 23, 24, 25, 26, 27, 28, 29, 32, 30, 31, 33
        };
        int[] weights = {9, 8, 7, 6, 5, 4, 3, 2, 1, 1};

        // 取得第一碼英文字母的數值
        char firstChar = number.charAt(0);
        int letterValue = letterValues[firstChar - 'A'];

        // 計算檢查碼
        int sum = (letterValue / 10) + (letterValue % 10 * 9);
        for (int i = 1; i <= 9; i++) {
            sum += (number.charAt(i) - '0') * weights[i];
        }

        // 驗證是否能被 10 整除
        return sum % 10 == 0;
    }
}

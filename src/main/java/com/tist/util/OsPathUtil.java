package com.tist.util;

import java.io.File;

public class OsPathUtil {

    private static final String OS = System.getProperty("os.name").toLowerCase();

    /**
     * 判斷是否為 Windows 系統
     */
    public static boolean isWindows() {
        return OS.contains("win");
    }

    /**
     * 判斷是否為 Linux 或 Unix 類系統
     */
    public static boolean isUnixLike() {
        return OS.contains("nix") || OS.contains("nux") || OS.contains("mac");
    }

    /**
     * 取得系統的預設路徑分隔符號
     * Windows: \
     * Unix/Linux: /
     */
    public static String getPathSeparator() {
        return isWindows() ? "\\" : "/";
    }

    /**
     * 取得 Java 預設的系統分隔符（其實這是最安全的方式）
     */
    public static String getSystemSeparator() {
        return File.separator;
    }

    /**
     * 將傳入的路徑統一轉換成該系統的分隔符
     */
    public static String normalizePath(String path) {
        if (path == null) return null;
        return isWindows() ? path.replace("/", "\\") : path.replace("\\", "/");
    }
}

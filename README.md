# 新竹市育兒津貼加碼補助平台

## 系統版本

- Java 1.8
- Spring Boot 2.6.6
- mgov 2.6.6.1
- SQLServer
- Jasper 6.20.6

---

## 正式機(尚未建立)

- 主機位址：XX
- 帳號：
- 密碼：
- 部署位置：
- 網址：
- 網站登入帳號：
- 網站登入密碼：

---

## 測試機

### 測試機 1（10.111.1.147）

- 帳號：`tistvmadm`
- 密碼：`@@@@TiSt****`
- 部署位置：`/srv_ap/apache-tomcat-8.5.88/webapps/hsinchu-child-subsidy.war`
- 網址：https://bobi.tist.com.tw/hsinchu-child-subsidy/admin/login
- 網站登入帳號：`admin`
- 網站登入密碼：`1111`

### 測試機 2（10.111.1.148）

- 帳號：`tistvmadm`
- 密碼：`1QA2ws#ed$%^`
- 部署位置：`/opt/tomcat-9.0.104/hsinchu-child-subsidy.war`
- 網址：https://mobileteam.tist.com.tw/hsinchu-child-subsidy/admin/login
- 網站登入帳號：`admin`
- 網站登入密碼：`1111`

---

## GitLab、GitHub

- GitLab：<https://gitlab.com/tist88995/hsinchu-child-subsidy.git>
- GitHub：<https://github.com/tist88995/hsinchu-child-subsidy.git>

---

## 網頁功能清單、雛形

| name     | url                                                                                                                        |
|----------|----------------------------------------------------------------------------------------------------------------------------|
| 功能清單(委外) | https://docs.google.com/spreadsheets/d/18ZzHYD5uPTAyEBJoMtjUmb9NSrm4lptxb7NrwwQ3K_o/edit?pli=1&gid=567296194#gid=567296194 |
| 功能清單(內部) | https://docs.google.com/spreadsheets/d/1SX85h_yiIChPKU8qhPjAa3lxerm5SazA33w1ELektDo/edit?gid=163502022#gid=163502022       |
| 據點端雛形    | https://amaeza.axshare.com/?g=4                                                                                            |
| 據點業務端雛形  | https://1atr92.axshare.com/?g=4                                                                                            |
| 長青雛形     | https://bbff2l.axshare.com/?g=4                                                                                            |

---

## 視覺切版

- 視覺「主要切版」HTML、CSS、JS打包位置 https://drive.google.com/file/d/1NTJ6J5JqVsIxw58PnKMCFeBDNwzNhQDi/view?usp=sharing
- 主要切版

| name   | url                                                                        |
|--------|----------------------------------------------------------------------------|
| 登入頁    | http://hl.tist.com.tw/test_rosa/taipei_silverhair_sys/login.html           |
| 註冊     | https://hl.tist.com.tw/test_rosa/taipei_silverhair_sys/login-register.html |
| 忘記密碼   | https://hl.tist.com.tw/test_rosa/taipei_silverhair_sys/login-password.html |
| 首頁     | https://hl.tist.com.tw/test_rosa/taipei_silverhair_sys/index.html          |
| 查詢結果表格 | https://hl.tist.com.tw/test_rosa/taipei_silverhair_sys/inquire.html        |
| 表單(大)  | https://hl.tist.com.tw/test_rosa/taipei_silverhair_sys/form.html           |
| 表單(小)  | https://hl.tist.com.tw/test_rosa/taipei_silverhair_sys/form-sm.html        |
| 頁籤表單   | https://hl.tist.com.tw/test_rosa/taipei_silverhair_sys/tabs.html           |

- 其他系統切版(參考用)

| name   | url                                                                      | note      |
|--------|--------------------------------------------------------------------------|-----------|
| 元件範例   | https://hl.tist.com.tw/test_rosa/tycg_teenager_system/test.html          |           |
| 使用者管理  | https://hl.tist.com.tw/test_rosa/tycg_teenager_system/mold01-1.html      |           |
| 個案資料   | https://hl.tist.com.tw/test_rosa/tycg_teenager_system/mold04-2add.html   | 派案紀錄有浮動視窗 |
| 每月回報紀錄 | https://hl.tist.com.tw/test_rosa/tycg_teenager_system/mold04-2-2add.html | 有附件欄位     |

---

## 權限設置注意事項 `@ResponseBody` 方法的權限控管規則

為了避免使用者在未授權的情況下存取資料，所有帶有 `@ResponseBody` 的 API 方法，需遵守以下權限設定規則：

### 使用 2 個以上 `@PathVariable` 的情況

當 `@ResponseBody` 方法中包含兩個以上的 `@PathVariable`（例如：`/admin/xxx-xxx/{id}/{parentId}`）時：

- **必須加上 `@PermissionControl` 標註**，否則會永遠回傳 `Access Denied`
- 並需依下列步驟設定權限：
    1. 至「選單管理」中，編輯並**刷新該 Controller**
    2. 至「角色管理」中，進入目標角色的選單設定頁
    3. 勾選該 action 並儲存

完成以上步驟後，該角色才可正常存取此 API。

### 只有 0 或 1 個 `@PathVariable` 的情況

當 `@ResponseBody` 方法中 **僅包含 0 或 1 個 `@PathVariable`** 時：

- 若未加上 `@PermissionControl`，則所有角色預設可直接訪問（**前提是角色選單中未設限制**）
- **但只要加上 `@PermissionControl`，就會啟用權限機制**：
    - 同樣需執行「選單刷新」與「角色權限勾選」的步驟
    - 否則將無法訪問該 API（會回傳 `Access Denied`）

### 建議做法（統一管理）

為避免遺漏或誤判權限，建議：

> **所有含 `@ResponseBody` 的方法，皆加上 `@PermissionControl` 標註**

這樣可統一權限控管邏輯，避免潛在安全風險與誤會。

--- 

## 資料庫注意事項

- 關係到有序列號(流水號)的資料表，請在DB建立「序列」
- 重要!!! 記得先至DB建立序列，名稱範例：[tableName] + "_serial_num_"
- 並在 [serial_number.sql](src/main/resources/sql/serial_number.sql) 撰寫 ddl 紀錄
- 常用SQL↓

```sql
-- 建立序列
CREATE SEQUENCE tist_activity_information_serial_num_
START WITH 1   -- 設定序列從1開始
INCREMENT BY 1 -- 設定序列每次增加1
MINVALUE 0;    -- 最小值為0

-- 移除序列
DROP SEQUENCE IF EXISTS tist_activity_information_serial_num_;
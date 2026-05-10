package com.epsoft.trustme.excelUtils;

import java.util.List;
import java.util.Map;

/**
 * Central data provider for all test cases.
 * Each sheet in Excel = one test case's data.
 *
 * Excel Structure:
 * ─────────────────────────────────────────
 * Sheet: LoginData        → usename, password
 * Sheet: ProfileData      → firstname, lastname, phone
 * Sheet: JobSearchData    → keyword, location, jobType
 * ─────────────────────────────────────────
 */
public class ExcelDataProvider {

    // ── File Path ──────────────────────────────────────────────
    public static final String EXCEL_PATH =
            "src/test/resources/ExcelTestData/TestData.xlsx";

    // ── Sheet Names — one per test case/feature ────────────────
    public static final String SHEET_LOGIN       = "LoginData";
    public static final String SHEET_PROFILE     = "ProfileData";
    public static final String SHEET_JOB_SEARCH  = "JobSearchData";

    // ── Column Headers — must match Excel headers exactly ──────

    // LoginData sheet columns
    public static final String COL_USERNAME = "usename";
    public static final String COL_PASSWORD = "password";

    // ProfileData sheet columns
    public static final String COL_FIRSTNAME = "firstname";
    public static final String COL_LASTNAME  = "lastname";
    public static final String COL_PHONE     = "phone";

    // JobSearchData sheet columns
    public static final String COL_KEYWORD   = "keyword";
    public static final String COL_LOCATION  = "location";
    public static final String COL_JOB_TYPE  = "jobType";

    // ── Cache — avoids re-reading Excel on every scenario ──────
    private static Map<String, List<Map<String, String>>> cache;

    /**
     * Loads all sheets once and caches them.
     */
    private static Map<String, List<Map<String, String>>> getCache() {
        if (cache == null) {
            cache = ExcelReader.getAllSheets(EXCEL_PATH);
        }
        return cache;
    }

    /**
     * Generic method — get data from any sheet by name.
     */
    public static List<Map<String, String>> getSheetData(String sheetName) {
        List<Map<String, String>> data = getCache().get(sheetName);
        if (data == null || data.isEmpty()) {
            throw new RuntimeException("No data found in sheet: " + sheetName);
        }
        return data;
    }

    // ── Convenience methods per test case ──────────────────────

    public static List<Map<String, String>> getLoginData() {
        return getSheetData(SHEET_LOGIN);
    }

    public static List<Map<String, String>> getProfileData() {
        return getSheetData(SHEET_PROFILE);
    }

    public static List<Map<String, String>> getJobSearchData() {
        return getSheetData(SHEET_JOB_SEARCH);
    }
}

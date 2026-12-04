package com.admin_terminal.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * 資料庫連線設定
 *
 * 📝 同學請修改以下三個常數：
 *    - URL：你的資料庫名稱
 *    - USER：你的帳號
 *    - PASSWORD：你的密碼
 */
public class DBUtil {
    private static volatile boolean useSupabase = false;

    private static final String URL      = "jdbc:postgresql://localhost:5487/localproject";
    private static final String USER     = "postgres";
    private static final String PASSWORD = "postgres";
    private static final Properties env = new Properties();

    // 載入 JDBC 驅動程式（只需執行一次）
    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ 找不到 PostgreSQL JDBC Driver！");
            System.err.println("   請確認 lib/postgresql-42.7.3.jar 是否存在。");
            throw new RuntimeException(e);
        }
    }

    // 載入 .env 檔案 (也是只執行一次)
    static {
        try (FileInputStream fis = new FileInputStream(".env")) {
            env.load(fis);
        } catch (IOException e) {
            System.err.println("找不到 .env 檔案，或讀取失敗：" + e.getMessage());
        }
    }

    /**
     * 取得一條新的資料庫連線
     * ⚠️ 用完記得 close()！建議搭配 try-with-resources 使用：
     *
     *   try (Connection conn = DBUtil.getConnection()) {
     *       // ... 使用 conn ...
     *   }  // 自動 close
     */

//    getLocalConnection
    public static Connection getConnection() throws SQLException {
        if (useSupabase)  return getSupabaseConnection();
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static Connection getSupabaseConnection() throws SQLException {
        String url = env.getProperty("DEMO_SUPABASE_URL");
        String user = env.getProperty("DEMO_SUPABASE_USER");
        String password = env.getProperty("DEMO_SUPABASE_PASSWORD");
        return DriverManager.getConnection(url, user, password);
    }

    public static void activateSupabase() { useSupabase = true;}

    /** 測試連線是否正常 */
    public static boolean testConnection() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }

    public static boolean testConnection2() {
        try (Connection conn = getSupabaseConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}

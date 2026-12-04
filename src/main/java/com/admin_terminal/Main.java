package com.admin_terminal;

import com.admin_terminal.config.DBUtil;
import com.admin_terminal.view.MainView;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * 程式入口
 *
 * 📝 同學只要改 Banner 和 package 名稱就好，
 *    這個 Main 結構可以直接沿用。
 *
 * 編譯指令（Mac/Linux）：
 *   javac -cp "lib/*" -d out -encoding UTF-8 src/main/java/com/template/**\/*.java
 *
 * 執行指令：
 *   java -cp "out:lib/*" com.template.Main         (Mac/Linux)
 *   java -cp "out;lib\*" com.template.Main          (Windows)
 *
 * 或直接用：
 *   ./run.sh       (Mac/Linux)
 *   run.bat        (Windows)
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);


        try {
            // Step 1: 測試資料庫連線
            System.out.print("正在連線 local 資料庫...");
            if (DBUtil.testConnection()) {
                System.out.println(" ✅ 成功！\n");
            } else {
                System.out.println(" ❌ 失敗！");
                System.out.println("請確認：");
                System.out.println("  1. PostgreSQL 是否啟動");
                System.out.println("  2. DBUtil.java 中的帳密是否正確");
                System.out.println("  3. 資料庫 myproject 是否已建立");
                return;
            }

            // Step 1.1: 測試正式環境資料庫連線
            System.out.print("正在連線 supabase 資料庫...");
            String keyWord = "keyWord";
            if (DBUtil.testConnection2()) {
                System.out.println(" ✅ 成功！\n");
                System.out.println("若要連線正式資料庫，請輸入正確密鑰： ");
                if (scanner.nextLine().trim().equals(keyWord)){
                    DBUtil.activateSupabase();}
            } else {
                System.out.println(" ❌ 失敗！");
                System.out.println("請確認：");
                System.out.println("  1. 是否有網路");
                System.out.println("  2. .env 中的 url user password 是否正確");
                System.out.println("  3. 沒有也沒關係，用local測試就好");
            }


            // Step 2: 啟動主畫面
            MainView mainView = new MainView(scanner);
            mainView.start();

        } catch (Exception e) {
            System.err.println("❌ 發生未預期的錯誤: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
            System.out.println("\n程式結束。");
        }
    }
}

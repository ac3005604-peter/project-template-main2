package com.admin_terminal.service;

import com.admin_terminal.dao.ItemDAO;
import com.admin_terminal.dao.supabase.CategoryDAO;
import com.admin_terminal.dao.supabase.IndustryAndMarketDAO;
import com.admin_terminal.model.entity.IndustryAndMarket;
import com.admin_terminal.model.entity.relation.MarketCategory;
import com.admin_terminal.model.enums.Category;
import com.admin_terminal.model.enums.MarketType;

import java.util.Scanner;
import java.util.UUID;
import java.util.ArrayList;
import java.util.List;

import static com.admin_terminal.model.enums.MarketType.*;

/**
 * 項目服務 — 業務邏輯層
 *
 * 📝 Service 的職責：
 *    - 驗證資料（名稱不能空白、優先度範圍 1~5 等）
 *    - 組合多個 DAO 操作（例如：新增項目 + 寫入日誌）
 *    - 業務規則判斷（權限檢查、數量限制等）
 *
 * 📝 Service 不直接碰 Scanner 或 System.out（那是 View 的工作）
 *    Service 回傳結果讓 View 決定怎麼顯示。
 */
public class MarketService {

    private final Scanner scanner;
    private final CategoryDAO categoryDAO = new CategoryDAO();
    private final ItemDAO itemDAO = new ItemDAO();//先留著 不然要註解一堆還沒修改的程式碼
    private final IndustryAndMarketDAO industryAndMarketDAO = new IndustryAndMarketDAO();

    public MarketService(Scanner scanner) {  this.scanner = scanner; }

    // ==================== 查詢 ====================

    /** 查詢使用者的所有項目 */
    public List<IndustryAndMarket> getData(UUID userId) {
        return industryAndMarketDAO.findAllMarkets();
    }

    public List<IndustryAndMarket> findMarketsByCategory(int mkCatId) {
        return industryAndMarketDAO.findMarketsByCategory(mkCatId);
//        return industryAndMarketDAO.findMarketsByCategory(Integer.parseInt(mkCatId.trim()));
    }
//    public IndustryAndMarket findMarketsById(int mkid) {
//        return industryAndMarketDAO.findMarketsById(mkid).get(0);
//    }

    public IndustryAndMarket findMarketsById(int mkid) {
        List<IndustryAndMarket> list = industryAndMarketDAO.findMarketsById(mkid);
        // 防禦檢查：確保 list 不是 null 且裡面至少有一筆資料
        if (list == null || list.isEmpty()) {return null;}
        return list.get(0);
    }

    public void getMarketCatPicture() {
        List<MarketCategory> offlineList = categoryDAO.findAllMarketCategories(OFFLINE);
        System.out.println("\n─────────────  offline  ──────────────");
        System.out.println("| " + padRight("MkCatId", 8) + " | " + padRight("   name", 16));
        for(MarketCategory mc:offlineList) {
            System.out.println("| " + padRight(" "+mc.getMkCategoryId(), 8) + " | " + padRight(mc.getMkCategoryName(), 16));}
        List<MarketCategory> onlineList = categoryDAO.findAllMarketCategories(ONLINE);
        System.out.println("\n─────────────  online   ──────────────");
        System.out.println("| " + padRight("MkCatId", 8) + " | " + padRight("   name", 16));
        for(MarketCategory mc:onlineList) {
            System.out.println("| " + padRight(" "+mc.getMkCategoryId(), 8) + " | " + padRight(mc.getMkCategoryName(), 16));}
        List<MarketCategory> undefineList = categoryDAO.findAllMarketCategories(UNDEFINE);
        System.out.println("\n─────────────  undefine ──────────────");
        System.out.println("| " + padRight("MkCatId", 8) + " | " + padRight("   name", 16));
        for(MarketCategory mc:undefineList) {
            System.out.println("| " + padRight(" "+mc.getMkCategoryId(), 8) + " | " + padRight(mc.getMkCategoryName(), 16));}
    }
    public String getMarketCatName(int catId){
        return categoryDAO.findMarketCategory(catId).getMkCategoryName();
    }


    // ==================== 新增 ====================


    public void updateMarketInfo(UUID mkuid) {
        String columnName = null;
        IndustryAndMarket m = industryAndMarketDAO.findMarketsByUid(mkuid).get(0);

        System.out.println("\n| 目前市集資料為：");
        System.out.println("| " + padRight("    1.name", 16) + " | " + padRight("2.type", 7) + " | " + padRight("3.catId", 10) + " | " + padRight("4.visible", 8) + " |");
        System.out.println("| " + padRight(m.getMkName(), 16) + " | " + padRight(m.getMkType(), 7) + " | "
                + padRight(m.getMkCategoryId() + ":" + m.getMkCategory().getMkCategoryName(), 10) + " | " + padRight(" "+m.getIsVisible(), 8) + " |");
        System.out.println("| " + padRight("    5.introduce", 16) + " | ");
        System.out.println(m.getMkIntroduce());
        System.out.println("| " + padRight("    6.mapAddress", 16) + " | ");
        System.out.println(m.getMapAddress());

        do {
        System.out.print("\n輸入要修改的資料欄位 (1-6)(0:返回主選單)： ");
        int input3 = readInt();
        switch (input3) {
                case 1 -> { columnName="mk_name";
                    System.out.println("市集名稱不要超過八個中文字");
                }
                case 2 -> { columnName="mk_type";
                    System.out.println("mk_type 目前只能輸入 ( online / offline )");
                }
                case 3 -> { columnName="category_id";
                    System.out.println("category_id 目前只能輸入正確的 id 數字");
                }
                case 4 -> { columnName="is_visible";
                    System.out.println("目前只能輸入 ( true / false )");
                }
                case 5 -> { columnName="mk_introduce";
                    System.out.println("(建議在筆記本先寫好，複製貼上，按enter)");
                }
                case 6 -> { columnName="map_address";
                    System.out.println("(建議在筆記本先寫好，複製貼上，按enter)");
                }
                case 0 -> { System.out.println("👋 回選單~~"); return; }
                default -> {columnName= null; System.out.println("❌ 無效選項"); }
            }
        } while (columnName== null);

        System.out.println("\n輸入欄位 "+columnName+" 的完整替換內容：");
        String input4 = readLine();
        if ( input4.isBlank() ) {
            System.out.println("❌ 輸入內容不能為空，已取消修改。");
            return;
        }
        industryAndMarketDAO.updateMarket(m.getMkuid(),columnName,input4);
    }



    /**
     * 新增項目（含驗證）
     * @return 錯誤訊息列表，空代表成功
     */
//    public List<String> createMarket(MarketType marketType,MarketCategory mkCatId, String mkName, String mkIntroduce, Boolean isVisible, String mapAddress, UUID adminUid) {
    public void createMarket() {
        IndustryAndMarket newMarket = new IndustryAndMarket();

        System.out.println("\n創建新商圈，請確認是否知道正確的 商圈標籤 category_id? (y/n)  ");
        switch (readLine()) {
            case "y" -> {
                System.out.print("\n實體商圈輸入 1，線上商圈輸入 2 ： ");
                int marketTypeInput = readInt();
                while ( marketTypeInput != 1 && marketTypeInput != 2) {
                    System.out.println("❌ 目前只能輸入 1(OFFLINE) 或 2(ONLINE)，請再次輸入：");
                    marketTypeInput = readInt();}
                newMarket.setMkType((marketTypeInput == 1) ?  OFFLINE :  ONLINE);

                System.out.print("\n請輸入 MarketCategory category_id： ");
                int mkCatIdInput = readInt();
                while ( getMarketCatName(mkCatIdInput).isEmpty()) {
                    System.out.println("❌ 資料庫不存在此 category_id，請再次輸入：");
                    mkCatIdInput = readInt();}
                newMarket.setMkCategoryId(mkCatIdInput);

                System.out.print("\n請輸入 商圈名稱 (不得超過八個字)： ");
                String mkNameInput = readLine();
                while ( mkNameInput.strip().equals("")) {
                    System.out.println("❌ 商圈名稱不得為 空，請再次輸入：");
                    mkNameInput = readLine();}
                while ( mkNameInput.strip().length()>8) {
                    System.out.println("❌ 商圈名稱超過 八個字，請再次輸入：");
                    mkNameInput = readLine();}
                newMarket.setMkName(mkNameInput);

                System.out.print("\n請輸入 商圈描述： ");
                String mkIntroduceInput = readLine();
                while ( mkIntroduceInput.strip().equals("")) {
                    System.out.println("❌ 商圈描述不得為 空，請再次輸入：");
                    mkIntroduceInput = readLine();}
                while ( mkIntroduceInput.strip().length()>800) {
                    System.out.println("❌ 商圈描述超過 兩百字，請再次輸入：");
                    mkIntroduceInput = readLine();}
                newMarket.setMkIntroduce(mkIntroduceInput);

                System.out.print("\n請輸入 商圈地圖(內嵌googleMap 或 網址)： ");
                String mapAddressInput = readLine();
//                while ( mapAddressInput.strip().equals("")) {
//                    System.out.println("❌ 商圈地圖不得為 空，請再次輸入：");
//                    mapAddressInput = readLine();}
                newMarket.setMapAddress(mapAddressInput);

                System.out.print("\n創建完成直接上線 輸入 1 ， 不上線 輸入 2： ");
                int isVisibleInput = readInt();
                while ( isVisibleInput != 1 && isVisibleInput != 2) {
                    System.out.println("❌ 目前只能輸入 1(TRUE) 或 2(FALSE)，請再次輸入：");
                    isVisibleInput = readInt();}
                newMarket.setIsVisible( (isVisibleInput == 1) ?  true : false);

                System.out.println((industryAndMarketDAO.insertMarket(newMarket,null)) ?
                        "成功新增新商圈："+mkNameInput : "新增商圈失敗" );
            }

            case "n" -> System.out.println("👋 返回選單，請先查看 [3] 或 [99] ");
            default -> System.out.println("👋 輸入錯誤，將返回選單，請先查看 [3] 或 [99] ");
        }
//        return IndustryAndMarket ;
    }



//    --------------------------------------------------------------------
// 2. 輔助方法：根據視覺寬度在右側補齊半形空格
private String padRight(Object obj, int targetWidth) {
    String text = (obj == null) ? "" : String.valueOf(obj);
    int currentWidth = getDisplayWidth(text);
    int spacesToAdd = Math.max(0, targetWidth - currentWidth);
    return text + " ".repeat(spacesToAdd); // 若為 Java 8，請看下方註解
}

    // 3. 輔助方法：計算字串實際佔用的半形格數（中文字與全形符號算 2 格，英數算 1 格）
    private int getDisplayWidth(String text) {
        int width = 0;
        for (char c : text.toCharArray()) {
            // 判斷是否為 ASCII 以外的字元（如中文、全形標點）
            width += (c > 0x7F) ? 2 : 1;
        }
        return width;
    }

    /** 讀取一行輸入（去除前後空白） */
    private String readLine() {
        return scanner.nextLine().trim();
    }

    /** 讀取整數（輸入錯誤回傳 -1） */
    private int readInt() {
        try {
            return Integer.parseInt(readLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}

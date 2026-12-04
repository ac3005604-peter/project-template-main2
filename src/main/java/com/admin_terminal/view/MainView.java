package com.admin_terminal.view;

import com.admin_terminal.dao.UserDAO;
import com.admin_terminal.model.Item;
import com.admin_terminal.model.User;
import com.admin_terminal.model.entity.IndustryAndMarket;
import com.admin_terminal.model.entity.relation.MarketCategory;
import com.admin_terminal.model.enums.Category;
import com.admin_terminal.model.stats.BigPictureStats;
import com.admin_terminal.model.stats.MarketPictureStats;
import com.admin_terminal.service.ItemService;
import com.admin_terminal.service.MarketService;
import com.admin_terminal.service.DashboardService;


import java.time.format.DateTimeFormatter;
import java.util.*;

import static com.admin_terminal.model.enums.MarketType.*;

/**
 * 主畫面 — CLI 選單與使用者互動
 *
 * 📝 View 的職責：
 *    - 顯示選單（System.out.println）
 *    - 接收輸入（Scanner）
 *    - 呼叫 Service 處理業務邏輯
 *    - 顯示結果
 *
 * 📝 View 不直接碰 SQL 或 DAO！
 */

//41 創商圈  創標籤  修改標籤  改變資料庫user欄位UID
public class MainView {

    private final Scanner scanner;
    private User currentUser;
    private final UserDAO userDAO = new UserDAO();

    private final ItemService itemService = new ItemService();
    private final MarketService marketService;
    private final DashboardService dashboardService = new DashboardService();
    private final int dd = 1;

    private UUID rememberMkUid = null;
    void setRememberMkUid(UUID mkuid){ rememberMkUid = mkuid;}

    private int marketCatId = 0;
    void setMarketCat(int mkCatId){ marketCatId = mkCatId;}
    private String marketCatName = "";
    void setMarketCat(String mkCatname){ marketCatName = mkCatname;}

    private int prodCatId = 0;
    void setProdCat(int prodCatId){ prodCatId = prodCatId;}
    private String prodCatName = "";
    void setProdCat(String prodCatname){ prodCatname = prodCatname;}

    private int prodSubcatId = 0;
    void setProdSubcat(int prodSubcatId){ prodSubcatId = prodSubcatId;}
    private String prodSubcatName = "";
    void setProdSubcat(String prodSubcatname){ prodSubcatName = prodSubcatName;}


    public MainView(Scanner scanner) {
        this.scanner = scanner;
        this.marketService = new MarketService(scanner);
    }

    // ==================== 啟動 ====================

    /** 應用程式入口 */
    public void start() {
        printBanner();

        // 登入/註冊迴圈
        while (currentUser == null) {
            System.out.println("\n[1] 登入  [2] 註冊  [0] 離開");
            System.out.print("> ");
            switch (readLine()) {
                case "1" -> login();
                case "2" -> register();
                case "0" -> { System.out.println("👋 再見！"); return; }
                default -> System.out.println("❌ 無效選項");
            }
        }

        // 進入主選單
        mainMenu();
    }

    // ==================== 登入/註冊 ====================

    private void login() {
        System.out.print("帳號: ");
        String username = readLine();
        System.out.print("密碼: ");
        String password = readLine();

        // 簡易密碼 hash（教學用，正式環境請用 BCrypt）
        String hash = Integer.toHexString(password.hashCode());

        currentUser = userDAO.login(username, hash);
        if (currentUser == null) {
            System.out.println("❌ 帳號或密碼錯誤！");
        } else {
            System.out.println("✅ 歡迎回來，" + currentUser.getUsername() + "！");
        }
    }

    private void register() {
        System.out.print("帳號（3~30 字元）: ");
        String username = readLine();
        if (username.length() < 3 || username.length() > 30) {
            System.out.println("❌ 帳號長度必須在 3~30 字元之間");
            return;
        }
        System.out.print("密碼: ");
        String password = readLine();
        if (password.length() < 4) {
            System.out.println("❌ 密碼至少 4 個字元");
            return;
        }

        String hash = Integer.toHexString(password.hashCode());
        int id = userDAO.register(username, hash);
        if (id > 0) {
            System.out.println("✅ 註冊成功！請重新登入。");
        }
    }

    // ==================== 主選單 ====================

    private void mainMenu() {
        while (true) {
            System.out.println("\n═══════════════════════ 變數集 ═══════════════════════");
            System.out.println("  mkUID：" + rememberMkUid );
            System.out.println("  商圈分類   category_id： " + marketCatId+ ". " + marketCatName );
            System.out.println("  商品主標籤 category_id： " + prodCatId+ ". " + prodCatName );
            System.out.println("  次標籤  subcategory_id： " + prodSubcatId+ ". " + prodSubcatName );
            System.out.println("\n═══════════════════════ 主選單 ═══════════════════════");
            System.out.println("📋  [1]  查看有效資料數量         [11] 查看所有資料數量  ");
            System.out.println("🔍  [2]  查找特定商圈 meta        [3] 查找 商圈分類id  ");
//            System.out.println("🔍 [2] 查看特定商圈  [32] 🔍 查看特定商店");
//            System.out.println("🔍 [2] 查看特定商圈  [32] 🔍 查看特定商店  [33] 🔍 查看特定商品");
            System.out.println("🛑    <<  meta修改 需先查 [2]  或 [9] 手動存 mkUID >>");
            System.out.println("🛑    <<  [99] 存 MK category_id   >>");
            System.out.println(" ➕ [41] 創建 市集/商圈 Mk        [411] MkMeta資料修改");

            System.out.println("═══════════════════════ 還沒做 ═══════════════════════");
            System.out.println(" ➕ [42] 創建 商圈分類 MkCat      [422] 商圈分類修改");
            System.out.println(" ➕ [51] 創建 商品主標籤 ProCat   [511] 主標籤修改");
            System.out.println(" ➕ [52] 創建 次標籤 ProSubCat    [522] 次標籤修改");
            System.out.println(" ➕ [53] 創建 Mk_ProCat_Relation  [533] 多對多修改");

            System.out.println("✏️  [6]  查看特定用戶 Profile     [66] 用戶管理");
            System.out.println("✏️  [71] 查看特定攤販 Shop        [711] admin 攤販管理");
            System.out.println("✏️  [72] 查看特定商品 Product     [722] admin 商品管理");
            System.out.println("🗑️  [73] 查看特定留言 Review      [733] 違規留言管理");
            System.out.println("📊  [7]  DEMO 查看未分類 local 商圈資料 (沒分類沒意義)");
            System.out.println("📊  [8]  製作報表");
//            System.out.println("[77] 📊 DEMO 查看 supabase資料");
            System.out.println("🚪  [0]  登出");
            System.out.print("> ");

            switch (readLine()) {
//                case "1" -> listItems();
//                case "2" -> addItem();
//                case "3" -> filterByCategory();
//                case "31" -> addMkCat();
//                case "32" -> addPdCat();
//                case "33" -> addPdSubCat();
//                case "4" -> editItem();
                case "1" ->  { seeBigPicture(); readLine();              }
                case "11" -> { seeBigPictureAllData(); readLine();       }
                case "2" ->    filterByMkType();
                case "3" ->    seeMarketCatPicture();
                case "41" -> { marketService.createMarket(); readLine(); }
                case "411" -> {
                    if (rememberMkUid==null) System.out.println("尚未設定 mkuid，請再次確認");
                    if (rememberMkUid!=null) updateMarket(rememberMkUid); readLine();}
                case "5" -> deleteItem();
                case "6" -> showStats();
                case "7" -> { showData(); readLine(); }
                case "9" -> {
                    System.out.println("輸入 mkUID：");
                    setRememberMkUid(readUid());
                }
                case "99" -> {
                    System.out.println("輸入 MarketCategory 的 category_id：");
                    setMarketCat(readInt());
                    setMarketCat(marketService.getMarketCatName(marketCatId));
                    if (marketCatName.equals("")) setMarketCat(0);
                }

                case "0" -> {
                    System.out.println("👋 已登出");
                    currentUser = null;
                    return;
                }
                default -> System.out.println("❌ 無效選項");
            }
        }
    }

    // ==================== 功能實作 ====================
//-------------------------重這邊開始寫----------------------

    private void seeBigPicture(){
        BigPictureStats stats = dashboardService.getBigPictureStats();
        System.out.println("\n─────────────  資料庫輪廓：實體  ──────────────");
        System.out.println("|   IndustryAndMarket 有： "+ stats.marketCount()  +" 筆資料");
        System.out.println("| 其中           Shop 有： "+ stats.shopCount()    +" 筆資料");
        System.out.println("| 並販賣了    Product 有： "+ stats.productCount() +" 筆資料");
        System.out.println("| 用戶留下     Review 有： "+ stats.reviewCount()  +" 筆資料");
        System.out.println("| 有效用戶    Profile 有： "+ stats.profileCount() +" 筆資料");

        System.out.println("\n─────────────  資料庫輪廓：關係  ──────────────");
        System.out.println("|                MarketCategory 有： "+ stats.mkCatCount()     +" 筆資料");
        System.out.println("|               ProductCategory 有： "+ stats.proCatCount()    +" 筆資料");
        System.out.println("|            ProductSubcategory 有： "+ stats.proSubcatCount() +" 筆資料");
        System.out.println("| IMsAndProductCategoryRelation 有： "+ stats.catRelationCount()+" 筆資料");

        System.out.println("\n──────────── 資料庫輪廓：其他資訊 ─────────────");
        System.out.println("| 開發資訊 RequirementRequest 有： "+ stats.reqRequestCount()    +" 筆資料");
        System.out.println("\n");
    }

    private void seeBigPictureAllData(){
        BigPictureStats stats = dashboardService.getBigPictureStatsAllData();
        System.out.println("\n─────────────  資料庫全部：實體  ──────────────");
        System.out.println("|   IndustryAndMarket 有： "+ stats.marketCount()  +" 筆資料");
        System.out.println("| 其中           Shop 有： "+ stats.shopCount()    +" 筆資料");
        System.out.println("| 並販賣了    Product 有： "+ stats.productCount() +" 筆資料");
        System.out.println("| 用戶留下     Review 有： "+ stats.reviewCount()  +" 筆資料");
        System.out.println("| 所有用戶    Profile 有： "+ stats.profileCount() +" 筆資料");

        System.out.println("\n─────────────  資料庫全部：關係  ──────────────");
        System.out.println("|                MarketCategory 有： "+ stats.mkCatCount()     +" 筆資料");
        System.out.println("|               ProductCategory 有： "+ stats.proCatCount()    +" 筆資料");
        System.out.println("|            ProductSubcategory 有： "+ stats.proSubcatCount() +" 筆資料");
        System.out.println("| IMsAndProductCategoryRelation 有： "+ stats.catRelationCount()+" 筆資料");

        System.out.println("\n──────────── 資料庫：其他資訊  ─────────────");
        System.out.println("| 開發資訊 RequirementRequest 有： "+ stats.reqRequestCount()    +" 筆資料");
        System.out.println("\n");
    }

    private void seeMarketCatPicture() {
        marketService.getMarketCatPicture();
        System.out.print("\n是否要儲存 MarketCategoryId? (y/n)  ");
        boolean flag = true;
        while (flag) {
            switch (readLine()) {
                case "y" -> {
                    System.out.print("\n輸入要儲存的 Id?  ");
                    setMarketCat(readInt());
                    setMarketCat(marketService.getMarketCatName(marketCatId));
                    return;
                }
                case "n" -> { System.out.println("👋 回選單~"); return; }
                default -> System.out.println("❌ 您輸入了無效選項");
            }
        }
    }

    private void seeCatPictureAllData(){

    }


    private void filterByMkType(){
        System.out.println("\n[1] 實體市集  [2] 線上電商  [3] 未上線商圈  [0] 返回");
        System.out.print("> ");
        boolean flag = true;
        while (flag) {
            switch (readInt()) {
                case 1 -> {
                    List<MarketCategory> mkTypeList = dashboardService.selectMarketCategory(OFFLINE);
                    System.out.println("\n有效 市集位置分類：");
                    for (MarketCategory mc : mkTypeList) {
                        System.out.println("分類編號：" + mc.getMkCategoryId() + " ，名稱：" + mc.getMkCategoryName());
                    }
                    filterByMkType2(mkTypeList); return;
                }
                case 2 -> {
                    List<MarketCategory> mkTypeList = dashboardService.selectMarketCategory(ONLINE);
                    System.out.println("\n有效 電商主商品分類：");
                    for (MarketCategory mc : mkTypeList) {
                        System.out.println("分類編號：" + mc.getMkCategoryId() + " ，名稱：" + mc.getMkCategoryName());
                    }
                    filterByMkType2(mkTypeList); return;
                }
                case 3 -> {
                    List<MarketCategory> mkTypeList = dashboardService.selectMarketCategory(UNDEFINE);
                    System.out.println("\n未上線 商圈分類別：");
                    for (MarketCategory mc : mkTypeList) {
                        System.out.println("分類編號：" + mc.getMkCategoryId() + " ，名稱：" + mc.getMkCategoryName());
                    }
                    filterByMkType2(mkTypeList); return;
                }
                case 0 -> { System.out.println("👋 回選單~"); return; }
                default -> System.out.println("❌ 無效選項");
                }
            }
        }
    private void filterByMkType2(List<MarketCategory> mkTypeList){
        Map<Integer,String> filter1= new HashMap<>();
        Map<Integer,String> filter2= new HashMap<>();
        for (MarketCategory mc:mkTypeList){
                filter1.put(mc.getMkCategoryId(),mc.getMkCategoryName());
        }

        System.out.print("\n請輸入您要查看的分類編號：");
        int input1 = readInt();
        while (input1 == -1 || !filter1.containsKey(input1)) {
            System.out.println("❌ 您輸入了錯誤的編號，請再次輸入：");
            input1 = readInt();}

        List<IndustryAndMarket> mkList= marketService.findMarketsByCategory(input1);
        if (!mkList.isEmpty()){ System.out.println("\n此分類，含有底下商圈： \n");
            for (IndustryAndMarket im:mkList){
                filter2.put(im.getMkid(),im.getMkName());
                System.out.println("編號："+im.getMkid()+" ，名稱："+im.getMkName());}

            System.out.print("\n請輸入您要查看的商圈編號：");
            int input2 = readInt();
            while (input2 == -1 || !filter2.containsKey(input2)) {
                System.out.println("❌ 您輸入了錯誤的編號，請再次輸入：");
                input2 = readInt();}

            IndustryAndMarket t = marketService.findMarketsById(input2);
            MarketPictureStats stats = dashboardService.getMarketPictureStats(t.getMkuid());
            System.out.println("\n"+t.getMkCategory().getMkCategoryName()+t.getMkType().getDisplayName()+"  "+t.getMkName()+"，商圈介紹："+t.getMkIntroduce());
            System.out.println("UID是："+t.getMkuid()+"\n地圖網址是："+t.getMapAddress());
            System.out.println("創建時間是："+t.getCreatedAt().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))+"\n目前是否可以被 seller選擇："+t.getIsVisible());
            System.out.println("商圈資料包含 "+stats.shopCount()+"個攤商， "+stats.productCount()+"個商品，以及 "+stats.reviewCount()+"個評論");
            System.out.print("\n是否要儲存 商圈 "+t.getMkName()+" 的 UID  (y/n)：");
            boolean flag = true;
            while (flag) {
                switch (readLine()) {
                    case "y" -> { setRememberMkUid(t.getMkuid()); return; }
                    case "n" -> { System.out.println("👋 回選單~"); return; }
                    default -> System.out.println("❌ 您輸入了無效選項");
                }
            }
        }
        if (mkList.isEmpty()){  System.out.println("此分類編號底下 未存在任何有效商圈，請先確認XXXX");}
    }

    /** DEMO local data */
    private void showData() {
        System.out.println("\n── 📊 local data ──");
        List<IndustryAndMarket> demoData = marketService.getData(currentUser.getUid());
        if (demoData.isEmpty()) {
            System.out.println("\n📭 沒有任何項目，快查程式碼哪裡寫錯了！");
            return;
        }
        System.out.println("\n── 商圈資料（共 " + demoData.size() + " 筆）──");
        for (IndustryAndMarket data : demoData) {
            System.out.println(data.listDisplay());
        }
    }

    private void updateMarket(UUID rememberMkUid){
        marketService.updateMarketInfo(rememberMkUid);
    }



    // ==================== 工具方法 ====================

    private void printBanner() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║      📋 市集小幫手 終端機維運系統 📋     ║");
        System.out.println("║             （修改中）                 ║");
        System.out.println("╚════════════════════════════════════════╝");
    }

    /** 讀取一行輸入（去除前後空白） */
    private String readLine() { return scanner.nextLine().trim();}

    /** 讀取整數（輸入錯誤回傳 -1） */
    private int readInt() {
        try {   return Integer.parseInt(readLine());
        } catch (NumberFormatException e) {//  System.out.println("❌ 您的輸入 不是純數字");
            return -1; }
    }

    private UUID readUid() { UUID mkuid;
        String inputUid = readLine().trim(); // 先去除前後可能誤貼到的空白
        try {  mkuid = UUID.fromString(inputUid);
            return mkuid;
        } catch (IllegalArgumentException e) {// 當使用者輸入的不是標準 36 字元 UUID 格式（例如亂打字或少貼一碼）時會進到這裡
            System.out.println("❌ UID 格式不正確，請確認輸入的是完整的 UUID。");
            return null;
        }

    }
























    /** 查看所有項目 */
    private void listItems() {
        List<Item> items = itemService.getMyItems(currentUser.getId());
        if (items.isEmpty()) {
            System.out.println("\n📭 還沒有任何項目，快去新增一個吧！");
            return;
        }
        System.out.println("\n── 我的項目（共 " + items.size() + " 筆）──");
        for (Item item : items) {
            System.out.println(item.listDisplay());
        }
    }

    /** 新增項目 */
    private void addItem() {
        System.out.println("\n── 新增項目 ──");

        System.out.print("名稱: ");
        String name = readLine();

        System.out.println("類別：");
        for (Category c : Category.values()) {
            System.out.printf("  %s %s (%s)%n", c.getIcon(), c.getDisplayName(), c.name());
        }
        System.out.print("輸入類別代碼: ");
        String category = readLine();

        System.out.print("說明（可留空）: ");
        String desc = readLine();
        if (desc.isBlank()) desc = null;

        System.out.print("優先度（1~5）: ");
        int priority = readInt();

        List<String> errors = itemService.createItem(name, category, desc, priority, currentUser.getId());
        if (errors.isEmpty()) {
            System.out.println("✅ 新增成功！");
        } else {
            System.out.println("❌ 新增失敗：");
            errors.forEach(e -> System.out.println("   - " + e));
        }
    }

    /** 依類別篩選 */
    private void filterByCategory() {
        System.out.println("選擇類別：");
        for (Category c : Category.values()) {
            System.out.printf("  %s %s (%s)%n", c.getIcon(), c.getDisplayName(), c.name());
        }
        System.out.print("輸入類別代碼: ");
        String category = readLine().toUpperCase();

        List<Item> items = itemService.getByCategory(currentUser.getId(), category);
        if (items.isEmpty()) {
            System.out.println("📭 該類別沒有項目");
        } else {
            System.out.println("\n── " + category + "（共 " + items.size() + " 筆）──");
            items.forEach(i -> System.out.println(i.listDisplay()));
        }
    }

    /** 編輯項目 */
    private void editItem() {
        System.out.print("輸入項目 ID: ");
        int id = readInt();

        Item item = itemService.getById(id, currentUser.getId());
        if (item == null) {
            System.out.println("❌ 找不到該項目或沒有權限");
            return;
        }

        System.out.println("目前內容：" + item.display());
        System.out.print("新名稱（按 Enter 跳過）: ");
        String name = readLine();
        if (!name.isBlank()) item.setName(name);

        System.out.print("新說明（按 Enter 跳過）: ");
        String desc = readLine();
        if (!desc.isBlank()) item.setDescription(desc);

        System.out.print("新優先度 1~5（按 Enter 跳過）: ");
        String priStr = readLine();
        if (!priStr.isBlank()) {
            try { item.setPriority(Integer.parseInt(priStr)); }
            catch (NumberFormatException e) { /* 忽略 */ }
        }

        if (itemService.updateItem(item, currentUser.getId())) {
            System.out.println("✅ 更新成功！");
        } else {
            System.out.println("❌ 更新失敗");
        }
    }

    /** 刪除項目 */
    private void deleteItem() {
        System.out.print("輸入要刪除的項目 ID: ");
        int id = readInt();

        System.out.print("確定要刪除嗎？(y/n): ");
        if (!"y".equalsIgnoreCase(readLine())) {
            System.out.println("已取消");
            return;
        }

        if (itemService.deleteItem(id, currentUser.getId())) {
            System.out.println("✅ 已刪除");
        } else {
            System.out.println("❌ 刪除失敗（找不到或沒權限）");
        }
    }

    /** 統計資料 */
    private void showStats() {
        System.out.println("\n── 📊 統計 ──");
        String stats = itemService.getStats(currentUser.getId());
        if (stats.isBlank()) {
            System.out.println("  還沒有資料");
        } else {
            System.out.print(stats);
        }
    }


}

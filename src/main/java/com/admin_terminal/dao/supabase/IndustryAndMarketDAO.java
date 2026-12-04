package com.admin_terminal.dao.supabase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import com.admin_terminal.config.DBUtil;
import com.admin_terminal.model.entity.relation.MarketCategory;
import com.admin_terminal.model.entity.relation.ProductCategory;
import com.admin_terminal.model.entity.IndustryAndMarket;
import com.admin_terminal.model.entity.BaseEntity;
import com.admin_terminal.model.enums.MarketType;

public class IndustryAndMarketDAO {

    public void updateMarket(UUID mkuid, String columName, String content){
        String sql = "UPDATE industry_and_markets SET " + columName + " = ? WHERE mkuid = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setObject(1, content,java.sql.Types.OTHER);
            pstmt.setObject(2, mkuid);

            // 執行 executeUpdate() 才會真正寫入資料庫！
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("欄位內容更新成功");
            } else {
                System.out.println("⚠️ UID找不到對應的市集資料，未更新任何內容");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }




    // =========================================================================
    // 區塊一：市集本身的新增與查詢 (industry_and_markets)
    // =========================================================================

    /**
     * 新增一個市集/商圈
     * PostgreSQL 的 mk_uid 若有設定預設值 gen_random_uuid()，可不傳或由 Java 產生 UUID.randomUUID()
     */
    public boolean insertMarket(IndustryAndMarket market, UUID adminId) {
        // ⚠️ 請確認資料表實際欄位名稱（例如 mk_type, mk_name, mk_introduce, mk_category_id, map_address）
//        String sql = "INSERT INTO industry_and_markets " +
//                "(mk_uid, mk_type, mk_name, mk_introduce, mk_category_id, map_address, is_visible, is_active, created_at, updated_at, changed_by) " +
//                "VALUES (?, ?, ?, ?, ?, ?, true, true, NOW(), NOW(), ?)";
        String sql = "INSERT INTO industry_and_markets " +
                "( mk_type, category_id, mk_name, mk_introduce, map_address, is_visible) VALUES ( ?, ?, ?, ?, ?, ?)";
//                "( mk_type, category_id, mk_name, mk_introduce, map_address, is_visible, user_id) VALUES ( ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

//            pstmt.setObject(1, UUID.randomUUID()); // 由後端產生全新的 UUID
            pstmt.setString(1, market.getMkType().name()); // Enum 轉成字串存入資料庫
            pstmt.setInt(2, market.getMkCategoryId());
            pstmt.setString(3, market.getMkName());
            pstmt.setString(4, market.getMkIntroduce());
//            pstmt.setInt(5, market.getMkCategory().getMkCategoryId()); // ⚠️ 取出市集大類的 ID
            pstmt.setString(5, market.getMapAddress());
            pstmt.setBoolean(6,market.getIsVisible());
//            pstmt.setObject(7, adminId);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 查詢所有啟用中的市集（順便 JOIN 出市集大類名稱，CLI 顯示才看得出屬於哪個大類）
     */
    /**
    public List<IndustryAndMarket> findAllMarkets() {
        List<IndustryAndMarket> list = new ArrayList<>();
        // ⚠️ 請確認 JOIN 的主鍵與外鍵欄位名稱
        String sql = "SELECT im.*, mc.category_name AS mc_name " +
                "FROM industry_and_markets im " +
                "LEFT JOIN market_categories mc ON im.mk_category_id = mc.id " +
                "WHERE im.is_active = true ORDER BY im.mkid";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                IndustryAndMarket market = new IndustryAndMarket();
                market.setMkid(rs.getInt("mkid"));
                market.setMkuid(rs.getObject("mk_uid", UUID.class));

                // 字串轉回 Java Enum（加個 null 防呆）
                String typeStr = rs.getString("mk_type");
                if (typeStr != null) {
                    market.setMkType(MarketType.valueOf(typeStr));
                }

                market.setMkName(rs.getString("mk_name"));
                market.setMkIntroduce(rs.getString("mk_introduce"));
                market.setMapAddress(rs.getString("map_address"));

                // 組裝巢狀的 MarketCategory 物件
                MarketCategory mc = new MarketCategory();
                mc.setMkCategoryId(rs.getInt("mk_category_id"));
                mc.setMkCategoryName(rs.getString("mc_name")); // 透過 SQL JOIN 撈出來的名稱
                market.setMkCategory(mc);

                mapBaseEntity(rs, market);
                list.add(market);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
     **/




    // =========================================================================
    // 區塊二：市集與商品分類的多對多設定 (market_category_relations) - Admin 核心功能！
    // =========================================================================

    /**
     * 為某個市集「綁定」一個允許販售的商品主分類
     * 如果之前綁定過但被停用(is_active=false)，則重新啟用；沒有的話就新增一筆
     */
    public boolean bindProductCategoryToMarket(UUID marketUid, int productCategoryId, UUID adminId) {
        // 先檢查關聯表是否已經存在這組配對
        String checkSql = "SELECT id, is_active FROM market_category_relations WHERE market_uid = ? AND category_id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {

            checkStmt.setObject(1, marketUid);
            checkStmt.setInt(2, productCategoryId);

            try (ResultSet rs = checkStmt.executeQuery()) {
                if (rs.next()) {
                    // 已經存在：如果原本是停用狀態，就把它重新改回 true
                    if (!rs.getBoolean("is_active")) {
                        String updateSql = "UPDATE market_category_relations SET is_active = true, updated_at = NOW(), changed_by = ? WHERE id = ?";
                        try (PreparedStatement updateStmt = conn.prepareStatement(updateSql)) {
                            updateStmt.setObject(1, adminId);
                            updateStmt.setInt(2, rs.getInt("id"));
                            return updateStmt.executeUpdate() > 0;
                        }
                    }
                    return true; // 原本就已經是啟用狀態，直接回傳成功
                }
            }

            // 不存在：新增一筆關聯紀錄
            String insertSql = "INSERT INTO market_category_relations (market_uid, category_id, is_visible, is_active, created_at, updated_at, changed_by) " +
                    "VALUES (?, ?, true, true, NOW(), NOW(), ?)";
            try (PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {
                insertStmt.setObject(1, marketUid);
                insertStmt.setInt(2, productCategoryId);
                insertStmt.setObject(3, adminId);
                return insertStmt.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 查詢某個市集目前「已經綁定」了哪些商品主分類
     */
    public List<ProductCategory> findBoundCategoriesByMarket(UUID marketUid) {
        List<ProductCategory> list = new ArrayList<>();
        String sql = "SELECT pc.* FROM product_categories pc " +
                "JOIN market_category_relations mcr ON pc.id = mcr.category_id " +
                "WHERE mcr.market_uid = ? AND mcr.is_active = true AND pc.is_active = true " +
                "ORDER BY pc.id";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setObject(1, marketUid);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    ProductCategory pc = new ProductCategory();
                    pc.setPdCategoryId(rs.getInt("id"));
                    pc.setPdCategoryName(rs.getString("category_name"));
                    mapBaseEntity(rs, pc);
                    list.add(pc);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * 解除某個市集與商品分類的綁定（軟刪除）
     */
    public boolean unbindProductCategoryFromMarket(UUID marketUid, int productCategoryId, UUID adminId) {
        String sql = "UPDATE market_category_relations SET is_active = false, updated_at = NOW(), changed_by = ? " +
                "WHERE market_uid = ? AND category_id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setObject(1, adminId);
            pstmt.setObject(2, marketUid);
            pstmt.setInt(3, productCategoryId);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // =========================================================================
    // 共用私有工具：填入 BaseEntity 審計欄位
    // =========================================================================

    private void mapBaseEntity(ResultSet rs, BaseEntity entity) throws SQLException {
        entity.setIsVisible(rs.getBoolean("is_visible"));
        entity.setIsActive(rs.getBoolean("is_active"));

        Timestamp created = rs.getTimestamp("created_at");
        if (created != null) entity.setCreatedAt(created.toLocalDateTime());

        Timestamp updated = rs.getTimestamp("updated_at");
        if (updated != null) entity.setUpdatedAt(updated.toLocalDateTime());

        entity.setUserId(rs.getObject("user_id", UUID.class));
    }







    // 1. 查詢全部（呼叫共用 executeQuery，不傳參數）
    public List<IndustryAndMarket> findAllMarkets() {
        String sql = "SELECT im.*, mc.category_name " +
                "FROM industry_and_markets im " +
                "LEFT JOIN market_categories mc ON im.category_id = mc.category_id " +
                "WHERE im.is_active = true ORDER BY im.mkid";
        return executeQuery(sql);
    }

    // 2. 依大類查詢（呼叫共用 executeQuery，傳入一個 int 參數，只要一行就寫完！）
    public List<IndustryAndMarket> findMarketsByCategory(int categoryId) {
        String sql = "SELECT im.*, mc.category_name " +
                "FROM industry_and_markets im " +
                "LEFT JOIN market_categories mc ON im.category_id = mc.category_id " +
                "WHERE im.category_id = ? AND im.is_active = true ORDER BY im.updated_at ASC";
        return executeQuery(sql, categoryId);
    }

    // 3. 依大類查詢（呼叫共用 executeQuery，傳入一個 int 參數，只要一行就寫完！）
    public List<IndustryAndMarket> findMarketsById(int mkid) {
        String sql = "SELECT im.*, mc.category_name " +
                "FROM industry_and_markets im " +
                "LEFT JOIN market_categories mc ON im.category_id = mc.category_id " +
                "WHERE im.mkid = ? AND im.is_active = true";
        return executeQuery(sql, mkid);
    }

    // 4. 依大類查詢（呼叫共用 executeQuery，傳入一個 int 參數，只要一行就寫完！）
    public List<IndustryAndMarket> findMarketsByUid(UUID mkuid) {
        String sql = "SELECT im.*, mc.category_name " +
                "FROM industry_and_markets im " +
                "LEFT JOIN market_categories mc ON im.category_id = mc.category_id " +
                "WHERE im.mkuid = ? ";
        return executeQuery(sql, mkuid);
    }

    // ==================== 共用方法（融合老師範本的精華） ====================

    /** 🔧 執行查詢並回傳 List（支援任意數量與型別的參數，如 UUID、int、String） */
    private List<IndustryAndMarket> executeQuery(String sql, Object... params) {
        List<IndustryAndMarket> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // 自動把傳進來的參數依序塞進 ? 佔位符
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ 查詢市集失敗: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
        return list;
    }

    /** 🔧 將 ResultSet 轉換為 IndustryAndMarket 物件 */
    private IndustryAndMarket mapRow(ResultSet rs) throws SQLException {
        IndustryAndMarket market = new IndustryAndMarket();
        market.setMkid(rs.getInt("mkid"));
        market.setMkuid(rs.getObject("mkuid", UUID.class));

        String typeStr = rs.getString("mk_type");
        market.setMkType(MarketType.fromString(typeStr));
//        if (typeStr != null) {
//            market.setMkType(MarketType.valueOf(typeStr));
//        }

        market.setMkName(rs.getString("mk_name"));
        market.setMkIntroduce(rs.getString("mk_introduce"));
        market.setMapAddress(rs.getString("map_address"));
        market.setMkCategoryId(rs.getInt("category_id"));


        MarketCategory mc = new MarketCategory();
        mc.setMkCategoryId(rs.getInt("category_id"));
        mc.setMkCategoryName(rs.getString("category_name"));
//        try {// 如果該 SQL 查詢沒有 JOIN 分類表，就自動略過不報錯
//            mc.setMkCategoryName(rs.getString("category_name"));
//        } catch (SQLException ignored) {}
        market.setMkCategory(mc);

        mapBaseEntity(rs, market);
        return market;
    }
}
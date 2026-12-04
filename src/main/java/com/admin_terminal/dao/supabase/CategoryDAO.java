package com.admin_terminal.dao.supabase;

import com.admin_terminal.config.DBUtil;
import com.admin_terminal.model.entity.relation.MarketCategory;
import com.admin_terminal.model.entity.relation.ProductCategory;
import com.admin_terminal.model.entity.relation.ProductSubcategory;
import com.admin_terminal.model.entity.BaseEntity;
import com.admin_terminal.model.enums.MarketType;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CategoryDAO {

    // =========================================================================
    // 區塊一：市集大類 (market_categories)
    // =========================================================================

    public boolean insertMarketCategory(String name, UUID adminId) {
        String sql = "INSERT INTO market_categories (category_name, is_visible, is_active, created_at, updated_at, changed_by) " +
                "VALUES (?, true, true, NOW(), NOW(), ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setObject(2, adminId);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<MarketCategory> findAllMarketCategories(MarketType marketType) {
        List<MarketCategory> list = new ArrayList<>();
//        String sql = "SELECT * FROM market_categories WHERE is_active = true ORDER BY id"; // ⚠️ 請確認你的主鍵欄位名稱是否為 id
        String sql = "SELECT * FROM market_categories WHERE is_active = true AND ((? = '' AND type IS NULL) OR type = ?) ORDER BY created_at";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)){
             pstmt.setString(1, marketType.getSqlString());
             pstmt.setString(2, marketType.getSqlString());

             ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                MarketCategory mc = new MarketCategory();
                mc.setMkCategoryId(rs.getInt("category_id")); // ⚠️ 替換成你的實際欄位名
                mc.setMkCategoryName(rs.getString("category_name")); // ⚠️ 替換成你的實際欄位名
                mapBaseEntity(rs, mc); // 呼叫最底下的共用小工具
                list.add(mc);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }


    public MarketCategory findMarketCategory(int mkCatId) {
        List<MarketCategory> list = new ArrayList<>();
            String sql = "SELECT * FROM market_categories WHERE is_active = true AND category_id = ? ";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setInt(1, mkCatId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                MarketCategory mc = new MarketCategory();
                mc.setMkCategoryId(rs.getInt("category_id")); // ⚠️ 替換成你的實際欄位名
                mc.setMkCategoryName(rs.getString("category_name")); // ⚠️ 替換成你的實際欄位名
                mapBaseEntity(rs, mc); // 呼叫最底下的共用小工具
                list.add(mc);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        if (list.isEmpty()){
            System.out.println("資料庫沒有 active 的 marketCategoryId:"+mkCatId);
            return new MarketCategory("");
        }
        return list.get(0);
    }





    // =========================================================================
    // 區塊二：商品主分類 (product_categories)
    // =========================================================================

    public boolean insertProductCategory(String name, UUID adminId) {
        String sql = "INSERT INTO product_categories (category_name, is_visible, is_active, created_at, updated_at, changed_by) " +
                "VALUES (?, true, true, NOW(), NOW(), ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setObject(2, adminId);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<ProductCategory> findAllProductCategories() {
        List<ProductCategory> list = new ArrayList<>();
        String sql = "SELECT * FROM product_categories WHERE is_active = true ORDER BY id";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                ProductCategory pc = new ProductCategory();
                pc.setPdCategoryId(rs.getInt("id"));
                pc.setPdCategoryName(rs.getString("category_name"));
                mapBaseEntity(rs, pc);
                list.add(pc);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // =========================================================================
    // 區塊三：商品子分類 (product_subcategories) - 重點：多了一個主分類的外鍵
    // =========================================================================

    public boolean insertProductSubcategory(int parentCategoryId, String name, UUID adminId) {
        // ⚠️ 請確認外鍵欄位名稱（例如 category_id 或 parent_id）
        String sql = "INSERT INTO product_subcategories (category_id, subcategory_name, is_visible, is_active, created_at, updated_at, changed_by) " +
                "VALUES (?, ?, true, true, NOW(), NOW(), ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, parentCategoryId);
            pstmt.setString(2, name);
            pstmt.setObject(3, adminId);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 根據「主分類 ID」查詢底下的所有子分類（CLI 選單超好用！）
    public List<ProductSubcategory> findSubcategoriesByParentId(int parentCategoryId) {
        List<ProductSubcategory> list = new ArrayList<>();
        String sql = "SELECT * FROM product_subcategories WHERE category_id = ? AND is_active = true ORDER BY id";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, parentCategoryId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    ProductSubcategory sub = new ProductSubcategory();
                    sub.setPdSubcategoryId(rs.getInt("id"));
                    sub.setPdSubcategoryName(rs.getString("subcategory_name"));
                    // 如果你的 ProductSubcategory 裡面有放 ProductCategory 物件，也可以在這裡 set 進去
                    mapBaseEntity(rs, sub);
                    list.add(sub);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // =========================================================================
    // 區塊四：通用狀態修改（軟刪除 / 隱藏） - 三張表都可以用！
    // =========================================================================
    //UID 用途要修改，先跑起來再說
    /**
     * 停用任一分類（軟刪除）
     * @param tableName 只能傳入安全的資料表常數，例如 "product_categories"
     * @param id 要停用的分類 ID
     */
    public boolean deactivateCategory(String tableName, int id, UUID adminId) {
        // 簡單白名單防呆，避免 SQL Injection
        if (!tableName.equals("market_categories") &&
                !tableName.equals("product_categories") &&
                !tableName.equals("product_subcategories")) {
            throw new IllegalArgumentException("不允許的資料表名稱");
        }

        String sql = "UPDATE " + tableName + " SET is_active = false, updated_at = NOW(), changed_by = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setObject(1, adminId);
            pstmt.setInt(2, id);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // =========================================================================
    // 共用私有工具：自動把資料庫的審計欄位塞進 BaseEntity
    // =========================================================================

    private void mapBaseEntity(ResultSet rs, BaseEntity entity) throws SQLException {
        entity.setIsVisible(rs.getBoolean("is_visible"));
        entity.setIsActive(rs.getBoolean("is_active"));

        Timestamp created = rs.getTimestamp("created_at");
        if (created != null) entity.setCreatedAt(created.toLocalDateTime());

        Timestamp updated = rs.getTimestamp("updated_at");
        if (updated != null) entity.setUpdatedAt(updated.toLocalDateTime());

        // PostgreSQL 讀取 UUID
//        entity.setUserId(rs.getObject("user_id", UUID.class));
    }
}
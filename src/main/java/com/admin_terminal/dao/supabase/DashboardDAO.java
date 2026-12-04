package com.admin_terminal.dao.supabase;

import com.admin_terminal.config.DBUtil;
import com.admin_terminal.model.stats.BigPictureStats;//dto
import com.admin_terminal.model.stats.MarketPictureStats;

import java.sql.*;
import java.util.UUID;

public class DashboardDAO {

    public BigPictureStats getBigPictureStats() {
        String sql = """
            SELECT 
                (SELECT COUNT(*) FROM industry_and_markets WHERE is_active = true) AS market_count,
                (SELECT COUNT(*) FROM sellers WHERE is_active = true) AS shop_count,
                (SELECT COUNT(*) FROM products WHERE is_active = true) AS product_count,
                (SELECT COUNT(*) FROM pd_reviews WHERE is_active = true) AS review_count,
                (SELECT COUNT(*) FROM profiles WHERE is_active = true) AS profile_count,
                (SELECT COUNT(*) FROM market_categories) AS mkCat_count,
                (SELECT COUNT(*) FROM product_categories) AS proCat_count,
                (SELECT COUNT(*) FROM product_subcategories) AS proSubcat_count,
                (SELECT COUNT(*) FROM market_category_relations) AS catRelation_count,
                (SELECT COUNT(*) FROM plans) AS reqRequest_count
            """;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            if (rs.next()) {
                return new BigPictureStats(
                        rs.getInt("market_count"),
                        rs.getInt("shop_count"),
                        rs.getInt("product_count"),
                        rs.getInt("review_count"),
                        rs.getInt("profile_count"),
                        rs.getInt("mkCat_count"),
                        rs.getInt("proCat_count"),
                        rs.getInt("proSubcat_count"),
                        rs.getInt("catRelation_count"),
                        rs.getInt("reqRequest_count")
                );
            }
        } catch (SQLException e) {
            System.err.println("❌ Dachboard 查詢 BigPictureStats 失敗: " + e.getMessage());
        }
        return new BigPictureStats(0, 0, 0, 0, 0,0,0,0,0,0);
    }

    public BigPictureStats getBigPictureStatsAllDate() {    String sql = """
            SELECT 
                (SELECT COUNT(*) FROM industry_and_markets) AS market_count,
                (SELECT COUNT(*) FROM sellers) AS shop_count,
                (SELECT COUNT(*) FROM products) AS product_count,
                (SELECT COUNT(*) FROM pd_reviews) AS review_count,
                (SELECT COUNT(*) FROM profiles) AS profile_count,
                (SELECT COUNT(*) FROM market_categories) AS mkCat_count,
                (SELECT COUNT(*) FROM product_categories) AS proCat_count,
                (SELECT COUNT(*) FROM product_subcategories) AS proSubcat_count,
                (SELECT COUNT(*) FROM market_category_relations) AS catRelation_count,
                (SELECT COUNT(*) FROM plans) AS reqRequest_count
            """;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            if (rs.next()) {
                return new BigPictureStats(
                        rs.getInt("market_count"),
                        rs.getInt("shop_count"),
                        rs.getInt("product_count"),
                        rs.getInt("review_count"),
                        rs.getInt("profile_count"),
                        rs.getInt("mkCat_count"),
                        rs.getInt("proCat_count"),
                        rs.getInt("proSubcat_count"),
                        rs.getInt("catRelation_count"),
                        rs.getInt("reqRequest_count")
                );
            }
        } catch (SQLException e) {
            System.err.println("❌ Dachboard 查詢 BigPictureStats 失敗: " + e.getMessage());
        }
        return new BigPictureStats(0, 0, 0, 0, 0,0,0,0,0,0);
    }





    public MarketPictureStats getMarketPictureStats(UUID mkuid) {
        String sql = """
            SELECT 
                (SELECT COUNT(*) FROM sellers WHERE sellers.is_active = true AND sellers.mkuid = ?) AS shop_count,
                (SELECT COUNT(*) FROM products INNER JOIN sellers ON sellers.spuid = products.spuid WHERE sellers.is_active = true AND products.is_active = true AND sellers.mkuid = ?) AS product_count,
                (SELECT COUNT(*) FROM pd_reviews INNER JOIN products ON pd_reviews.pduid = products.pduid INNER JOIN sellers ON sellers.spuid = products.spuid WHERE sellers.is_active = true AND products.is_active = true AND pd_reviews.is_active = true AND sellers.mkuid = ?) AS review_count,         
                (SELECT COUNT(*) FROM product_categories) AS proCat_count,
                (SELECT COUNT(*) FROM product_subcategories) AS proSubcat_count,
                (SELECT COUNT(*) FROM market_category_relations) AS catRelation_count
            """;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);) {

            for (int i = 1; i <= 3; i++) {
                pstmt.setObject(i, mkuid);
            }

            try(ResultSet rs = pstmt.executeQuery()){
            if (rs.next()) {
                return new MarketPictureStats(
                        rs.getInt("shop_count"),
                        rs.getInt("product_count"),
                        rs.getInt("review_count"),
                        rs.getInt("proCat_count"),
                        rs.getInt("proSubcat_count"),
                        rs.getInt("catRelation_count")
                );
            }}
        } catch (SQLException e) {
            System.err.println("❌ Dachboard 查詢 MarketPictureStats 失敗: " + e.getMessage());
        }
        return new MarketPictureStats(0, 0, 0, 0, 0,0);
    }


}

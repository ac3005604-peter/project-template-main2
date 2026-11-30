package com.admin_terminal.dao.supabase;

import com.admin_terminal.config.DBUtil;
import com.admin_terminal.model.stats.BigPictureStats;//dto
import java.sql.*;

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
            System.err.println("❌ Dachboard 查詢失敗: " + e.getMessage());
        }
        return new BigPictureStats(0, 0, 0, 0, 0,0,0,0,0,0);
    }
}

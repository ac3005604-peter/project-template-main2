package com.admin_terminal.model.stats;

public record MarketPictureStats(
        int shopCount,    // 欄位 2：商店數量
        int productCount,  // 欄位 3：商品數量
        int reviewCount,  // 欄位 3：商品數量
        int proCatCount,  // 欄位 3：商品數量
        int proSubcatCount,  // 欄位 3：商品數量
        int catRelationCount  // 欄位 3：商品數量
) {}


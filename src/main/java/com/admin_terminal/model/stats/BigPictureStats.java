package com.admin_terminal.model.stats;

public record BigPictureStats (
        int marketCount,  // 欄位 1：市集數量
        int shopCount,    // 欄位 2：商店數量
        int productCount,  // 欄位 3：商品數量
        int reviewCount,  // 欄位 3：商品數量
        int profileCount,  // 欄位 3：商品數量
        int mkCatCount,  // 欄位 3：商品數量
        int proCatCount,  // 欄位 3：商品數量
        int proSubcatCount,  // 欄位 3：商品數量
        int catRelationCount,  // 欄位 3：商品數量
        int reqRequestCount  // 欄位 3：商品數量
) {}
// 用法：每次查詢資料庫，就把當下的數字打包進去
//DashboardStats stats = new DashboardStats(15, 42, 300);

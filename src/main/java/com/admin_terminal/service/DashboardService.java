package com.admin_terminal.service;

import com.admin_terminal.dao.supabase.CategoryDAO;
import com.admin_terminal.dao.supabase.DashboardDAO;
import com.admin_terminal.dao.supabase.IndustryAndMarketDAO;
import com.admin_terminal.model.entity.IndustryAndMarket;
import com.admin_terminal.model.entity.relation.MarketCategory;
import com.admin_terminal.model.enums.MarketType;
import com.admin_terminal.model.stats.BigPictureStats;
import com.admin_terminal.model.stats.MarketPictureStats;

import java.util.List;
import java.util.UUID;


public class DashboardService {

    private final DashboardDAO dashboardDAO = new DashboardDAO();
    private final CategoryDAO categoryDAO = new CategoryDAO();
    private final IndustryAndMarketDAO industryAndMarketDAO = new IndustryAndMarketDAO();

    // ==================== 查詢 ====================

    public BigPictureStats getBigPictureStats() {
        return dashboardDAO.getBigPictureStats();
    }
    public BigPictureStats getBigPictureStatsAllData() {return dashboardDAO.getBigPictureStatsAllDate();}
    public MarketPictureStats getMarketPictureStats(UUID mkuid) { return dashboardDAO.getMarketPictureStats(mkuid); }

    public List<MarketCategory> selectMarketCategory(MarketType marketType) {
        return categoryDAO.findAllMarketCategories(marketType);
    }
//    public List<IndustryAndMarket> findMarketsByCategory(int mkCatId) {
//        return industryAndMarketDAO.findMarketsByCategory(mkCatId);
////        return industryAndMarketDAO.findMarketsByCategory(Integer.parseInt(mkCatId.trim()));
//    }
//    public IndustryAndMarket findMarketsById(int mkid) {
//        return industryAndMarketDAO.findMarketsById(mkid).get(0);
//    }


}

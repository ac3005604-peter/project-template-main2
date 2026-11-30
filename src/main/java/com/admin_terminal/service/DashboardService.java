package com.admin_terminal.service;

import com.admin_terminal.dao.supabase.DashboardDAO;
import com.admin_terminal.model.stats.BigPictureStats;
import java.sql.SQLException;

import java.util.UUID;


public class DashboardService {

    private final DashboardDAO dashboardDAO = new DashboardDAO();


    // ==================== 查詢 ====================

    public BigPictureStats getBigPictureStats() {
        return dashboardDAO.getBigPictureStats();
    }



}

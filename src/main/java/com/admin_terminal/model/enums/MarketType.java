package com.admin_terminal.model.enums;

public enum MarketType {
    OFFLINE("實體市集", ""),
    ONLINE("線上電商", ""),
    UNDEFINE("尚未分類", "");

    private final String displayName;
    private final String icon;

    MarketType(String displayName, String icon) {
        this.displayName = displayName;
        this.icon = icon;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getIcon() {
        return icon;
    }


    /**
     * 從字串轉換（資料庫讀取時使用）
     */
    public static MarketType fromString(String s) {
        if (s == null || s.isBlank()) {
            return UNDEFINE;
        }

        try {
            return valueOf(s.toUpperCase());
        } catch (IllegalArgumentException e) {
            return UNDEFINE;
        }
    }

}
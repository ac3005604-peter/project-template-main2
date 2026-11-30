package com.admin_terminal.model.enums;

public enum UserType {
    Anonymous("未登錄者", ""),
    User("一般用戶", ""),
    Seller("店主/賣家", ""),
    Admin("管理者", "");

    private final String displayName;
    private final String icon;

    UserType(String displayName, String icon) {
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
    public static UserType fromString(String s) {
        try {
            return valueOf(s.toUpperCase());
        } catch (IllegalArgumentException e) {
            return Anonymous;
        }
    }

}
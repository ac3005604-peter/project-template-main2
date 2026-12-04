package com.admin_terminal.model.entity.relation;

import com.admin_terminal.model.entity.BaseEntity;
import com.admin_terminal.model.enums.MarketType;

import java.util.UUID;

public class MarketCategory extends BaseEntity {

    private int categoryId;
    private String categoryName;
    private MarketType type;

    public MarketCategory() {
    }

    public MarketCategory(String categoryName) {
        this.categoryName = categoryName;
    }

    public int getMkCategoryId() {
        return categoryId;
    }

    public void setMkCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getMkCategoryName() {
        return categoryName;
    }

    public void setMkCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public MarketType getMkType() {
        return type;
    }

    public void setMkType(MarketType type) {
        this.type = type;
    }
}

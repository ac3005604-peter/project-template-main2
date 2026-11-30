package com.admin_terminal.model.entity.relation;

import com.admin_terminal.model.entity.BaseEntity;

public class ProductCategory extends BaseEntity {

    private int categoryId;
    private String categoryName;

    public int getPdCategoryId() {
        return categoryId;
    }

    public void setPdCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getPdCategoryName() {
        return categoryName;
    }

    public void setPdCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
}

package com.admin_terminal.model.entity.relation;

import com.admin_terminal.model.entity.BaseEntity;

public class ProductSubcategory extends BaseEntity {

    private int subcategoryId;
    private ProductCategory productCategory;
    private String subcategoryName;
    private String groupName;

    public int getPdSubcategoryId() {
        return subcategoryId;
    }

    public void setPdSubcategoryId(int categoryId) {
        this.subcategoryId = categoryId;
    }

    public String getPdSubcategoryName() {
        return subcategoryName;
    }

    public void setPdSubcategoryName(String categoryName) {
        this.subcategoryName = categoryName;
    }
}

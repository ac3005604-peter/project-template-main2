package com.admin_terminal.model.entity;

import com.admin_terminal.model.entity.relation.MarketCategory;
import com.admin_terminal.model.enums.MarketType;
import java.util.UUID;

public class IndustryAndMarket extends BaseEntity{

    private int mkid;
    private UUID mkuid;
    private MarketType mkType;
    private String mkName;
    private String mkIntroduce;
    private int mkCategoryId;
    private MarketCategory mkCategory;
    private String mapAddress;






    /** CLI 顯示格式
    public String display() {
        String stars = "★".repeat(priority) + "☆".repeat(5 - priority);
        return String.format("%s [%d] %s %s  %s  %s",
                status.getIcon(), id, category.getIcon(), name, stars,
                description != null ? description : "");
    }
     */

    /** 列表顯示（簡短） */
    public String listDisplay() {
        return String.format("  %s [%d] %s %s", mkuid, mkid, mkIntroduce, mkName);
    }




    public int getMkid() {
        return mkid;
    }

    public void setMkid(int mkid) {
        this.mkid = mkid;
    }

    public UUID getMkuid() {
        return mkuid;
    }

    public void setMkuid(UUID mkuid) {
        this.mkuid = mkuid;
    }

    public MarketType getMkType() {
        return mkType;
    }

    public void setMkType(MarketType mkType) {
        this.mkType = mkType;
    }

    public String getMkName() {
        return mkName;
    }

    public void setMkName(String mkName) {
        this.mkName = mkName;
    }

    public String getMkIntroduce() {
        return mkIntroduce;
    }

    public void setMkIntroduce(String mkIntroduce) {
        this.mkIntroduce = mkIntroduce;
    }

    public int getMkCategoryId() { return mkCategoryId; }

    public void setMkCategoryId(int mkCategoryId) { this.mkCategoryId = mkCategoryId; }

    public MarketCategory getMkCategory() {
        return mkCategory;
    }

    public void setMkCategory(MarketCategory mkCategory) {
        this.mkCategory = mkCategory;
    }

    public String getMapAddress() {
        return mapAddress;
    }

    public void setMapAddress(String mapAddress) {
        this.mapAddress = mapAddress;
    }
}

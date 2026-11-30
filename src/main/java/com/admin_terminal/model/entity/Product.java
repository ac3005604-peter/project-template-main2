package com.admin_terminal.model.entity;

import com.admin_terminal.model.entity.relation.ProductSubcategory;

import java.time.LocalDateTime;
import java.util.UUID;

public class Product extends BaseEntity{

    private int pdid;
    private UUID pduid;
    private UUID spuid;
    private ProductSubcategory spType;
    private String pdName;
    private String pdIntroduce;

    private boolean haveStock;
    private int priceOrigin;
    private int priceNew; //也是不確定最後會不會用到
    private String unit;
    private String imageUrl;
    private String redirectUrl; //也是不確定最後會不會用到


    public int getPdid() {
        return pdid;
    }

    public void setPdid(int pdid) {
        this.pdid = pdid;
    }

    public UUID getPduid() {
        return pduid;
    }

    public void setPduid(UUID pduid) {
        this.pduid = pduid;
    }

    public UUID getSpuid() {
        return spuid;
    }

    public void setSpuid(UUID spuid) {
        this.spuid = spuid;
    }

    public ProductSubcategory getSpType() {
        return spType;
    }

    public void setSpType(ProductSubcategory spType) {
        this.spType = spType;
    }

    public String getPdName() {
        return pdName;
    }

    public void setPdName(String pdName) {
        this.pdName = pdName;
    }

    public String getPdIntroduce() {
        return pdIntroduce;
    }

    public void setPdIntroduce(String pdIntroduce) {
        this.pdIntroduce = pdIntroduce;
    }

    public boolean isHaveStock() {
        return haveStock;
    }

    public void setHaveStock(boolean haveStock) {
        this.haveStock = haveStock;
    }

    public int getPriceOrigin() {
        return priceOrigin;
    }

    public void setPriceOrigin(int priceOrigin) {
        this.priceOrigin = priceOrigin;
    }

    public int getPriceNew() {
        return priceNew;
    }

    public void setPriceNew(int priceNew) {
        this.priceNew = priceNew;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getRedirectUrl() {
        return redirectUrl;
    }

    public void setRedirectUrl(String redirectUrl) {
        this.redirectUrl = redirectUrl;
    }
}

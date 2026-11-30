package com.admin_terminal.model.entity;

import com.admin_terminal.model.entity.relation.ProductCategory;
import java.time.LocalDateTime;
import java.util.UUID;

public class Shop {

    private int spid;
    private UUID spuid;
    private UUID mkuid;
    private ProductCategory spType;
    private String spName;
    private String spIntroduce;
    private String poc;
    private String phone;
    private String openTime;
    private String line;
    private String other;//這個欄位要拆成底下兩個，不要共用(目前沒時間改)
    private String contactUrl;//online用的
    private String contactAddress;//offline用的

    private String todatImageUrlOld;
    private String todatImageUrlNew;//不確定會不會用到，先創起來預備
    private LocalDateTime todayImageUpdatedAt;


    public int getSpid() {
        return spid;
    }

    public void setSpid(int spid) {
        this.spid = spid;
    }

    public UUID getSpuid() {
        return spuid;
    }

    public void setSpuid(UUID spuid) {
        this.spuid = spuid;
    }

    public UUID getMkuid() {
        return mkuid;
    }

    public void setMkuid(UUID mkuid) {
        this.mkuid = mkuid;
    }

    public ProductCategory getSpType() {
        return spType;
    }

    public void setSpType(ProductCategory spType) {
        this.spType = spType;
    }

    public String getSpName() {
        return spName;
    }

    public void setSpName(String spName) {
        this.spName = spName;
    }

    public String getSpIntroduce() {
        return spIntroduce;
    }

    public void setSpIntroduce(String spIntroduce) {
        this.spIntroduce = spIntroduce;
    }

    public String getPoc() {
        return poc;
    }

    public void setPoc(String poc) {
        this.poc = poc;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getOpenTime() {
        return openTime;
    }

    public void setOpenTime(String openTime) {
        this.openTime = openTime;
    }

    public String getLine() {
        return line;
    }

    public void setLine(String line) {
        this.line = line;
    }

    public String getOther() {
        return other;
    }

    public void setOther(String other) {
        this.other = other;
    }

    public String getContactUrl() {
        return contactUrl;
    }

    public void setContactUrl(String contactUrl) {
        this.contactUrl = contactUrl;
    }

    public String getContactAddress() {
        return contactAddress;
    }

    public void setContactAddress(String contactAddress) {
        this.contactAddress = contactAddress;
    }

    public String getTodatImageUrlOld() {
        return todatImageUrlOld;
    }

    public void setTodatImageUrlOld(String todatImageUrlOld) {
        this.todatImageUrlOld = todatImageUrlOld;
    }

    public String getTodatImageUrlNew() {
        return todatImageUrlNew;
    }

    public void setTodatImageUrlNew(String todatImageUrlNew) {
        this.todatImageUrlNew = todatImageUrlNew;
    }

    public LocalDateTime getTodayImageUpdatedAt() {
        return todayImageUpdatedAt;
    }

    public void setTodayImageUpdatedAt(LocalDateTime todayImageUpdatedAt) {
        this.todayImageUpdatedAt = todayImageUpdatedAt;
    }
}

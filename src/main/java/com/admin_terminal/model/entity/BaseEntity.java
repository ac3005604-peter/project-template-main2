package com.admin_terminal.model.entity;
import java.time.LocalDateTime;
import java.util.UUID;

public abstract class BaseEntity {

    private Boolean isVisible;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private UUID userId;

    // === 借鏡老師範本的共用業務方法 ===

    /** 軟刪除（停用並記錄修改時間） */
    public void deactivate(UUID operatorId) {
        if (operatorId == this.userId){
        this.isActive = false;
        this.updatedAt = LocalDateTime.now();}
    }

    /** 切換顯示狀態 */
    public void hide(UUID operatorId) {
        if (operatorId == this.userId){
        this.isVisible = false;
        this.updatedAt = LocalDateTime.now();}
    }



    // Getter & Setter 全部寫在父類別，子類別就會自動繼承
    public Boolean getIsVisible() {
        return isVisible;
    }

    public void setIsVisible(Boolean isVisible) {
        this.isVisible = isVisible;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }
}
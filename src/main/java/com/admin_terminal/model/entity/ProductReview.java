package com.admin_terminal.model.entity;

import java.util.UUID;

public class ProductReview extends BaseEntity{

    private UUID rwuid;
    private UUID pduid;
    private String comment;
    private boolean tag1;
    private boolean tag2;
    private boolean tag3;
    private boolean tag4;
    private boolean tag5;
    private boolean tag6;
    private boolean tag7;


    public UUID getRwuid() {
        return rwuid;
    }

    public void setRwuid(UUID rwuid) {
        this.rwuid = rwuid;
    }

    public UUID getPduid() {
        return pduid;
    }

    public void setPduid(UUID pduid) {
        this.pduid = pduid;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public boolean isTag1() {
        return tag1;
    }

    public void setTag1(boolean tag1) {
        this.tag1 = tag1;
    }

    public boolean isTag2() {
        return tag2;
    }

    public void setTag2(boolean tag2) {
        this.tag2 = tag2;
    }

    public boolean isTag3() {
        return tag3;
    }

    public void setTag3(boolean tag3) {
        this.tag3 = tag3;
    }

    public boolean isTag4() {
        return tag4;
    }

    public void setTag4(boolean tag4) {
        this.tag4 = tag4;
    }

    public boolean isTag5() {
        return tag5;
    }

    public void setTag5(boolean tag5) {
        this.tag5 = tag5;
    }

    public boolean isTag6() {
        return tag6;
    }

    public void setTag6(boolean tag6) {
        this.tag6 = tag6;
    }

    public boolean isTag7() {
        return tag7;
    }

    public void setTag7(boolean tag7) {
        this.tag7 = tag7;
    }
}

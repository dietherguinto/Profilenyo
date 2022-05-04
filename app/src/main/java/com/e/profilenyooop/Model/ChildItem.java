package com.e.profilenyooop.Model;

public class ChildItem {

    private String childName, childTime, childUserId;

    public ChildItem(){}

    public ChildItem(String childName, String childTime, String childUserId) {
        this.childName = childName;
        this.childTime = childTime;
        this.childUserId = childUserId;
    }

    public String getChildName() {
        return childName;
    }

    public void setChildName(String childName) {
        this.childName = childName;
    }

    public String getChildTime() {
        return childTime;
    }

    public void setChildTime(String childTime) {
        this.childTime = childTime;
    }

    public String getChildUserId() {
        return childUserId;
    }

    public void setChildUserId(String childUserId) {
        this.childUserId = childUserId;
    }
}

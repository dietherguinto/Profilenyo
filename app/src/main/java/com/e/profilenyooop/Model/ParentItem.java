package com.e.profilenyooop.Model;

import java.util.List;

public class ParentItem {

    private String date;
    private List<ChildItem> childItemList;

    public ParentItem(){}

    public ParentItem(String date, List<ChildItem> childItemList) {
        this.date = date;
        this.childItemList = childItemList;
    }

    public List<ChildItem> getChildItemList() {
        return childItemList;
    }

    public void setChildItemList(List<ChildItem> childItemList) {
        this.childItemList = childItemList;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}

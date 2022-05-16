package com.e.profilenyooop.Model;

import android.util.Log;

import java.util.List;

public class ParentItem implements Comparable<ParentItem>{

    private String date;
    private int intDate;
    private List<ChildItem> childItemList;

    public ParentItem(){}

    @Override
    public int compareTo(ParentItem parentItem) {
        return parentItem.getIntDate()-this.intDate;
    }

    public ParentItem(String date, List<ChildItem> childItemList) {
        this.date = date;
        this.childItemList = childItemList;
        this.intDate = ComputeDate(date);
    }
    int ComputeDate(String date){
        String i[] = date.split("-");
        String stringDate= "";
        for(int a = i.length-1; a>=0;a--){
            stringDate += i[a];
        }
        int petsa = Integer.parseInt(stringDate);
        return petsa;
    }

    public int getIntDate() {
        return intDate;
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
        this.intDate = ComputeDate(date);
    }

}

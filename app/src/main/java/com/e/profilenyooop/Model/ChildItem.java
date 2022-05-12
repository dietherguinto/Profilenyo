package com.e.profilenyooop.Model;

import android.util.Log;

public class ChildItem implements Comparable<ChildItem>{

    private String childName, childTime, childUserId;
    private int time;

    public ChildItem(){}

    public ChildItem(String childName, String childTime, String childUserId) {
        this.childName = childName;
        this.childTime = childTime;
        this.childUserId = childUserId;
        this.time = ComputeTime(childTime);

    }

    int ComputeTime(String time){
        String i[] = time.split(":");
        String stringOras= "";
        for(int a = 0; a<i.length;a++){
            stringOras += i[a];
        }
        int oras = Integer.parseInt(stringOras);
        return oras;
    }

    public int getTime() {
        return time;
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
        this.time = ComputeTime(childTime);
    }

    public String getChildUserId() {
        return childUserId;
    }

    public void setChildUserId(String childUserId) {
        this.childUserId = childUserId;
    }

    @Override
    public int compareTo(ChildItem childItem) {
        return childItem.getTime()-this.time;
    }
}

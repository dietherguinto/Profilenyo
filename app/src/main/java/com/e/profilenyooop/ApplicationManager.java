package com.e.profilenyooop;

import android.app.Application;

public class ApplicationManager {
    static ApplicationManager manager = new ApplicationManager();
    private ApplicationManager(){

        //test Commit
    }
    public static ApplicationManager getInstance(){
        return manager;
    }
    public boolean registered = false;
    public String firstName, middleName,lastName;
    public String number, email;

    public void FullNameSetter(String first,String middle, String last){
        firstName=first;
        middleName=middle;
        lastName=last;
    }
    public void ContactInfoSetter(String num,String mail){
        number=num;
        email=mail;
    }
    public String FullNameFormat(){
        return firstName+" " + middleName.charAt(0)+ ". " + lastName;
    }
}

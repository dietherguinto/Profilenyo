package com.e.profilenyooop;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.provider.ContactsContract;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseNetworkException;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class ApplicationManager {
    static ApplicationManager manager = new ApplicationManager();
    private ApplicationManager(){
        //test Commit
    }
    public static ApplicationManager getInstance(){
        return manager;
    }
    //public boolean registered = false;
    public String firstName, middleName,lastName,gender;
    public String number, email, genAdd, barangay, city;
    public Integer birthDay, birthMonth,birthYear;
    private FirebaseAuth mAuth;
    private DatabaseReference databaseReference;
    private DatabaseReference publicDatabaseReference;
    private FirebaseUser firebaseUser;

    public void SetNetworkInfo(){
        mAuth = FirebaseAuth.getInstance();
        databaseReference = FirebaseDatabase.getInstance().getReference("Users");
        publicDatabaseReference = FirebaseDatabase.getInstance().getReference("Public");
        firebaseUser = mAuth.getCurrentUser();
    }
    public void UpdateInformation(Context context, FirebaseRetrieveFinish finish){

        databaseReference.child(firebaseUser.getUid()).get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DataSnapshot> task) {
                if(task.isSuccessful()){
                    if(task.getResult().exists()){
                        DataSnapshot dataSnapshot = task.getResult();
                        firstName = String.valueOf(dataSnapshot.child("firstName").getValue());
                        middleName = String.valueOf(dataSnapshot.child("middleName").getValue());
                        lastName = String.valueOf(dataSnapshot.child("lastName").getValue());
                        gender = String.valueOf(dataSnapshot.child("gender").getValue());
                        email = String.valueOf(dataSnapshot.child("email").getValue());
                        number = String.valueOf(dataSnapshot.child("number").getValue());
                        genAdd=String.valueOf(dataSnapshot.child("genAdd").getValue());
                        barangay = String.valueOf(dataSnapshot.child("barangay").getValue());
                        city = String.valueOf(dataSnapshot.child("city").getValue());
                        String bDay =  String.valueOf(dataSnapshot.child("birthDay").getValue());
                        String bMonth = String.valueOf(dataSnapshot.child("birthMonth").getValue());
                        String bYear = String.valueOf(dataSnapshot.child("birthYear").getValue());
                        Log.d("Click",bDay+firstName);
                        birthDay = Integer.parseInt(bDay);
                        birthMonth = Integer.parseInt(bMonth);
                        birthYear= Integer.parseInt(bYear);
                        finish.OnCallBack();
                    }
                    else{
                        Toast.makeText(context, "User doesn't exist!", Toast.LENGTH_SHORT).show();
                        Log.d("Test","Failed");
                        finish.OnError();
                    }
                }
                else {
                    Toast.makeText(context,"Something went wrong!",Toast.LENGTH_SHORT).show();
                    finish.OnError();
                }
            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                if(e instanceof FirebaseNetworkException){
                    Toast.makeText(context,"Something went wrong!",Toast.LENGTH_SHORT).show();
                    finish.OnError();
                }
            }
        });
    }
    public interface FirebaseRetrieveFinish{
        void OnCallBack();
        void OnError();
    }

    public void FirebaseSaveInformation(SaveFinishCallBack finish,SaveErrorCallBack error){
        String userId = firebaseUser.getUid();

        HashMap<String,String> hashMap = new HashMap<>();
        hashMap.put("userId",userId);
        hashMap.put("firstName",firstName);
        hashMap.put("middleName",middleName);
        hashMap.put("lastName",lastName);
        hashMap.put("gender", gender);
        hashMap.put("birthDay", birthDay.toString());
        hashMap.put("birthMonth", birthMonth.toString());
        hashMap.put("birthYear", birthYear.toString());
        hashMap.put("number",number);
        hashMap.put("email",email);
        hashMap.put("genAdd",genAdd);
        hashMap.put("barangay",barangay);
        hashMap.put("city",city);
        databaseReference.child(userId).setValue(hashMap).
                addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {
                        if(task.isSuccessful()){
                            MakeInformationPublic(finish, error);
                        }
                        else{
                            error.OnCallBack();
                        }
                    }
                });
    }
    public interface SaveFinishCallBack{
        void OnCallBack();
    }
    public interface SaveErrorCallBack{
        void OnCallBack();
    }
    public void PrintInfo(String debugName){
        Log.d(debugName,String.valueOf(firstName)+" "+ String.valueOf(middleName)+" "
        +String.valueOf(lastName)+" "+String.valueOf(number)+" "+String.valueOf(email)+" ");
    }
    public void FullNameSetter(String first,String middle, String last){
        firstName=first;
        middleName=middle;
        lastName=last;
    }
    public void ContactInfoSetter(String num,String addr,String brgy, String cty){
        number=num;
        genAdd=addr;
        barangay = brgy;
        city = cty;
    }
    public String GetFullAddr(){
        return genAdd +", "+ barangay +", "+ city;
    }
    public String GetBirthDate(){
        return numberTenthFormat(birthMonth)+"/"+numberTenthFormat(birthDay)+"/"+birthYear;
    }
    String numberTenthFormat(Integer integer){
        if(integer<10) return "0"+integer;
        else return integer.toString();
    }
    public String FullNameFormat(){
        return firstName+" " + middleName.charAt(0)+ ". " + lastName;
    }

    public FirebaseAuth getFirebaseAuth(){return this.mAuth;}

    public void ClearInformation(){
        firstName = null;
        middleName = null;
        lastName = null;
        gender = null;
        birthDay = null;
        birthMonth=null;
        birthYear=null;
        genAdd=null;
        barangay = null;
        city = null;
        email= null;
        number= null;
        mAuth = null;
        firebaseUser = null;
        databaseReference = null;
    }
    void MakeInformationPublic(SaveFinishCallBack finish,SaveErrorCallBack error){
        HashMap<String,String> publicHashMap = new HashMap<>();
        String fullName = firstName + " " + middleName.charAt(0) + ". " + lastName;
        publicHashMap.put("fullName",fullName);
        publicHashMap.put("gender", gender);
        publicHashMap.put("birthDay", birthDay.toString());
        publicHashMap.put("birthMonth", birthMonth.toString());
        publicHashMap.put("birthYear", birthYear.toString());
        publicHashMap.put("number",number);
        publicHashMap.put("genAdd",genAdd);
        publicHashMap.put("barangay",barangay);
        publicHashMap.put("city",city);
        publicDatabaseReference.child(firebaseUser.getUid()).setValue(publicHashMap).addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {
                if(task.isSuccessful()){
                    finish.OnCallBack();
                }
                else error.OnCallBack();
            }
        });
    }
}

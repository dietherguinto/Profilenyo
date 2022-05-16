package com.e.profilenyooop;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.widget.Adapter;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseNetworkException;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthEmailException;
import com.google.firebase.auth.FirebaseAuthUserCollisionException;
import com.google.firebase.auth.FirebaseAuthWeakPasswordException;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
import java.util.Set;

public class SignUpFragment extends AppCompatActivity {

    FirebaseAuth mAuth;
    FirebaseUser user;
    FirebaseDatabase firebaseDatabase;
    DatabaseReference databaseReference;
    DatabaseReference publicDatabaseReference;

    TextView infoTextView, logInText, tncTextView;
    public Button nextButton, prevButton;
    ViewPager viewPager;
    SignUpAdapter signUpAdapter;
    public SignUpTabFragment1 signUpTabFragment1;
    public SignUpTabFragment2 signUpTabFragment2;
    public SignUpTabFragment3 signUpTabFragment3;

    ProgressBar progressBar;
    String firstName, middleName, lastName, gender;
    String barangay, city, genAdd, number;
    String email, password;
    Integer birthDay,birthMonth,birthYear;
    boolean isCheckAgree;

    boolean isLoading = false;
    boolean firstNameEmpty=false,middleNameEmpty=false,lastNameEmpty=false;
    boolean barangayEmpty = false, cityEmpty = false, genAddEmpty=false
            ,numberEmpty=false,emailEmpty=false,passwordEmpty=false;
    boolean genderEmpty=false, birthdateEmpty=false;
    boolean bDayEmpty = false, bMonthEmpty = false, bYearEmpty = false;

    boolean completeFragment1=false, completeFragment2=false, completeFragment3=false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up_fragment);
        getSupportActionBar().hide();

        mAuth = FirebaseAuth.getInstance();
        firebaseDatabase = FirebaseDatabase.getInstance();
        databaseReference = firebaseDatabase.getReference("Users");
        publicDatabaseReference= firebaseDatabase.getReference("Public");

        infoTextView = findViewById(R.id.infoTextView);
        logInText = findViewById(R.id.logInText);
        nextButton = findViewById(R.id.nextButton);
        viewPager = findViewById(R.id.viewPager);
        prevButton = findViewById(R.id.prevButton);
        progressBar = findViewById(R.id.progressBar);

        signUpAdapter = new SignUpAdapter(getSupportFragmentManager());
        setupViewPager(viewPager);

        logInText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(SignUpFragment.this, LogIn.class));
                SignUpFragment.this.finish();
            }
        });
        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                NextClick();
            }
        });
        prevButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                PrevClick();
            }
        });
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                SetViewUI(position);
            }

            @Override
            public void onPageSelected(int position) {

            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }

        });
    }

    void setupViewPager(ViewPager viewPager){
        SignUpAdapter adapter = new SignUpAdapter(getSupportFragmentManager());
        adapter.addFragment(new SignUpTabFragment1());
        adapter.addFragment(new SignUpTabFragment2());
        adapter.addFragment(new SignUpTabFragment3());
        this.signUpAdapter = adapter;
        viewPager.setAdapter(adapter);
    }
    void NextClick(){
        int i = viewPager.getCurrentItem();
        switch (i){
            case 0:
                SetViewPager(1);
                break;
            case 1:
                SetViewPager(2);
                break;
            case 2:
                SignUpButton();
                break;
        }
    }
    void SignUpButton(){
        if(isLoading) return;
        isLoading = true;
        SetFragment3();
        EmptyCheckerFragment3();
        if(CheckInput()){
            CreateUser(new FinishCreateCallBack() {
                @Override
                public void OnCallBack() {
                    CreateInformationPublic();
                }
            });
        }else isLoading =false;
    }

    void PrevClick(){
        int i = viewPager.getCurrentItem();
        switch (i){
            case 0:
                break;
            case 1:
                SetViewPager(0);
                break;
            case 2:
                SetViewPager(1);
                break;
        }
    }
    void SetViewUI(int position){
        switch (position){
            case 0:
                prevButton.setVisibility(View.INVISIBLE);
                nextButton.setText("Next");
                break;
            case 1:
                SetFragment1();
                EmptyCheckerFragment1();
                prevButton.setVisibility(View.VISIBLE);
                nextButton.setText("Next");
                break;
            case 2:
                SetFragment2();
                EmptyCheckerFragment2();
                prevButton.setVisibility(View.VISIBLE);
                nextButton.setText("Sign Up");
                break;
        }
    }
    public void SetFragment1(){
        firstName= signUpTabFragment1.firstName.getText().toString();
        middleName= signUpTabFragment1.middleName.getText().toString();
        lastName = signUpTabFragment1.lastName.getText().toString();
        gender = signUpTabFragment1.getGender();

    }
    public void SetFragment2(){
        barangay = signUpTabFragment2.barangay.getText().toString();
        city = signUpTabFragment2.city.getText().toString();
        genAdd = signUpTabFragment2.genAdd.getText().toString();
        number = signUpTabFragment2.number.getText().toString();

        birthDay = signUpTabFragment2.birthDay;
        birthMonth = signUpTabFragment2.birthMonth;
        birthYear = signUpTabFragment2.birthYear;

    }
    public void SetFragment3(){
        email = signUpTabFragment3.email.getText().toString();
        password = signUpTabFragment3.password.getText().toString();
        isCheckAgree = signUpTabFragment3.CheckBoxValue();

    }
    void EmptyCheckerFragment1(){
        if(TextUtils.isEmpty(firstName)){
            signUpTabFragment1.firstNameLayout.setError("Field is required");
            firstNameEmpty=true;
        }
        else{
            signUpTabFragment1.firstNameLayout.setError(null);
            firstNameEmpty=false;
        }
        if(TextUtils.isEmpty(middleName)) {
            signUpTabFragment1.middleNameLayout.setError("Field is required");
            middleNameEmpty=true;
        }
        else{
            signUpTabFragment1.middleNameLayout.setError(null);
            middleNameEmpty=false;
        }
        if(TextUtils.isEmpty(lastName)){
            signUpTabFragment1.lastNameLayout.setError("Field is required");
            lastNameEmpty=true;
        }
        else{
            signUpTabFragment1.lastNameLayout.setError(null);
            lastNameEmpty=false;
        }
        if(firstNameEmpty||middleNameEmpty||lastNameEmpty){
            completeFragment1=false;
        }
        else completeFragment1 = true;
    }
    void EmptyCheckerFragment2(){
        if(TextUtils.isEmpty(barangay)){
            signUpTabFragment2.barangayLayout.setError("Field is required");
            barangayEmpty=true;
        }
        else{
            signUpTabFragment2.barangayLayout.setError(null);
            barangayEmpty=false;
        }
        if(TextUtils.isEmpty(city)){
            signUpTabFragment2.cityLayout.setError("Field is required");
            cityEmpty=true;
        }
        else{
            signUpTabFragment2.cityLayout.setError(null);
            cityEmpty=false;
        }
        if(TextUtils.isEmpty(genAdd)){
            signUpTabFragment2.genAddLayout.setError("Field is required");
            genAddEmpty=true;
        }
        else{
            signUpTabFragment2.genAddLayout.setError(null);
            genAddEmpty=false;
        }
        if(TextUtils.isEmpty(number)) {
            signUpTabFragment2.numberLayout.setError("Field is required");
            numberEmpty=true;
        }
        else{
            signUpTabFragment2.numberLayout.setError(null);
            numberEmpty=false;
        }
        if(birthDay ==null) bDayEmpty = true;
        else bDayEmpty = false;
        if(birthMonth == null) bMonthEmpty = true;
        else bMonthEmpty = false;
        if(birthYear == null) bYearEmpty = true;
        else bYearEmpty = false;
        if(bDayEmpty||bMonthEmpty||bYearEmpty){
            signUpTabFragment2.birthDateLayout.setError("Field is required");
        }else{
            signUpTabFragment2.birthDateLayout.setError(null);
        }
        if(barangayEmpty||cityEmpty||genAddEmpty||numberEmpty||bDayEmpty||bMonthEmpty||bYearEmpty){
            completeFragment2=false;
        }
        else completeFragment2=true;
    }
    void EmptyCheckerFragment3(){
        if(TextUtils.isEmpty(email)){
            signUpTabFragment3.emailLayout.setError("You need enter an email");
            emailEmpty=true;
        }
        else {
            signUpTabFragment3.emailLayout.setError(null);
            if(Patterns.EMAIL_ADDRESS.matcher(email).matches()){
                emailEmpty = false;
            }
            else{
                emailEmpty = true;
                signUpTabFragment3.emailLayout.setError("Please enter a valid email");
            }

        }
        if(TextUtils.isEmpty(password)) {
            signUpTabFragment3.passwordLayout.setError("You need to enter a password");
            passwordEmpty=true;
        }
        else {
            signUpTabFragment3.passwordLayout.setError(null);
            passwordEmpty=false;
        }

        if(!isCheckAgree) {
            signUpTabFragment3.tnCLayout.setError("You need to accept the terms and conditions");
        }
        else{
            signUpTabFragment3.tnCLayout.setError(null);
        }
        if(emailEmpty||passwordEmpty||!isCheckAgree){
            completeFragment3=false;
        }else completeFragment3=true;
    }

    boolean CheckInput(){
        if(!completeFragment1||!completeFragment2||!completeFragment3){
            String text = "Please input all the Required Information";
            Toast.makeText(this, text, Toast.LENGTH_SHORT).show();
            if(!completeFragment1) SetViewPager(0);
            else if(!completeFragment2) SetViewPager(1);
            return false;
        }
        else{
            return true;
        }
    }
    void SetViewPager(int fragmentNumber){
        viewPager.setCurrentItem(fragmentNumber);
    }

    void CreateUser(FinishCreateCallBack finishCreateCallBack){
        progressBar.setVisibility(View.VISIBLE);

        signUpTabFragment3.emailLayout.setError(null);
        signUpTabFragment3.passwordLayout.setError(null);

        mAuth.createUserWithEmailAndPassword(email,password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
            @Override
            public void onComplete(@NonNull Task<AuthResult> task) {
                if(task.isSuccessful()){
                    user = mAuth.getCurrentUser();
                    String userId = user.getUid();

                    HashMap<String,String> hashMap = new HashMap<>();
                    hashMap.put("userId",userId);
                    hashMap.put("firstName",firstName);
                    hashMap.put("middleName",middleName);
                    hashMap.put("lastName",lastName);
                    hashMap.put("gender",gender);
                    hashMap.put("birthDay", birthDay.toString());
                    hashMap.put("birthMonth", birthMonth.toString());
                    hashMap.put("birthYear", birthYear.toString());
                    hashMap.put("barangay",barangay);
                    hashMap.put("city",city);
                    hashMap.put("genAdd",genAdd);
                    hashMap.put("number",number);
                    hashMap.put("email",email);
                    databaseReference.child(userId).setValue(hashMap).
                            addOnCompleteListener(new OnCompleteListener<Void>() {
                                @Override
                                public void onComplete(@NonNull Task<Void> task) {
                                    if(task.isSuccessful()){
                                        finishCreateCallBack.OnCallBack();
                                    }
                                    else{
                                        isLoading =false;
                                        progressBar.setVisibility(View.INVISIBLE);
                                        user.delete();
                                        Toast.makeText(SignUpFragment.this,"Error Storing",Toast.LENGTH_SHORT).show();
                                    }
                                }
                            });
                }
            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                isLoading = false;
                progressBar.setVisibility(View.INVISIBLE);
                if(e instanceof FirebaseAuthWeakPasswordException){
                    signUpTabFragment3.passwordLayout.setError("Weak Password");
                }
                else if(e instanceof FirebaseAuthUserCollisionException){
                    signUpTabFragment3.emailLayout.setError("User already exist");
                }
                else if (e instanceof FirebaseNetworkException){
                    Toast.makeText(SignUpFragment.this,"Network Error", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
    interface FinishCreateCallBack{
        void OnCallBack();
    }
    void CreateInformationPublic(){
        HashMap<String,String> publicHashMap = new HashMap<>();
        String fullName = firstName + " " + middleName.charAt(0) + ". " + lastName;
        publicHashMap.put("fullName",fullName);
        publicHashMap.put("gender", gender);
        publicHashMap.put("birthDay", birthDay.toString());
        publicHashMap.put("birthMonth", birthMonth.toString());
        publicHashMap.put("birthYear", birthYear.toString());
        publicHashMap.put("number",number);
        publicHashMap.put("barangay",barangay);
        publicHashMap.put("city", city);
        publicHashMap.put("genAdd",genAdd);

        publicDatabaseReference.child(user.getUid()).setValue(publicHashMap).addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {
                if(task.isSuccessful()){
                    isLoading = false;
                    progressBar.setVisibility(View.INVISIBLE);
                    mAuth.signOut();
                    Toast.makeText(SignUpFragment.this, "Created Successfully", Toast.LENGTH_SHORT).show();
                    SignUpFragment.this.finish();
                }
                else{
                    isLoading = false;
                    progressBar.setVisibility(View.INVISIBLE);
                    user.delete();
                    Toast.makeText(SignUpFragment.this,"Something went wrong!",Toast.LENGTH_SHORT);
                }
            }
        });
    }
}
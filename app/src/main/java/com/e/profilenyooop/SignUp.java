package com.e.profilenyooop;

import static android.content.ContentValues.TAG;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.Calendar;
import java.util.HashMap;
import java.util.regex.Pattern;

public class SignUp extends AppCompatActivity {

    FirebaseAuth mAuth;
    FirebaseUser user;
    FirebaseDatabase firebaseDatabase;
    DatabaseReference databaseReference;
    DatabaseReference publicDatabaseReference;

    EditText firstNameInput,middleNameInput,lastNameInput;
    EditText addressInput,numberInput,emailInput,passwordInput;
    RadioGroup radioGender;
    //RadioButton radioButton;
    String firstName, middleName, lastName, address, number, email, gender;
    Button signUpBtn,logInBtn;
    Integer birthDay,birthMonth,birthYear;
    ProgressBar progressBar;

    TextView mDisplayDate;
    DatePickerDialog.OnDateSetListener mDateSetListener;

    boolean isLoading = false;
    boolean firstNameEmpty=false,middleNameEmpty=false,lastNameEmpty=false;
    boolean addressEmpty=false,numberEmpty=false,emailEmpty=false,passwordEmpty=false;
    boolean genderEmpty=false, birthdateEmpty=false;
    boolean bDayEmpty = false, bMonthEmpty = false, bYearEmpty = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        mAuth = FirebaseAuth.getInstance();
        firebaseDatabase = FirebaseDatabase.getInstance();
        databaseReference = firebaseDatabase.getReference("Users");
        publicDatabaseReference= firebaseDatabase.getReference("Public");

        firstNameInput = findViewById(R.id.firstNameInput);
        middleNameInput = findViewById(R.id.middleNameInput);
        lastNameInput = findViewById(R.id.lastNameInput);
        radioGender = findViewById(R.id.radioGender);
        addressInput = findViewById(R.id.addressInput);
        numberInput = findViewById(R.id.numberInput);
        emailInput = findViewById(R.id.emailInput);
        passwordInput = findViewById(R.id.passwordInput);
        progressBar = findViewById(R.id.progressBar);

        progressBar.setVisibility(View.INVISIBLE);
        isLoading = false;

        mDisplayDate = (TextView) findViewById(R.id.birthDate);
        mDisplayDate.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                Calendar cal = Calendar.getInstance();
                int year = cal.get(Calendar.YEAR);
                int month = cal.get(Calendar.MONTH);
                int day = cal.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog dialog = new DatePickerDialog(SignUp.this, android.R.style.Theme_Holo_Light_Dialog_MinWidth
                        ,mDateSetListener,year,month,day);
                dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
                dialog.show();
            }
        });

        mDateSetListener = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker datePicker, int year, int month, int day) {
                month = month+1;
                Log.d(TAG, "onDateSet: mm/dd/yyyy: " + month + "/" + day + "/" + year);

                birthDay = day;
                birthMonth = month;
                birthYear = year;

                String date = month + "/" + day + "/" + year;
                mDisplayDate.setText(date);
            }
        };

        signUpBtn = findViewById(R.id.signUpButton);
        logInBtn = findViewById(R.id.logInButton);

        signUpBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SignUpButton(view);
            }
        });
        logInBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                LogInButton();
            }
        });
    }


    void LogInButton(){
        if(isLoading) Toast.makeText(SignUp.this,"Please Wait",Toast.LENGTH_SHORT).show();
        else
            SignUp.this.finish();
    }
    void SignUpButton(View view){
        if(isLoading) return;
        isLoading = true;
        if(CheckInput(view)) {
            CreateUser(new FinishCreateCallBack() {
                @Override
                public void OnCallBack() {
                    CreateInformationPublic();

                }
            });
        }
        else isLoading = false;

    }
    void CreateUser(FinishCreateCallBack finishCreateCallBack){
        progressBar.setVisibility(View.VISIBLE);
        firstName = firstNameInput.getText().toString();
        middleName = middleNameInput.getText().toString();
        lastName = lastNameInput.getText().toString();
        address = addressInput.getText().toString();
        number = numberInput.getText().toString();
        email = emailInput.getText().toString();
        GetGender();
        String password = passwordInput.getText().toString();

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
                    hashMap.put("address",address);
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
                                Toast.makeText(SignUp.this,"Error Storing",Toast.LENGTH_SHORT).show();
                            }
                        }
                    });
                }
                else{
                    Toast.makeText(SignUp.this,"Error creating User",Toast.LENGTH_SHORT).show();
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
        publicHashMap.put("address",address);

        publicDatabaseReference.child(user.getUid()).setValue(publicHashMap).addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {
                if(task.isSuccessful()){
                    isLoading = false;
                    progressBar.setVisibility(View.INVISIBLE);
                    mAuth.signOut();
                    Toast.makeText(SignUp.this, "Created Successfully", Toast.LENGTH_SHORT).show();
                    SignUp.this.finish();
                }
                else{
                    isLoading = false;
                    progressBar.setVisibility(View.INVISIBLE);
                    user.delete();
                    Toast.makeText(SignUp.this,"Something went wrong!",Toast.LENGTH_SHORT);
                }
            }
        });
    }
    boolean CheckInput(View view){
        EmptyChecker();
        PrintBool();

        if(firstNameEmpty||middleNameEmpty||lastNameEmpty||addressEmpty||
        numberEmpty||emailEmpty||passwordEmpty||bDayEmpty||bMonthEmpty||bYearEmpty){
            String text = "Please input all the Required Information";
            ShowSnackbar(text,view);
            return false;
        }
        if(Patterns.EMAIL_ADDRESS.matcher(emailInput.getText()).matches()){
            return true;
            //Password Checker
        }
        else{
            String text = "Please input a valid email address.";
            ShowSnackbar(text,view);
            return false;
        }
    }
    void EmptyChecker(){
        if(TextUtils.isEmpty(firstNameInput.getText())) firstNameEmpty=true;
        else firstNameEmpty=false;
        if(TextUtils.isEmpty(middleNameInput.getText())) middleNameEmpty=true;
        else middleNameEmpty=false;
        if(TextUtils.isEmpty(lastNameInput.getText())) lastNameEmpty=true;
        else lastNameEmpty=false;
        if(TextUtils.isEmpty(addressInput.getText())) addressEmpty=true;
        else addressEmpty=false;
        if(TextUtils.isEmpty(numberInput.getText())) numberEmpty=true;
        else numberEmpty=false;
        if(TextUtils.isEmpty(emailInput.getText())) emailEmpty=true;
        else emailEmpty=false;
        if(TextUtils.isEmpty(passwordInput.getText())) passwordEmpty=true;
        else passwordEmpty=false;
        if(birthDay ==null) bDayEmpty = true;
        else bDayEmpty = false;
        if(birthMonth == null) bMonthEmpty = true;
        else bMonthEmpty = false;
        if(birthYear == null) bYearEmpty = true;
        else bYearEmpty = false;
    }
    void GetGender(){
        int genId = radioGender.getCheckedRadioButtonId();
        RadioButton RB = findViewById(genId);
        gender = RB.getText().toString();
    }
    void ShowSnackbar(String text, View view){
        Snackbar snackbar= Snackbar.make(view,text,Snackbar.LENGTH_SHORT);
        snackbar.show();
    }
    void PrintBool(){
        Log.d("Click",String.valueOf(firstNameEmpty));
    }

}
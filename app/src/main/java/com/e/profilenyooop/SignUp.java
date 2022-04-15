package com.e.profilenyooop;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
import java.util.regex.Pattern;

public class SignUp extends AppCompatActivity {

    FirebaseAuth mAuth;
    FirebaseDatabase firebaseDatabase;
    DatabaseReference databaseReference;
    DatabaseReference publicDatabaseReference;

    EditText firstNameInput,middleNameInput,lastNameInput;
    EditText numberInput,emailInput,passwordInput;

    String firstName, middleName, lastName, number, email;
    Button signUpBtn,logInBtn;

    boolean firstNameEmpty=false,middleNameEmpty=false,lastNameEmpty=false;
    boolean numberEmpty=false,emailEmpty=false,passwordEmpty=false;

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
        numberInput = findViewById(R.id.numberInput);
        emailInput = findViewById(R.id.emailInput);
        passwordInput = findViewById(R.id.passwordInput);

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
        Intent intent = new Intent(SignUp.this,LogIn.class);
        startActivity(intent);
        SignUp.this.finish();
    }
    void SignUpButton(View view){
        if(CheckInput(view)) {
            CreateUser(new FinishCreateCallBack() {
                @Override
                public void OnCallBack() {
                    CreateInformationPublic();
                }
            });
        }
    }
    void CreateUser(FinishCreateCallBack finishCreateCallBack){
        firstName = firstNameInput.getText().toString();
        middleName = middleNameInput.getText().toString();
        lastName = lastNameInput.getText().toString();
        number = numberInput.getText().toString();
        email = emailInput.getText().toString();
        String password = passwordInput.getText().toString();

        mAuth.createUserWithEmailAndPassword(email,password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
            @Override
            public void onComplete(@NonNull Task<AuthResult> task) {
                if(task.isSuccessful()){
                    FirebaseUser user = mAuth.getCurrentUser();
                    String userId = user.getUid();

                    HashMap<String,String> hashMap = new HashMap<>();
                    hashMap.put("userId",userId);
                    hashMap.put("firstName",firstName);
                    hashMap.put("middleName",middleName);
                    hashMap.put("lastName",lastName);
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
        publicHashMap.put("number",number);
        publicDatabaseReference.child(firstName).setValue(publicHashMap).addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {
                if(task.isSuccessful()){
                    Toast.makeText(SignUp.this, "Created Successfully", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(SignUp.this,LogIn.class);
                    startActivity(intent);
                    SignUp.this.finish();
                }
                else{
                    mAuth.getCurrentUser().delete();
                    Toast.makeText(SignUp.this,"Something went wrong!",Toast.LENGTH_SHORT);
                }
            }
        });
    }
    boolean CheckInput(View view){
        EmptyChecker();
        PrintBool();

        if(firstNameEmpty||middleNameEmpty||lastNameEmpty||
        numberEmpty||emailEmpty||passwordEmpty){
            String text = "Please input all the Required Information";
            ShowSnackbar(text,view);
            return false;
        }
        if(Patterns.EMAIL_ADDRESS.matcher(emailInput.getText()).matches()){
            return true;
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
        if(TextUtils.isEmpty(numberInput.getText())) numberEmpty=true;
        else numberEmpty=false;
        if(TextUtils.isEmpty(emailInput.getText())) emailEmpty=true;
        else emailEmpty=false;
        if(TextUtils.isEmpty(passwordInput.getText())) passwordEmpty=true;
        else passwordEmpty=false;
    }
    void ShowSnackbar(String text, View view){
        Snackbar snackbar= Snackbar.make(view,text,Snackbar.LENGTH_SHORT);
        snackbar.show();
    }
    void PrintBool(){
        Log.d("Click",String.valueOf(firstNameEmpty));
    }
}
package com.e.profilenyooop;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import com.google.android.material.snackbar.Snackbar;

import java.util.regex.Pattern;

public class SignUp extends AppCompatActivity {

    EditText firstNameInput,middleNameInput,lastNameInput;
    EditText ageInput,emailInput,passwordInput;

    Button signUpBtn,logInBtn;

    boolean firstNameEmpty=false,middleNameEmpty=false,lastNameEmpty=false;
    boolean ageEmpty=false,emailEmpty=false,passwordEmpty=false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        firstNameInput = findViewById(R.id.firstNameInput);
        middleNameInput = findViewById(R.id.middleNameInput);
        lastNameInput = findViewById(R.id.lastNameInput);
        ageInput = findViewById(R.id.ageInput);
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
            Snackbar sign = Snackbar.make(view, "Signed-Up", Snackbar.LENGTH_SHORT);
            sign.show();
        }
    }
    boolean CheckInput(View view){
        EmptyChecker();
        PrintBool();

        if(firstNameEmpty||middleNameEmpty||lastNameEmpty||
        ageEmpty||emailEmpty||passwordEmpty){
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
        if(TextUtils.isEmpty(ageInput.getText())) ageEmpty=true;
        else ageEmpty=false;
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
package com.e.profilenyooop;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import com.google.android.material.snackbar.Snackbar;

public class LogIn extends AppCompatActivity {

    EditText emailInput,passwordInput;
    Button logInBtn,signUpBtn;

    boolean emailEmpty=false, passwordEmpty=false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log_in);

        emailInput = findViewById(R.id.emailInput);
        passwordInput = findViewById(R.id.passwordInput);

        logInBtn = findViewById(R.id.logInButton);
        signUpBtn = findViewById(R.id.signUpButton);

        logInBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                LogInButton(view);
            }
        });
        signUpBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SignUpButton();
            }
        });
    }
    void LogInButton(View view){
        if(CheckInput(view)) {
            Intent intent = new Intent(LogIn.this, MainScreen.class);
            startActivity(intent);
            LogIn.this.finish();
        }
    }
    boolean CheckInput(View view){
        if(TextUtils.isEmpty(emailInput.getText())) emailEmpty = true;
        else emailEmpty =false;
        if(TextUtils.isEmpty(passwordInput.getText())) passwordEmpty=true;
        else passwordEmpty = false;

        if(emailEmpty||passwordEmpty){
            String text = "Please input all the Requirements!";
            ShowSnackbar(text,view);
            return false;
        }
        if(Patterns.EMAIL_ADDRESS.matcher(emailInput.getText()).matches()){
            return true;
        }
        else{
            String text = "Please enter a valid email";
            ShowSnackbar(text,view);
            return false;
        }
    }

    void SignUpButton(){
        Intent intent = new Intent(LogIn.this, SignUp.class);
        startActivity(intent);
        LogIn.this.finish();
    }
    void ShowSnackbar(String text, View view){
        Snackbar snackbar= Snackbar.make(view,text,Snackbar.LENGTH_SHORT);
        snackbar.show();
    }
}
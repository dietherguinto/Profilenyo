package com.e.profilenyooop;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class LogIn extends AppCompatActivity {

    EditText emailInput,passwordInput;
    Button logInBtn,signUpBtn;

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
                LogInButton();
            }
        });
        signUpBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SignUpButton();
            }
        });
    }
    void LogInButton(){
        Intent intent = new Intent(LogIn.this,MainScreen.class);
        startActivity(intent);
        LogIn.this.finish();
    }
    void SignUpButton(){
        Intent intent = new Intent(LogIn.this,SignIn.class);
        startActivity(intent);
        LogIn.this.finish();
    }
}
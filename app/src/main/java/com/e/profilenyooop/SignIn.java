package com.e.profilenyooop;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import com.google.android.material.snackbar.Snackbar;

public class SignIn extends AppCompatActivity {

    EditText firstNameInput,middleNameInput,lastNameInput;
    EditText ageInput,emailInput,passwordInput;

    Button signUpBtn,logInBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);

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
        Intent intent = new Intent(SignIn.this,LogIn.class);
        startActivity(intent);
        SignIn.this.finish();
    }
    void SignUpButton(View view){
        Snackbar sign = Snackbar.make(view,"Signed-Up",Snackbar.LENGTH_SHORT);
        sign.show();
    }
}
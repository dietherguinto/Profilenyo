package com.e.profilenyooop;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class LogIn extends AppCompatActivity {

    FirebaseAuth mAuth;

    EditText emailInput,passwordInput;
    TextView signUpText;
    Button logInBtn;
    ProgressBar progressBar;

    boolean isLoading = false;
    boolean emailEmpty=false, passwordEmpty=false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log_in);
        getSupportActionBar().hide();

        mAuth = FirebaseAuth.getInstance();

        emailInput = findViewById(R.id.emailInput);
        passwordInput = findViewById(R.id.passwordInput);
        progressBar = findViewById(R.id.progressBar);

        logInBtn = findViewById(R.id.logInButton);
        signUpText = findViewById(R.id.signUpText);
        //signUpBtn = findViewById(R.id.signUpButton);

        logInBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                LogInButton(view);
            }
        });
        signUpText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(LogIn.this, SignUpFragment.class));
                LogIn.this.finish();
            }
        });
    }
    void LogInButton(View view){
        if(isLoading) return;
        isLoading = true;
        progressBar.setVisibility(View.VISIBLE);
        if(CheckInput(view)) {
            LogInUser();
        }
        else {
            progressBar.setVisibility(View.INVISIBLE);
            isLoading = false;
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
    void LogInUser(){
        String email = emailInput.getText().toString();
        String password = passwordInput.getText().toString();

        mAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
            @Override
            public void onComplete(@NonNull Task<AuthResult> task) {
                if(task.isSuccessful()){
                    progressBar.setVisibility(View.INVISIBLE);
                    isLoading=false;
                    Intent intent = new Intent(LogIn.this,MainScreenLoading.class);
                    startActivity(intent);
                    WelcomeScreen.welcomeScreen.finish();
                    LogIn.this.finish();
                }
                else{
                    progressBar.setVisibility(View.INVISIBLE);
                    isLoading=false;
                    Toast.makeText(LogIn.this,"Log-In Error",Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    void ShowSnackbar(String text, View view){
        Snackbar snackbar= Snackbar.make(view,text,Snackbar.LENGTH_SHORT);
        snackbar.show();
    }
}
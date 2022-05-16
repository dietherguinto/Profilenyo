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
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.FirebaseNetworkException;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthInvalidUserException;

public class LogIn extends AppCompatActivity {

    FirebaseAuth mAuth;

    EditText emailInput,passwordInput;
    TextView signUpText;
    Button logInBtn;
    ProgressBar progressBar;

    TextInputLayout emailLayout, passwordLayout;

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
        emailLayout=findViewById(R.id.emailLayout);
        passwordLayout = findViewById(R.id.passwordLayout);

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
        if(TextUtils.isEmpty(emailInput.getText())){
            emailEmpty = true;
            emailLayout.setError("Please enter an email");
        }
        else{
            emailLayout.setError(null);
            emailEmpty =false;
        }
        if(TextUtils.isEmpty(passwordInput.getText())){
            passwordLayout.setError("Please enter a password");
            passwordEmpty=true;
        }
        else {
            passwordLayout.setError(null);
            passwordEmpty = false;
        }

        if(emailEmpty||passwordEmpty){
            String text = "Please input all the Requirements!";
            ShowSnackbar(text,view);
            return false;
        }
        if(Patterns.EMAIL_ADDRESS.matcher(emailInput.getText()).matches()){
            emailLayout.setError(null);
            return true;
        }
        else{
            emailLayout.setError("Please enter a valid email");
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
            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                progressBar.setVisibility(View.INVISIBLE);
                isLoading=false;
                if(e instanceof FirebaseAuthInvalidCredentialsException){
                    passwordLayout.setError("Invalid password");
                }
                else if(e instanceof FirebaseAuthInvalidUserException){
                    emailLayout.setError("User doesn't exist");
                }
                else if(e instanceof FirebaseNetworkException){
                    Toast.makeText(LogIn.this,"Network Error",Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    void ShowSnackbar(String text, View view){
        Snackbar snackbar= Snackbar.make(view,text,Snackbar.LENGTH_SHORT);
        snackbar.show();
    }
}
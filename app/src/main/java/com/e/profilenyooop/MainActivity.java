package com.e.profilenyooop;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class MainActivity extends AppCompatActivity {

    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        getSupportActionBar().hide();

        mAuth = FirebaseAuth.getInstance();

        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                FirebaseUser user = mAuth.getCurrentUser();
                if(user==null){
                    LoadWelcomeScreen();
                }
                else LoadMainProfile();
            }
        },3000);

    }
    void LoadWelcomeScreen(){
        Intent intent = new Intent(MainActivity.this,WelcomeScreen.class);
        startActivity(intent);
        MainActivity.this.finish();
    }
    void LoadMainProfile(){
        Intent intent = new Intent(MainActivity.this,MainScreenLoading.class);
        startActivity(intent);
        MainActivity.this.finish();
    }
}
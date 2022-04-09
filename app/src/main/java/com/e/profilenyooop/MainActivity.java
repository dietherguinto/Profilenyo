package com.e.profilenyooop;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        getSupportActionBar().hide();

        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                LoadLogInScreen();
                /*if(ApplicationManager.getInstance().registered) {
                    Intent intent = new Intent(MainActivity.this, MainScreen.class);
                    startActivity(intent);
                }
                else{
                    Intent intent = new Intent(MainActivity.this,EditInfo.class);
                    startActivity(intent);
                }
                MainActivity.this.finish();*/
            }
        },3000);

    }
    void LoadLogInScreen(){
        Intent intent = new Intent(MainActivity.this,LogIn.class);
        startActivity(intent);
        MainActivity.this.finish();
    }
}
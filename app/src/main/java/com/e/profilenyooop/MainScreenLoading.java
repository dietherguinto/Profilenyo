package com.e.profilenyooop;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;

public class MainScreenLoading extends AppCompatActivity {

    FirebaseAuth mAuth;
    FirebaseUser user;
    DatabaseReference databaseReference;

    LinearLayout linearLayout_error, linearLayout_load;
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_screen_loading);
        getSupportActionBar().hide();

        linearLayout_error = findViewById(R.id.linearLayout_error);
        linearLayout_load = findViewById(R.id.linearLayout_load);
        progressBar = findViewById(R.id.progressBar);

        ApplicationManager manager = ApplicationManager.getInstance();
        manager.SetNetworkInfo();
        manager.UpdateInformation(MainScreenLoading.this, new ApplicationManager.FirebaseRetrieveFinish() {
            @Override
            public void OnCallBack() {
                manager.PrintInfo("Test Info");
                if(manager.getFirebaseAuth()!=null) {
                    startActivity(new Intent(MainScreenLoading.this, MainScreenTab.class));
                    MainScreenLoading.this.finish();
                }
                else{
                    linearLayout_load.setVisibility(View.GONE);
                    progressBar.setVisibility(View.GONE);
                    linearLayout_error.setVisibility(View.VISIBLE);
                }
            }
            @Override
            public void OnError(){
                linearLayout_load.setVisibility(View.GONE);
                progressBar.setVisibility(View.GONE);
                linearLayout_error.setVisibility(View.VISIBLE);
            }
        });
    }
}
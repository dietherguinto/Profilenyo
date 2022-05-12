package com.e.profilenyooop;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

public class WelcomeScreen extends AppCompatActivity {

    private String[] Permissions;
    private int READ_STORAGE_PERMISSION_CODE = 1;
    private int WRITE_STORAGE_PERMISSION_CODE = 2;
    private int CAMERA_PERMISSION_CODE = 3;

    Button logInButton,signUpButton;
    public static Activity welcomeScreen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome_screen);
        getSupportActionBar().hide();

        welcomeScreen = this;
        logInButton = findViewById(R.id.logInButton);
        signUpButton=findViewById(R.id.signUpButton);


        logInButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(WelcomeScreen.this,LogIn.class));

            }
        });
        signUpButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(WelcomeScreen.this,SignUpFragment.class));
            }
        });

        Permissions = new String[]{
                    Manifest.permission.CAMERA,
                    Manifest.permission.READ_EXTERNAL_STORAGE,
                    Manifest.permission.WRITE_EXTERNAL_STORAGE
        };
        if(!hasPermissions(WelcomeScreen.this,Permissions)){
            ActivityCompat.requestPermissions(WelcomeScreen.this,Permissions,1);
        }
    }

    private boolean hasPermissions(Context context, String... Permissions){
        if(context != null && Permissions != null){
            for(String permission: Permissions) {
                if (ActivityCompat.checkSelfPermission(context, permission) != PackageManager.PERMISSION_GRANTED) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if(requestCode == 1){
            if(grantResults[0] == PackageManager.PERMISSION_GRANTED){
                Toast.makeText(welcomeScreen, "Camera Permission is GRANTED", Toast.LENGTH_SHORT).show();
            }
            else{
                Toast.makeText(welcomeScreen, "Camera Permission is DENIED", Toast.LENGTH_SHORT).show();
            }
        }
        if(requestCode == 1){
            if(grantResults[1] == PackageManager.PERMISSION_GRANTED){
                Toast.makeText(welcomeScreen, "Read Storage Permission is GRANTED", Toast.LENGTH_SHORT).show();
            }
            else{
                Toast.makeText(welcomeScreen, "Read Storage Permission is DENIED", Toast.LENGTH_SHORT).show();
            }
        }
        if(requestCode == 1){
            if(grantResults[2] == PackageManager.PERMISSION_GRANTED){
                Toast.makeText(welcomeScreen, "Write Storage Permission is GRANTED", Toast.LENGTH_SHORT).show();
            }
            else{
                Toast.makeText(welcomeScreen, "Write Storage Permission is DENIED", Toast.LENGTH_SHORT).show();
            }
        }
    }

}
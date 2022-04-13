package com.e.profilenyooop;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class MainScreen extends AppCompatActivity {

    FirebaseAuth mAuth;
    FirebaseUser user;
    DatabaseReference databaseReference;

    TextView fullName,number,email;
    Button editInfoBtn, signOutBtn;

    public static Activity mainScreen;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_screen);
        //Assign
        ApplicationManager manager = ApplicationManager.getInstance();
        manager.SetNetworkInfo();
        manager.UpdateInformation(MainScreen.this, new ApplicationManager.FirebaseRetrieveFinish() {
            @Override
            public void OnCallBack() {
                manager.PrintInfo("Test Info");
                if(user!=null && manager.getFirebaseAuth()!=null) {
                    fullName.setText(manager.FullNameFormat());
                    number.setText(manager.number);
                    email.setText(manager.email);
                    Log.d("Click",email.getText().toString());
                }
                else{
                    Log.d("Click","Failed to Load text");
                    Toast.makeText(MainScreen.this, "Something went wrong!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        mAuth = FirebaseAuth.getInstance();
        user = mAuth.getCurrentUser();
        databaseReference = FirebaseDatabase.getInstance().getReference("Users").child(user.getUid());

        fullName = findViewById(R.id.fullName);
        number = findViewById(R.id.number);
        email = findViewById(R.id.email);
        mainScreen = this;
        editInfoBtn = (Button) findViewById(R.id.editInfoBtn);
        signOutBtn = findViewById(R.id.signOutButton);

        editInfoBtn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                Intent intent = new Intent(MainScreen.this,EditInfo.class);
                startActivity(intent);
            }
        });
        signOutBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mAuth.signOut();
                manager.ClearInformation();
                Intent intent = new Intent(MainScreen.this,LogIn.class);
                startActivity(intent);
                MainScreen.this.finish();
            }
        });
        /*if(user!=null && manager.getFirebaseAuth()!=null) {
            fullName.setText(manager.firstName);
            number.setText(manager.number);
            email.setText(manager.email);
            Log.d("Click",email.getText().toString());
        }
        else{
            Log.d("Click","Failed to Load text");
            Toast.makeText(MainScreen.this, "Something went wrong!", Toast.LENGTH_SHORT).show();
        }*/
    }
}
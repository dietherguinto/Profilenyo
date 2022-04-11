package com.e.profilenyooop;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class MainScreen extends AppCompatActivity {

    FirebaseAuth mAuth;
    FirebaseUser user;
    DatabaseReference databaseReference;

    TextView fullName,number,email;
    Button editInfoBtn;

    public static Activity mainScreen;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_screen);
        //Assign
        ApplicationManager manager = ApplicationManager.getInstance();
        mAuth = FirebaseAuth.getInstance();
        user = mAuth.getCurrentUser();
        databaseReference = FirebaseDatabase.getInstance().getReference("Users").child(user.getUid());

        fullName = findViewById(R.id.fullName);
        number = findViewById(R.id.number);
        email = findViewById(R.id.email);
        mainScreen = this;
        editInfoBtn = (Button) findViewById(R.id.editInfoBtn);
        editInfoBtn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                Intent intent = new Intent(MainScreen.this,EditInfo.class);
                startActivity(intent);
            }
        });
        if(manager.registered) {
            fullName.setText(manager.FullNameFormat());
            number.setText(manager.number);
            email.setText(manager.email);
            Log.d("Click",email.getText().toString());
        }
    }
}
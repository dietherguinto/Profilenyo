package com.e.profilenyooop;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class Scanner extends AppCompatActivity {

    FirebaseAuth mAuth;
    FirebaseUser user;
    DatabaseReference publicDatabaseReference;

    EditText searchNameInput;
    TextView fullNameView, numberView;
    Button searchButton;

    String fullName, number;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scanner);

        mAuth = FirebaseAuth.getInstance();
        user = mAuth.getCurrentUser();
        publicDatabaseReference = FirebaseDatabase.getInstance().getReference("Public");

        fullNameView = findViewById(R.id.fullNameView);
        numberView = findViewById(R.id.numberView);
        searchNameInput = findViewById(R.id.searchInput);
        searchButton = findViewById(R.id.searchButton);

        searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                OnclickSearchButton();
            }
        });
    }

    void OnclickSearchButton(){
        FindUser(new FinishFindUser() {
            @Override
            public void OnCallBack() {
                fullNameView.setText(fullName);
                numberView.setText(number);
                Toast.makeText(Scanner.this,"Scanned!",Toast.LENGTH_SHORT);
            }
        });
    }

    void FindUser(FinishFindUser finishFindUser){
        String searchName = searchNameInput.getText().toString();
        if(!TextUtils.isEmpty(searchName)){
            publicDatabaseReference.child(searchName).get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DataSnapshot> task) {
                    if(task.isSuccessful()){
                        if(task.getResult().exists()) {
                            DataSnapshot dataSnapshot = task.getResult();
                            fullName = String.valueOf(dataSnapshot.child("fullName").getValue());
                            number = String.valueOf(dataSnapshot.child("number").getValue());
                            finishFindUser.OnCallBack();
                        }
                        else{
                            Toast.makeText(Scanner.this,"User doesn't exists",Toast.LENGTH_SHORT);
                        }
                    }
                    else{
                        Toast.makeText(Scanner.this,"Something went wrong!",Toast.LENGTH_SHORT);
                    }
                }
            });
        }
    }
    interface FinishFindUser{
        void OnCallBack();
    }
}
package com.e.profilenyooop;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class ScannedProfile extends AppCompatActivity {

    DatabaseReference publicDatabaseReference;

    ProgressBar progressBar;
    TextView fullNameView, numberView, genderView,ageView, addressView;

    String userId;
    String fullName, number, gender, age, address;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scanned_profile);

        Bundle b  = getIntent().getExtras();
        if(b!=null) {
            userId=b.getString("userId");
        }
        publicDatabaseReference = FirebaseDatabase.getInstance().getReference("Public");
        fullNameView = findViewById(R.id.tv_fullName);
        numberView = findViewById(R.id.tv_number);
        genderView = findViewById(R.id.tv_gender);
        ageView = findViewById(R.id.tv_age);
        addressView = findViewById(R.id.tv_address);
        progressBar= findViewById(R.id.progressBar);
        FindUser(userId, new FinishLoading() {
            @Override
            public void OnCallBack() {
                fullNameView.setText(fullName);
                numberView.setText(number);
                genderView.setText(gender);
                //ageView.setText(age);
                addressView.setText(address);

                progressBar.setVisibility(View.INVISIBLE);
            }
        });
    }
    void FindUser(String find, FinishLoading finishLoading){
        //String searchName = searchNameInput.getText().toString();
        progressBar.setVisibility(View.VISIBLE);
        publicDatabaseReference.child(find).get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DataSnapshot> task) {
                if(task.isSuccessful()){
                    if(task.getResult().exists()) {
                        DataSnapshot dataSnapshot = task.getResult();
                        fullName = String.valueOf(dataSnapshot.child("fullName").getValue());
                        number = String.valueOf(dataSnapshot.child("number").getValue());
                        gender = String.valueOf(dataSnapshot.child("gender").getValue());
                        address = String.valueOf(dataSnapshot.child("address").getValue());
                        //age = String.valueOf(dataSnapshot.child("birthDate"))


                        finishLoading.OnCallBack();
                    }
                    else{
                        Log.d("Click","Doesn't exists");
                        Toast.makeText(ScannedProfile.this,"User doesn't exists",Toast.LENGTH_SHORT).show();
                        progressBar.setVisibility(View.GONE);
                    }
                }
                else{
                    Toast.makeText(ScannedProfile.this,"Something went wrong!",Toast.LENGTH_SHORT).show();
                    //isLoading = false;
                }
            }
        });
    }
    interface FinishLoading{
        void OnCallBack();
    }
}
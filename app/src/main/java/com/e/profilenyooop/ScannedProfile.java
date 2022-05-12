package com.e.profilenyooop;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class ScannedProfile extends AppCompatActivity {

    DatabaseReference publicDatabaseReference;

    LinearLayout layout_load, layout_loaded, layout_error;

    ProgressBar progressBar;
    TextView fullNameView, numberView, genderView,ageView, addressView;

    String userId;
    String fullName, number, gender, age,
            genAdd, barangay, city;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scanned_profile);
        getSupportActionBar().hide();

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
        layout_loaded = findViewById(R.id.linearLayout_loaded);
        layout_load = findViewById(R.id.linearLayout_load);
        layout_error = findViewById(R.id.linearLayout_error);

        FindUser(userId, new FinishLoading() {
            @Override
            public void OnCallBack() {
                fullNameView.setText(fullName);
                numberView.setText(number);
                genderView.setText(gender);
                ageView.setText(age);
                String add = genAdd +", "+ barangay+", "+city;
                addressView.setText(add);

                layout_load.setVisibility(View.GONE);
                progressBar.setVisibility(View.INVISIBLE);
                layout_loaded.setVisibility(View.VISIBLE);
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
                        genAdd = String.valueOf(dataSnapshot.child("genAdd").getValue());
                        barangay = String.valueOf(dataSnapshot.child("barangay").getValue());
                        city = String.valueOf(dataSnapshot.child("city").getValue());

                        int bDay = Integer.parseInt((String) dataSnapshot.child("birthDay").getValue());
                        int bMonth = Integer.parseInt((String) dataSnapshot.child("birthMonth").getValue());
                        int bYear = Integer.parseInt((String) dataSnapshot.child("birthYear").getValue());

                        age = getAge(bDay,bMonth,bYear);

                        finishLoading.OnCallBack();
                    }
                    else{
                        Log.d("Click","Doesn't exists");
                        Toast.makeText(ScannedProfile.this,"User doesn't exists",Toast.LENGTH_SHORT).show();
                        layout_load.setVisibility(View.GONE);
                        progressBar.setVisibility(View.GONE);
                        layout_error.setVisibility(View.VISIBLE);
                    }
                }
                else{
                    Toast.makeText(ScannedProfile.this,"Something went wrong!",Toast.LENGTH_SHORT).show();
                    layout_load.setVisibility(View.GONE);
                    progressBar.setVisibility(View.GONE);
                    layout_error.setVisibility(View.VISIBLE);
                }
            }
        });
    }
    interface FinishLoading{
        void OnCallBack();
    }
    String getAge(int bDay, int bMonth, int bYear){
        Calendar givenCalendar = new GregorianCalendar();
        Calendar today = Calendar.getInstance();

        givenCalendar.set(Calendar.DAY_OF_MONTH, bDay);
        givenCalendar.set(Calendar.MONTH, bMonth -1);
        givenCalendar.set(Calendar.YEAR, bYear);
        int age = today.get(Calendar.YEAR) - givenCalendar.get(Calendar.YEAR);

        if(today.get(Calendar.DAY_OF_YEAR)<givenCalendar.get(Calendar.DAY_OF_YEAR)) age--;

        return age +" y/old";
    }
}
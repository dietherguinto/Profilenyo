package com.e.profilenyooop;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.journeyapps.barcodescanner.BarcodeEncoder;

public class MainScreen extends AppCompatActivity {

    FirebaseAuth mAuth;
    FirebaseUser user;
    DatabaseReference databaseReference;

    TextView fullName,number,email,gender,birthDate;
    Button editInfoBtn, signOutBtn,scanBtn, historyBtn, termsBtn;
    ProgressBar progressBar;
    ImageView QRImage;

    boolean isLoading = false;

    public static Activity mainScreen;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_screen);
        //Assign
        progressBar = findViewById(R.id.progressBar);
        progressBar.setVisibility(View.VISIBLE);
        isLoading=true;
        ApplicationManager manager = ApplicationManager.getInstance();
        manager.SetNetworkInfo();
        /*manager.UpdateInformation(MainScreen.this, new ApplicationManager.FirebaseRetrieveFinish() {
            @Override
            public void OnCallBack() {
                manager.PrintInfo("Test Info");
                if(user!=null && manager.getFirebaseAuth()!=null) {
                    fullName.setText(manager.FullNameFormat());
                    number.setText(manager.number);
                    email.setText(manager.email);
                    gender.setText(manager.gender);
                    birthDate.setText(manager.GetBirthDate());
                    CreateQRImage(manager.getFirebaseAuth().getCurrentUser().getUid());
                    Log.d("Click",email.getText().toString());
                    progressBar.setVisibility(View.INVISIBLE);
                    isLoading = false;
                }
                else{
                    Log.d("Click","Failed to Load text");
                    progressBar.setVisibility(View.INVISIBLE);
                    Toast.makeText(MainScreen.this, "Something went wrong!, Please Try Again", Toast.LENGTH_SHORT).show();
                }
            }
        });*/

        mAuth = FirebaseAuth.getInstance();
        user = mAuth.getCurrentUser();
        databaseReference = FirebaseDatabase.getInstance().getReference("Users").child(user.getUid());

        fullName = findViewById(R.id.fullName);
        number = findViewById(R.id.number);
        email = findViewById(R.id.email);
        gender = findViewById(R.id.gender);
        birthDate = findViewById(R.id.birthDate);
        QRImage = findViewById(R.id.QRImage);
        editInfoBtn = findViewById(R.id.editInfoBtn);
        signOutBtn = findViewById(R.id.signOutButton);
        scanBtn = findViewById(R.id.scanButton);
        historyBtn = findViewById(R.id.historyButton);
        termsBtn = findViewById(R.id.tncButton);
        mainScreen = this;


        editInfoBtn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                if(isLoading) {
                    PleaseWait();
                    return;
                }
                Intent intent = new Intent(MainScreen.this,EditInfo.class);
                startActivity(intent);
            }
        });
        signOutBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                mAuth.signOut();
                manager.ClearInformation();
                Intent intent = new Intent(MainScreen.this,WelcomeScreen.class);
                startActivity(intent);
                MainScreen.this.finish();
            }
        });
        scanBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(isLoading) {
                    PleaseWait();
                    return;
                }
                startActivity(new Intent(MainScreen.this,Scanner.class));
            }
        });
        historyBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(isLoading) {
                    PleaseWait();
                    return;
                }
                startActivity(new Intent(MainScreen.this, ScannedHistory.class));
            }
        });
        termsBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainScreen.this, MainScreenTab.class));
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
    public void PleaseWait(){
        Toast.makeText(MainScreen.this,"Please Wait",Toast.LENGTH_SHORT).show();
    }
    public void CreateQRImage(String text){
        MultiFormatWriter mWriter = new MultiFormatWriter();
        try {
            BitMatrix mMatrix = mWriter.encode(text, BarcodeFormat.QR_CODE,200,200);
            BarcodeEncoder barcodeEncoder = new BarcodeEncoder();
            Bitmap bitMap = barcodeEncoder.createBitmap(mMatrix);
            QRImage.setImageBitmap(bitMap);
        } catch (WriterException e) {
            e.printStackTrace();
        }
    }

}
package com.e.profilenyooop;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.DigitalClock;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.budiyev.android.codescanner.AutoFocusMode;
import com.budiyev.android.codescanner.CodeScanner;
import com.budiyev.android.codescanner.CodeScannerView;
import com.budiyev.android.codescanner.DecodeCallback;
import com.budiyev.android.codescanner.ScanMode;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.zxing.Result;

import java.util.Calendar;

public class Scanner extends AppCompatActivity {

    FirebaseAuth mAuth;
    FirebaseUser user;
    DatabaseReference publicDatabaseReference;

    CodeScanner codeScanner;
    CodeScannerView codeScannerView;

    TextView fullNameView, numberView;
    ProgressBar progressBar;
    DigitalClock digitalClock;

    LinearLayout parentLayout;

    String fullName, number;
    String lastScanned="none";
    boolean isLoading = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scanner);
        getSupportActionBar().hide();

        mAuth = FirebaseAuth.getInstance();
        user = mAuth.getCurrentUser();
        publicDatabaseReference = FirebaseDatabase.getInstance().getReference("Public");

        codeScannerView = findViewById(R.id.scannerView);
        codeScanner = new CodeScanner(this,codeScannerView);
        CodeScannerApply();
        CodeScannerRun();

        //fullNameView = findViewById(R.id.fullNameView);
        //numberView = findViewById(R.id.numberView);
        progressBar = findViewById(R.id.progressBar);
        digitalClock = findViewById(R.id.digitalClock);
        parentLayout = findViewById(R.id.layoutParent);

        progressBar.setVisibility(View.GONE);
        isLoading=false;
        codeScanner.startPreview();

        codeScannerView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                codeScanner.startPreview();
            }
        });

    }

    void CodeScannerApply(){
        codeScanner.setCamera(CodeScanner.CAMERA_BACK);
        codeScanner.setFormats(CodeScanner.ALL_FORMATS);
        codeScanner.setAutoFocusMode(AutoFocusMode.SAFE);
        codeScanner.setScanMode(ScanMode.CONTINUOUS);
        codeScanner.setAutoFocusEnabled(true);
        codeScanner.setFlashEnabled(false);
    }
    void CodeScannerRun(){
        codeScanner.setDecodeCallback(new DecodeCallback() {
            @Override
            public void onDecoded(@NonNull Result result) {
                /*if(lastScanned.equals(result.getText())) {
                    Toast.makeText(Scanner.this,"Already Scanned!",Toast.LENGTH_LONG).show();
                    Log.d("Click","decoding");
                    return;
                }*/
                if(isLoading) return;
                isLoading=true;
                Log.d("Click","decoding");
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        FindUser(result.getText(), new FinishFindUser() {
                            @Override
                            public void OnCallBack(String fullName, String age) {
                                Log.d("Click","Finish");

                                View historyView = getLayoutInflater().inflate(R.layout.layout_row_history,null,false);
                                TextView historyName = historyView.findViewById(R.id.tv_Name);
                                TextView historyTime = historyView.findViewById(R.id.tv_Time);
                                TextView historyAge = historyView.findViewById(R.id.tv_Age);
                                Button historyViewBtn = historyView.findViewById(R.id.btn_View);

                                historyName.setText(fullName);
                                historyTime.setText(digitalClock.getText());
                                historyAge.setText(age);
                                historyViewBtn.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View view) {
                                        OnViewProfile(result.getText(),age);
                                    }
                                });

                                parentLayout.addView(historyView,1);
                                lastScanned = result.getText();
                                //Log.d("Click",bDay+" "+ bMonth+" "+bYear);
                                //fullNameView.setText(result.getText());
                                Log.d("Click","Finish");
                                isLoadingPause(3000);
                                progressBar.setVisibility(View.GONE);
                                Toast.makeText(Scanner.this,"Scanned",Toast.LENGTH_SHORT).show();
                            }
                        });

                    }
                });
            }
        });
    }

    void FindUser(String find, FinishFindUser finishFindUser){
        //String searchName = searchNameInput.getText().toString();
        publicDatabaseReference.child(find).get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DataSnapshot> task) {
                progressBar.setVisibility(View.VISIBLE);
                if(task.isSuccessful()){
                    if(task.getResult().exists()) {
                        DataSnapshot dataSnapshot = task.getResult();
                        String fullName = String.valueOf(dataSnapshot.child("fullName").getValue());
                        int bDay = Integer.parseInt((String) dataSnapshot.child("birthDay").getValue());
                        int bMonth = Integer.parseInt((String) dataSnapshot.child("birthMonth").getValue());
                        int bYear = Integer.parseInt((String) dataSnapshot.child("birthYear").getValue());

                        String age = getAge(bDay,bMonth,bYear);
                        //String time = String.valueOf(dataSnapshot.child("").getValue());
                        finishFindUser.OnCallBack(fullName, age);
                    }
                    else{
                        Log.d("Click","Doesn't exists");
                        isLoadingPause(3000);
                        Toast.makeText(Scanner.this,"User doesn't exists",Toast.LENGTH_SHORT).show();
                        progressBar.setVisibility(View.GONE);
                    }
                }
                else{
                    Toast.makeText(Scanner.this,"Something went wrong!",Toast.LENGTH_SHORT).show();
                    isLoading = false;
                }
            }
        });

    }
    interface FinishFindUser{
        void OnCallBack(String fullName, String age);
    }
    void isLoadingPause(int delay){
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                isLoading = false;
            }
        },delay);
    }
    String getAge(int bDay, int bMonth, int bYear){
        Calendar givenCalendar = Calendar.getInstance();
        Calendar today = Calendar.getInstance();

        Log.d("Mouse", String.valueOf(today.get(Calendar.DATE)));
        givenCalendar.set(bYear,bMonth,bDay);
        int age = today.get(Calendar.YEAR) - givenCalendar.get(Calendar.YEAR);

        if(today.get(Calendar.DAY_OF_YEAR)<givenCalendar.get(Calendar.DAY_OF_YEAR)) age--;

        return age +" years old";
    }
    void OnViewProfile(String userId,String age){
        Log.d("Mouse",userId);
        Intent intent = new Intent(Scanner.this,ScannedProfile.class);
        Bundle b = new Bundle();
        b.putString("age",age);
        b.putString("userId",userId);
        intent.putExtras(b);
        startActivity(intent);
    }
}
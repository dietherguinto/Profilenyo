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
import android.widget.TextClock;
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

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;

public class Scanner extends AppCompatActivity {

    FirebaseAuth mAuth;
    FirebaseUser user;
    DatabaseReference publicDatabaseReference;
    DatabaseReference historyDatabaseReference;

    CodeScanner codeScanner;
    CodeScannerView codeScannerView;

    String currentDate;

    TextView fullNameView, numberView;
    ProgressBar progressBar;
    TextClock textClock;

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
        currentDate = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(new Date());
        historyDatabaseReference = FirebaseDatabase.getInstance().getReference("History").child(user.getUid())
                .child(currentDate);

        codeScannerView = findViewById(R.id.scannerView);
        codeScanner = new CodeScanner(this,codeScannerView);
        CodeScannerApply();
        CodeScannerRun();

        //fullNameView = findViewById(R.id.fullNameView);
        //numberView = findViewById(R.id.numberView);
        progressBar = findViewById(R.id.progressBar);
        parentLayout = findViewById(R.id.layoutParent);
        textClock = findViewById(R.id.textClock);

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
                if(isLoading) return;
                isLoading=true;
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        FindUser(result.getText(), new FinishFindUser() {
                            @Override
                            public void OnCallBack(String fullName, String age) {
                                String oras = (String) textClock.getText();

                                PutOnHistoryScanner(result.getText(), oras, fullName, new FinishHistoryScanner() {
                                    @Override
                                    public void OnCallBack() {
                                        View historyView = getLayoutInflater().inflate(R.layout.layout_row_history,
                                                null,false);
                                        TextView historyName = historyView.findViewById(R.id.tv_Name);
                                        TextView historyTime = historyView.findViewById(R.id.tv_Time);
                                        TextView historyAge = historyView.findViewById(R.id.tv_Age);
                                        Button historyViewBtn = historyView.findViewById(R.id.btn_View);

                                        historyName.setText(fullName);
                                        historyTime.setText(oras);
                                        historyAge.setText(age);
                                        historyViewBtn.setOnClickListener(new View.OnClickListener() {
                                            @Override
                                            public void onClick(View view) {
                                                OnViewProfile(result.getText(),age);
                                            }
                                        });
                                        parentLayout.addView(historyView,1);
                                        lastScanned = result.getText();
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
        //b.putString("age",age);
        b.putString("userId",userId);
        intent.putExtras(b);
        startActivity(intent);
    }
    void PutOnHistoryScanner(String userId, String time, String fullName, FinishHistoryScanner finishHistoryScanner){
        HashMap<String,String> historyHashMap = new HashMap<>();
        historyHashMap.put("fullName", fullName);
        historyHashMap.put("userId", userId);
        historyHashMap.put("time", time);
        historyDatabaseReference.child(time).setValue(historyHashMap).addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {
                if(task.isSuccessful()){
                    finishHistoryScanner.OnCallBack();
                }
                else{
                    isLoadingPause(2000);
                    Toast.makeText(Scanner.this, "Please Try Again", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
    interface FinishHistoryScanner{
        public void OnCallBack();
    }
}
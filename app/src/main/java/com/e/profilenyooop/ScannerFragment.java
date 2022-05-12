package com.e.profilenyooop;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextClock;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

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
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Locale;

public class ScannerFragment extends Fragment {

    FirebaseAuth mAuth;
    FirebaseUser user;
    DatabaseReference publicDatabaseReference;
    DatabaseReference historyDatabaseReference;

    LinearLayout linearLayout;
    CodeScanner codeScanner;
    CodeScannerView codeScannerView;
    TextClock textClock;

    String currentDate;
    ScrollView scrollView;

    String lastScanned="none";
    boolean isLoading = false;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_scanner,container,false);

        mAuth = FirebaseAuth.getInstance();
        user = mAuth.getCurrentUser();
        publicDatabaseReference = FirebaseDatabase.getInstance().getReference("Public");
        currentDate = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(new Date());
        historyDatabaseReference = FirebaseDatabase.getInstance().getReference("History").child(user.getUid())
                .child(currentDate);

        linearLayout = view.findViewById(R.id.nestedLinearLayout);
        codeScannerView = view.findViewById(R.id.scannerView);
        codeScanner = new CodeScanner(view.getContext(), codeScannerView);
        textClock = view.findViewById(R.id.textClock);
        scrollView= view.findViewById(R.id.scrollView);

        CodeScannerApply();
        CodeScannerRun();

        codeScannerView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                codeScanner.startPreview();
            }
        });
        /*scrollView.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                scrollView.getParent().requestDisallowInterceptTouchEvent(true);
                return false;
            }
        });*/

        ((MainScreenTab)getActivity()).scannerFragment = this;
        return view;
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
                getActivity().runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        FindUser(result.getText(), new Scanner.FinishFindUser() {
                            @Override
                            public void OnCallBack(String fullName, String age) {
                                String oras = (String) textClock.getText();

                                PutOnHistoryScanner(result.getText(), oras, fullName, new Scanner.FinishHistoryScanner() {
                                    @Override
                                    public void OnCallBack() {
                                        View historyView = getLayoutInflater().inflate(R.layout.layout_row_scanner,
                                                null,false);
                                        TextView historyName = historyView.findViewById(R.id.tv_fullName);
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
                                        linearLayout.addView(historyView,0);
                                        lastScanned = result.getText();
                                        isLoadingPause(3000);
                                        /*progressBar.setVisibility(View.GONE);
                                        Toast.makeText(Scanner.this,"Scanned",Toast.LENGTH_SHORT).show();*/
                                    }
                                });

                            }
                        });

                    }
                });
            }
        });
    }

    void FindUser(String find, Scanner.FinishFindUser finishFindUser){
        //String searchName = searchNameInput.getText().toString();
        publicDatabaseReference.child(find).get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DataSnapshot> task) {
                //progressBar.setVisibility(View.VISIBLE);
                if(task.isSuccessful()){
                    if(task.getResult().exists()) {
                        DataSnapshot dataSnapshot = task.getResult();
                        String fullName = String.valueOf(dataSnapshot.child("fullName").getValue());
                        int bDay = Integer.parseInt((String) dataSnapshot.child("birthDay").getValue());
                        int bMonth = Integer.parseInt((String) dataSnapshot.child("birthMonth").getValue());
                        int bYear = Integer.parseInt((String) dataSnapshot.child("birthYear").getValue());

                        String age = getAge(bDay,bMonth,bYear);
                        finishFindUser.OnCallBack(fullName, age);
                    }
                    else{
                        Log.d("Click","Doesn't exists");
                        isLoadingPause(3000);
                        Toast.makeText(getActivity(),"User doesn't exists",Toast.LENGTH_SHORT).show();
                        //progressBar.setVisibility(View.GONE);
                    }
                }
                else{
                    Toast.makeText(getActivity(),"Something went wrong!",Toast.LENGTH_SHORT).show();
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
        Calendar givenCalendar = new GregorianCalendar();
        Calendar today = Calendar.getInstance();

        givenCalendar.set(Calendar.DAY_OF_MONTH, bDay);
        givenCalendar.set(Calendar.MONTH, bMonth -1);
        givenCalendar.set(Calendar.YEAR, bYear);
        int age = today.get(Calendar.YEAR) - givenCalendar.get(Calendar.YEAR);

        if(today.get(Calendar.DAY_OF_YEAR)<givenCalendar.get(Calendar.DAY_OF_YEAR)){
            age--;
        }

        return age +" y/old";
    }
    void OnViewProfile(String userId,String age){
        Log.d("Mouse",userId);
        Intent intent = new Intent(getActivity(),ScannedProfile.class);
        Bundle b = new Bundle();
        //b.putString("age",age);
        b.putString("userId",userId);
        intent.putExtras(b);
        startActivity(intent);
    }
    void PutOnHistoryScanner(String userId, String time, String fullName, Scanner.FinishHistoryScanner finishHistoryScanner){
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
                    Toast.makeText(getActivity(), "Please Try Again", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
    interface FinishHistoryScanner{
        public void OnCallBack();
    }
}

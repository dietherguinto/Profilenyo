package com.e.profilenyooop;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class EditInfo extends AppCompatActivity {

    FirebaseAuth mAuth;
    FirebaseUser user;
    DatabaseReference databaseReference;

    ApplicationManager manager;

    EditText firstNameInput,lastNameInput,middleNameInput;
    EditText numberInput,addressInput;
    TextView emailInput;
    Button saveInfoBtn;
    ProgressBar progressBar;

    ConstraintLayout constraint;

    boolean isLoading = false;
    boolean firstBool = false,middleBool=false, lastBool =false;
    boolean numberBool = false, addressBool = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_info);

        mAuth = FirebaseAuth.getInstance();
        user = mAuth.getCurrentUser();
        databaseReference = FirebaseDatabase.getInstance().getReference("Users");

        firstNameInput = findViewById(R.id.firstNameInput);
        lastNameInput = findViewById(R.id.lastNameInput);
        middleNameInput = findViewById(R.id.middleNameInput);
        numberInput = findViewById(R.id.numberInput);
        addressInput = findViewById(R.id.addressInput);
        emailInput = findViewById(R.id.emailInput);
        saveInfoBtn = (Button) findViewById(R.id.buttonSaveInfo);
        constraint = findViewById(R.id.editInfoConstraint);
        progressBar= findViewById( R.id.progressBar);
        manager = ApplicationManager.getInstance();

        if(user != null){
            firstNameInput.setText(manager.firstName);
            middleNameInput.setText(manager.middleName);
            lastNameInput.setText(manager.lastName);
            emailInput.setText(manager.email);
            numberInput.setText(manager.number);
            //addressInput.setText(manager.address); //TODAY
        }

        saveInfoBtn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                OnClickSaveBtn();
            }
        });
    }
    void OnClickSaveBtn(){
        if(isLoading) return;
        isLoading=true;
        progressBar.setVisibility(View.VISIBLE);
        if(!CheckEmptyInformation()){
            isLoading = false;
            progressBar.setVisibility(View.INVISIBLE);
            String errorText = "You must input all the required information.";
            ShowSnackBar(errorText);
        }
        else {
            //Set the data to the Application Manager
            //manager.FullNameSetter("tt","tt","tt");
            manager.FullNameSetter(firstNameInput.getText().toString(),
                    middleNameInput.getText().toString(), lastNameInput.getText().toString());
           /* manager.ContactInfoSetter(numberInput.getText().toString(), emailInput.getText().toString(),
                    addressInput.getText().toString());*/ //TODAY

            manager.FirebaseSaveInformation(new ApplicationManager.SaveFinishCallBack() {
                @Override
                public void OnCallBack() {
                    Toast.makeText(EditInfo.this,"Saved!",Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(EditInfo.this,MainScreen.class);
                    if (MainScreen.mainScreen != null) {
                        MainScreen.mainScreen.finish();
                    }
                    startActivity(intent);
                    EditInfo.this.finish();
                    isLoading=false;
                    progressBar.setVisibility(View.INVISIBLE);
                }
            }, new ApplicationManager.SaveErrorCallBack() {
                @Override
                public void OnCallBack() {
                    Toast.makeText(EditInfo.this,"Something went wrong! Please try again.",
                            Toast.LENGTH_SHORT);
                    isLoading=false;
                    progressBar.setVisibility(View.INVISIBLE);
                }
            });
        }
    }
    void CheckNames(){
        Log.d("Click","names");
        if(!TextUtils.isEmpty(firstNameInput.getText())){
            firstBool =true;
        }
        else firstBool = false;
        if(!TextUtils.isEmpty(middleNameInput.getText())) {
            middleBool =true;
        }else middleBool = false;
        if(!TextUtils.isEmpty(lastNameInput.getText())) {
            lastBool =true;
        }else lastBool=false;
    }
    void CheckContacts(){
        if(!TextUtils.isEmpty(numberInput.getText().toString())) numberBool =true;
        else numberBool = false;
        if(!TextUtils.isEmpty(addressInput.getText().toString())) addressBool =true;
        else addressBool = false;
    }
    boolean CheckEmptyInformation(){
        CheckNames();
        CheckContacts();
        //Log.d("Click", String.valueOf(firstBool)+String.valueOf(middleBool)+String.valueOf(lastBool));
        if(!firstBool||!middleBool||!lastBool||!numberBool||!addressBool){
            return false;
        }
        else {
            return true;
        }

        //if false there are empty input, true there are no empty input
    }
    void ShowSnackBar(String text){
        Snackbar snackbar = Snackbar.make(constraint,text,Snackbar.LENGTH_LONG);
        snackbar.show();
    }

}
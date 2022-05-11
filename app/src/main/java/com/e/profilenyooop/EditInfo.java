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
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class EditInfo extends AppCompatActivity {

    FirebaseAuth mAuth;
    FirebaseUser user;
    DatabaseReference databaseReference;

    ApplicationManager manager;

    EditText firstNameInput,lastNameInput,middleNameInput,
            numberInput, barangayInput, cityInput, streetInput;

    TextInputLayout firstNameLayout, middleNameLayout, lastNameLayout,
            numberLayout, barangayLayout, cityLayout, streetLayout;

    Button saveInfoBtn;
    ProgressBar progressBar;

    ConstraintLayout constraint;

    boolean isLoading = false;
    boolean firstEmpty = false, middleEmpty = false, lastEmpty = false,
            numberEmpty = false, barangayEmpty = false, cityEmpty = false, streetEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_info);
        getSupportActionBar().hide();

        mAuth = FirebaseAuth.getInstance();
        user = mAuth.getCurrentUser();
        databaseReference = FirebaseDatabase.getInstance().getReference("Users");

        firstNameLayout = findViewById(R.id.firstNameLayout);
        middleNameLayout = findViewById(R.id.middleNameLayout);
        lastNameLayout = findViewById(R.id.lastNameLayout);
        numberLayout = findViewById(R.id.numberLayout);
        barangayLayout = findViewById(R.id.barangayLayout);
        cityLayout = findViewById(R.id.cityLayout);
        streetLayout = findViewById(R.id.streetLayout);

        firstNameInput = findViewById(R.id.firstNameInput);
        lastNameInput = findViewById(R.id.lastNameInput);
        middleNameInput = findViewById(R.id.middleNameInput);
        numberInput = findViewById(R.id.numberInput);
        barangayInput = findViewById(R.id.barangayInput);
        cityInput = findViewById(R.id.cityInput);
        streetInput = findViewById(R.id.streetInput);

        saveInfoBtn = findViewById(R.id.buttonSaveInfo);
        constraint = findViewById(R.id.editInfoConstraint);
        progressBar= findViewById( R.id.progressBar);
        manager = ApplicationManager.getInstance();

        if(user != null){
            firstNameInput.setText(manager.firstName);
            middleNameInput.setText(manager.middleName);
            lastNameInput.setText(manager.lastName);
            numberInput.setText(manager.number);
            barangayInput.setText(manager.barangay);
            cityInput.setText(manager.city);
            streetInput.setText(manager.genAdd);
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
            manager.FullNameSetter(firstNameInput.getText().toString(),
                    middleNameInput.getText().toString(), lastNameInput.getText().toString());
            manager.ContactInfoSetter(numberInput.getText().toString(),streetInput.getText().toString(),
                    barangayInput.getText().toString(),cityInput.getText().toString());

            manager.FirebaseSaveInformation(new ApplicationManager.SaveFinishCallBack() {
                @Override
                public void OnCallBack() {
                    Toast.makeText(EditInfo.this,"Saved!",Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(EditInfo.this,MainScreenTab.class);
                    if (MainScreenTab.mainScreenTab != null) {
                        MainScreenTab.mainScreenTab.finish();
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
    void CheckInput(){
        if(TextUtils.isEmpty(firstNameInput.getText())){
            firstEmpty =true;
            firstNameLayout.setError("Field is required");
        }
        else{
            firstNameLayout.setError(null);
            firstEmpty =false;
        }
        if(TextUtils.isEmpty(middleNameInput.getText())){
            middleEmpty =true;
            middleNameLayout.setError("Field is required");
        }
        else{
            middleNameLayout.setError(null);
            middleEmpty =false;
        }
        if(TextUtils.isEmpty(lastNameInput.getText())){
            lastEmpty =true;
            lastNameLayout.setError("Field is required");
        }
        else{
            lastNameLayout.setError(null);
            lastEmpty =false;
        }
        if(TextUtils.isEmpty(numberInput.getText())){
            numberEmpty =true;
            numberLayout.setError("Field is required");
        }
        else{
            numberLayout.setError(null);
            numberEmpty =false;
        }
        if(TextUtils.isEmpty(barangayInput.getText())){
            barangayEmpty =true;
            barangayLayout.setError("Field is required");
        }
        else{
            barangayLayout.setError(null);
            barangayEmpty =false;
        }
        if(TextUtils.isEmpty(cityInput.getText())){
            cityEmpty =true;
            cityLayout.setError("Field is required");
        }
        else{
            cityLayout.setError(null);
            cityEmpty =false;
        }
        if(TextUtils.isEmpty(streetInput.getText())){
            streetEmpty =true;
            streetLayout.setError("Field is required");
        }
        else{
            streetLayout.setError(null);
            streetEmpty =false;
        }
    }
    boolean CheckEmptyInformation(){
        CheckInput();
        if(firstEmpty||middleEmpty||lastEmpty||numberEmpty||
            barangayEmpty||cityEmpty||streetEmpty){
            return false;
        }
        else {
            return true;
        }

    }
    void ShowSnackBar(String text){
        Snackbar snackbar = Snackbar.make(constraint,text,Snackbar.LENGTH_LONG);
        snackbar.show();
    }

}
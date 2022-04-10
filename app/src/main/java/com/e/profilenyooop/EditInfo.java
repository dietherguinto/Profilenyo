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

import com.google.android.material.snackbar.Snackbar;

public class EditInfo extends AppCompatActivity {

    EditText firstNameInput,lastNameInput,middleNameInput;
    EditText numberInput,emailInput;
    Button saveInfoBtn;
    ConstraintLayout constraint;

    boolean firstBool = false,middleBool=false, lastBool =false;
    boolean numberBool = false, emailBool = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_info);

        firstNameInput = findViewById(R.id.firstNameInput);
        lastNameInput = findViewById(R.id.lastNameInput);
        middleNameInput = findViewById(R.id.middleNameInput);
        numberInput = findViewById(R.id.numberInput);
        emailInput = findViewById(R.id.emailInput);
        saveInfoBtn = (Button) findViewById(R.id.buttonSaveInfo);
        constraint = findViewById(R.id.editInfoConstraint);
        final ApplicationManager manager = ApplicationManager.getInstance();

        if(manager.registered){
            firstNameInput.setText(manager.firstName);
            middleNameInput.setText(manager.middleName);
            lastNameInput.setText(manager.lastName);
            emailInput.setText(manager.email);
            numberInput.setText(manager.number);
        }

        saveInfoBtn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                if(!CheckEmptyInformation()){
                    String errorText = "You must input all the required information.";
                    ShowSnackBar(errorText);
                }
                else {
                    //Set the data to the Application Manager
                    //manager.FullNameSetter("tt","tt","tt");
                    manager.FullNameSetter(firstNameInput.getText().toString(),
                            middleNameInput.getText().toString(), lastNameInput.getText().toString());
                    manager.ContactInfoSetter(numberInput.getText().toString(), emailInput.getText().toString());
                    manager.registered = true;

                    Intent intent = new Intent(EditInfo.this, MainScreen.class);
                    if (MainScreen.mainScreen != null) {
                        MainScreen.mainScreen.finish();
                    }
                    startActivity(intent);
                    EditInfo.this.finish();
                }
            }
        });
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

        if(!TextUtils.isEmpty(emailInput.getText().toString())) emailBool =true;
        else emailBool=false;
        if(!TextUtils.isEmpty(numberInput.getText().toString())) numberBool =true;
        else numberBool = false;
    }
    boolean CheckEmptyInformation(){
        CheckNames();
        CheckContacts();
        //Log.d("Click", String.valueOf(firstBool)+String.valueOf(middleBool)+String.valueOf(lastBool));
        if(!firstBool||!middleBool||!lastBool||!emailBool||!numberBool){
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
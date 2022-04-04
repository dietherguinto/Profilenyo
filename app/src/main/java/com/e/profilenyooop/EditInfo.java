package com.e.profilenyooop;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class EditInfo extends AppCompatActivity {

    EditText firstNameInput,lastNameInput,middleNameInput;
    EditText numberInput,emailInput;
    Button saveInfoBtn;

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
        if(firstNameInput.getText()!=null) firstBool =true;
        if(middleNameInput.getText()!=null) middleBool =true;
        if(lastNameInput.getText()!=null) lastBool =true;
    }
    void CheckContacts(){
        if(emailInput.getText()!=null) emailBool =true;
        if(numberInput.getText()!=null) numberBool =true;
    }
    boolean CheckEmptyInformation(){
        CheckNames();
        CheckContacts();
        if(!firstBool||!middleBool||!lastBool||!emailBool||!numberBool)
            return false;
        else return true;

        //if false there are empty input, true there are no empty input
    }
    void ShowSnackBar(String text){
        // Snackbar snackbar = Snackbar.make()
    }
}
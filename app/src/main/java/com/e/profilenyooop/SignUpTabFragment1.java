package com.e.profilenyooop;

import android.os.Bundle;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.textfield.TextInputLayout;

public class SignUpTabFragment1 extends Fragment {

    public EditText firstName, middleName, lastName;
    public RadioGroup radioGender;

    TextInputLayout firstNameLayout, middleNameLayout,lastNameLayout;
    View mView;

    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState){
        View view = inflater.inflate(R.layout.fragment_signup_tab_1,container,false);

        ((SignUpFragment)getActivity()).signUpTabFragment1 = this;

        firstName = view.findViewById(R.id.firstNameInput);
        middleName = view.findViewById(R.id.middleNameInput);
        lastName = view.findViewById(R.id.lastNameInput);
        radioGender = view.findViewById(R.id.radioGender);
        firstNameLayout = view.findViewById(R.id.firstNameLayout);
        middleNameLayout = view.findViewById(R.id.middleNameLayout);
        lastNameLayout = view.findViewById(R.id.lastNameLayout);

        mView = view;
        return view;
    }
    public String getGender(){

        int genId = radioGender.getCheckedRadioButtonId();
        RadioButton RB = mView.findViewById(genId);
        String gender = RB.getText().toString();
        return gender;
    }
}

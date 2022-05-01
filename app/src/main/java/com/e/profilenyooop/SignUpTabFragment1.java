package com.e.profilenyooop;

import android.os.Bundle;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RadioGroup;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class SignUpTabFragment1 extends Fragment {

    EditText firstName, middleName, lastName;
    RadioGroup radioGender;

    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState){
        View view = inflater.inflate(R.layout.fragment_signup_tab_1,container,false);
        firstName = view.findViewById(R.id.firstNameInput);
        middleName = view.findViewById(R.id.middleNameInput);
        lastName = view.findViewById(R.id.lastNameInput);
        radioGender = view.findViewById(R.id.radioGender);

        return view;
    }
}

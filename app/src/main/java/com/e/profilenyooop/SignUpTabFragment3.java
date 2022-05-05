package com.e.profilenyooop;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.textfield.TextInputLayout;

public class SignUpTabFragment3 extends Fragment {

    EditText email,password;
    CheckBox agreeBox;
    TextView tncText;

    TextInputLayout emailLayout, passwordLayout,tnCLayout;

    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState){
        View view = inflater.inflate(R.layout.fragment_signup_tab_3,container,false);

        ((SignUpFragment)getActivity()).signUpTabFragment3 = this;
        email= view.findViewById(R.id.emailInput);
        password = view.findViewById(R.id.passwordInput);
        agreeBox = view.findViewById(R.id.agreeCheckBox);

        emailLayout = view.findViewById(R.id.firstNameLayout);
        passwordLayout = view.findViewById(R.id.passwordLayout);
        tnCLayout = view.findViewById(R.id.tnCLayout);
        tncText = view.findViewById(R.id.termsNCondition);
        tncText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(container.getContext(),TermsNConditions.class));
            }
        });
        return view;
    }
    public boolean CheckBoxValue(){
        return agreeBox.isChecked();
    }
}

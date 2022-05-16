package com.e.profilenyooop;

import static android.content.ContentValues.TAG;

import android.app.DatePickerDialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.textfield.TextInputLayout;

import java.util.Calendar;

public class SignUpTabFragment2 extends Fragment {

    EditText barangay, city, genAdd, number;
    Integer birthDay,birthMonth,birthYear;

    TextInputLayout barangayLayout, cityLayout, genAddLayout, numberLayout, birthDateLayout;

    TextView mDisplayDate;
    DatePickerDialog.OnDateSetListener mDateSetListener;
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState){
        View view = inflater.inflate(R.layout.fragment_signup_tab_2,container,false);

        ((SignUpFragment)getActivity()).signUpTabFragment2 = this;
        barangay = view.findViewById(R.id.barangayInput);
        city = view.findViewById(R.id.cityInput);
        genAdd = view.findViewById(R.id.streetInput);
        number = view.findViewById(R.id.phoneInput);
        mDisplayDate = view.findViewById(R.id.birthDateInput);
        barangayLayout = view.findViewById(R.id.firstNameLayout);
        cityLayout = view.findViewById(R.id.cityLayout);
        genAddLayout = view.findViewById(R.id.middleNameLayout);
        numberLayout = view.findViewById(R.id.lastNameLayout);
        birthDateLayout = view.findViewById(R.id.birthDateLayout);

        mDisplayDate.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                Calendar cal = Calendar.getInstance();
                int year = cal.get(Calendar.YEAR);
                int month = cal.get(Calendar.MONTH);
                int day = cal.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog dialog = new DatePickerDialog(((SignUpFragment)getActivity()),
                        android.R.style.Theme_Holo_Light_Dialog_MinWidth
                        ,mDateSetListener,year,month,day);
                dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
                dialog.show();
            }
        });
        mDateSetListener = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker datePicker, int year, int month, int day) {
                month = month+1;
                Log.d(TAG, "onDateSet: mm/dd/yyyy: " + month + "/" + day + "/" + year);

                birthDay = day;
                birthMonth = month;
                birthYear = year;

                String date = month + "/" + day + "/" + year;
                mDisplayDate.setText(date);
            }
        };
        return view;
    }
}

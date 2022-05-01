package com.e.profilenyooop;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import java.util.Set;

public class SignUpFragment extends AppCompatActivity {

    TextView infoTextView, logInText;
    Button nextButton, prevButton;
    ViewPager viewPager;
    SignUpAdapter signUpAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up_fragment);
        getSupportActionBar().hide();

        infoTextView = findViewById(R.id.infoTextView);
        logInText = findViewById(R.id.logInText);
        nextButton = findViewById(R.id.nextButton);
        viewPager = findViewById(R.id.viewPager);
        prevButton = findViewById(R.id.prevButton);

        signUpAdapter = new SignUpAdapter(getSupportFragmentManager());
        setupViewPager(viewPager);

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                NextClick();
            }
        });
        prevButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                PrevClick();
            }
        });

    }
    void setupViewPager(ViewPager viewPager){
        SignUpAdapter adapter = new SignUpAdapter(getSupportFragmentManager());
        adapter.addFragment(new SignUpTabFragment1());
        adapter.addFragment(new SignUpTabFragment2());
        adapter.addFragment(new SignUpTabFragment3());
        viewPager.setAdapter(adapter);
    }
    void NextClick(){
        int i = viewPager.getCurrentItem();
        switch (i){
            case 0:
                SetViewPager(1);
                prevButton.setVisibility(View.VISIBLE);
                break;
            case 1:
                SetViewPager(2);
                nextButton.setText("Sign Up");
                break;
            case 2:
                break;
        }
    }
    void PrevClick(){
        int i = viewPager.getCurrentItem();
        switch (i){
            case 0:
                break;
            case 1:
                SetViewPager(0);
                prevButton.setVisibility(View.INVISIBLE);
                break;
            case 2:
                SetViewPager(1);
                nextButton.setText("Next");
                break;
        }
    }
    void SetViewPager(int fragmentNumber){
        viewPager.setCurrentItem(fragmentNumber);
    }
}
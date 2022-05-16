package com.e.profilenyooop;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.budiyev.android.codescanner.CodeScanner;

public class SettingsFragment extends Fragment {

    Button editBtn, tncBtn, historyBtn, signOutBtn;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_settings,container,false);

        editBtn = view.findViewById(R.id.settings_edtBtn);
        tncBtn = view.findViewById(R.id.settings_tncBtn);
        historyBtn = view.findViewById(R.id.settings_historyBtn);
        signOutBtn = view.findViewById(R.id.settings_signOutBtn);

        historyBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(container.getContext(),ScannedHistory.class));
            }
        });
        tncBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(container.getContext(),TermsNConditions.class));
            }
        });
        signOutBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ApplicationManager manager = ApplicationManager.getInstance();
                manager.getFirebaseAuth().signOut();
                manager.ClearInformation();
                startActivity(new Intent(container.getContext(),WelcomeScreen.class));
                getActivity().finish();
            }
        });
        editBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(container.getContext(),EditInfo.class));

            }
        });

        ((MainScreenTab)getActivity()).settingsFragment = this;
        return view;
    }

}

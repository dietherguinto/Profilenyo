package com.e.profilenyooop;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.DigitalClock;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.w3c.dom.Text;

public class ScannedHistory extends AppCompatActivity {

    LinearLayout parentLayout;
    Button btn_create;
    EditText inputName;
    DigitalClock digitalClock;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scanned_history);

        parentLayout = findViewById(R.id.parentLinearLayout);
        btn_create = findViewById(R.id.btn_Create);
        inputName = findViewById(R.id.inputName);
        digitalClock = findViewById(R.id.digitalClock);

        btn_create.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.d("Click","Clicked");
                if(TextUtils.isEmpty(inputName.getText().toString())) return;
                CreateClick(inputName.getText().toString());
            }
        });
    }

    void CreateClick(String firstName){

        View historyView = getLayoutInflater().inflate(R.layout.layout_row_history,null,false);
        TextView historyName = historyView.findViewById(R.id.tv_Name);
        TextView historyTime = historyView.findViewById(R.id.tv_Time);
        TextView historyAge = historyView.findViewById(R.id.tv_Age);
        //TextView historyNumber = historyView.findViewById(R.id.tv_Number);
        Button historyViewBtn = historyView.findViewById(R.id.btn_View);

        historyName.setText(firstName);
        historyTime.setText(digitalClock.getText());
        historyViewBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                parentLayout.removeView(historyView);
            }
        });

        parentLayout.addView(historyView,1);
        Log.d("Click","Finish");
    }
}
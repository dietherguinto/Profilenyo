package com.e.profilenyooop;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.DigitalClock;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.e.profilenyooop.Adapter.ChildAdapter;
import com.e.profilenyooop.Adapter.ParentAdapter;
import com.e.profilenyooop.Model.ParentItem;
import com.e.profilenyooop.viewmodel.FirebaseViewModel;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import org.w3c.dom.Text;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ScannedHistory extends AppCompatActivity {

   private RecyclerView parentRecyclerView;
   private FirebaseViewModel firebaseViewModel;
   ParentAdapter parentAdapter;
   ChildAdapter.ChildBtnListener btnListener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scanned_history);
        getSupportActionBar().hide();

        parentRecyclerView = findViewById(R.id.mainRecycler);

        setOnClickListener();
        parentRecyclerView.setHasFixedSize(false);
        parentRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        parentAdapter = new ParentAdapter(btnListener);
        parentRecyclerView.setAdapter(parentAdapter);

        firebaseViewModel = new ViewModelProvider(this).get(FirebaseViewModel.class);

        firebaseViewModel.getAllData();
        firebaseViewModel.getParentItemMutableLiveData().observe(this, new Observer<List<ParentItem>>() {
            @Override
            public void onChanged(List<ParentItem> parentItems) {
                parentAdapter.setParentItemList(parentItems);
                parentAdapter.notifyDataSetChanged();
            }
        });
        firebaseViewModel.getDatabaseErrorMutableLiveData().observe(this, new Observer<DatabaseError>() {
            @Override
            public void onChanged(DatabaseError databaseError) {
                Toast.makeText(ScannedHistory.this, databaseError.toString(),Toast.LENGTH_SHORT);
            }
        });
    }

    private void setOnClickListener() {
        btnListener = new ChildAdapter.ChildBtnListener() {
            @Override
            public void OnClick(View v, int position, int parentPosition) {
                Intent intent = new Intent(ScannedHistory.this,ScannedProfile.class);
                Bundle b = new Bundle();
                //b.putString("age",age);
                b.putString("userId",parentAdapter.getParentItemList().get(parentPosition).getChildItemList()
                .get(position).getChildUserId());
                intent.putExtras(b);
                startActivity(intent);
            }
        };
    }


}
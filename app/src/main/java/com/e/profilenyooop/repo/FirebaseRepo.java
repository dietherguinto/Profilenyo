package com.e.profilenyooop.repo;

import android.util.Log;

import androidx.annotation.NonNull;

import com.e.profilenyooop.Adapter.ParentAdapter;
import com.e.profilenyooop.ApplicationManager;
import com.e.profilenyooop.Model.ChildItem;
import com.e.profilenyooop.Model.ParentItem;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.GenericTypeIndicator;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class FirebaseRepo {


    private DatabaseReference historyDatabase;
    private OnRealtimeDbTaskComplete onRealtimeDbTaskComplete;

    ApplicationManager applicationManager = ApplicationManager.getInstance();

    public FirebaseRepo(OnRealtimeDbTaskComplete onRealtimeDbTaskComplete){
        this.onRealtimeDbTaskComplete = onRealtimeDbTaskComplete;
        historyDatabase = FirebaseDatabase.getInstance().getReference("History")
                .child(applicationManager.getFirebaseAuth().getUid());
    }

    public void getAllData(){
        historyDatabase.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                List<ParentItem> parentItemList = new ArrayList<>();
                for(DataSnapshot ds: snapshot.getChildren()){
                    ParentItem parentItem = new ParentItem();
                    parentItem.setDate(ds.getKey().toString());


                    ArrayList<ChildItem>  childArray = new ArrayList<>();
                    for(DataSnapshot childDs: ds.getChildren()){
                        ChildItem childItem = new ChildItem();
                        childItem.setChildName(String.valueOf(childDs.child("fullName").getValue()));
                        childItem.setChildTime(String.valueOf(childDs.child("time").getValue()));
                        childItem.setChildUserId(String.valueOf(childDs.child("userId").getValue()));
                        childArray.add(childItem);
                    }
                    Collections.sort(childArray);

                    parentItem.setChildItemList(childArray);
                    parentItemList.add(parentItem);
                }
                Collections.sort(parentItemList);
                onRealtimeDbTaskComplete.OnSuccess(parentItemList);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                onRealtimeDbTaskComplete.OnFailure(error);
            }
        });
    }

    public interface OnRealtimeDbTaskComplete{
        void OnSuccess(List<ParentItem> parentItemList);
        void OnFailure(DatabaseError error);
    }

}

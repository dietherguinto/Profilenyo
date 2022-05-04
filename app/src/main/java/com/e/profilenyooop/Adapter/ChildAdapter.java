package com.e.profilenyooop.Adapter;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.e.profilenyooop.Model.ChildItem;
import com.e.profilenyooop.R;
import com.e.profilenyooop.ScannedProfile;
import com.e.profilenyooop.Scanner;

import java.util.Collections;
import java.util.List;

public class ChildAdapter extends RecyclerView.Adapter<ChildAdapter.ChildViewHolder> {

    private List<ChildItem> childItemList;
    private ChildBtnListener btnListener;
    ChildViewHolder rootHolder;
    int parentPosition;

    public ChildAdapter(ChildBtnListener btnListener, int parentPosition){
        this.btnListener = btnListener;
        this.parentPosition = parentPosition;
    }
    public void setChildItemList(List<ChildItem> childItemList){
        this.childItemList = childItemList;

        this.childItemList.removeAll(Collections.singleton(null));
    }

    @NonNull
    @Override
    public ChildViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_child_item, parent, false);
        return new ChildViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChildViewHolder holder, int position) {

        rootHolder = holder;
        ChildItem childItem = childItemList.get(position);
        holder.childName.setText(childItem.getChildName());
        holder.childTime.setText(childItem.getChildTime());

    }

    @Override
    public int getItemCount() {
        if(childItemList !=null){
            return childItemList.size();
        } else return 0;
    }

    public class ChildViewHolder extends RecyclerView.ViewHolder implements  View.OnClickListener{

        private TextView childName;
        private TextView childTime;
        private Button childBtn;

        public ChildViewHolder(@NonNull View itemView){
            super(itemView);

            childName = itemView.findViewById(R.id.childName);
            childTime = itemView.findViewById(R.id.childTime);
            childBtn = itemView.findViewById(R.id.childButton);
            childBtn.setOnClickListener(this);

        }

        @Override
        public void onClick(View view) {
            btnListener.OnClick(view, getAdapterPosition(), parentPosition);
        }
    }
    public interface ChildBtnListener{
        void OnClick(View v, int position, int parentPosition);
    }
}

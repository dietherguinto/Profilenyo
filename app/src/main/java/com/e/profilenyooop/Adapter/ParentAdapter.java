package com.e.profilenyooop.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.e.profilenyooop.Model.ParentItem;
import com.e.profilenyooop.R;
import com.google.firebase.database.DataSnapshot;

import java.util.List;

public class ParentAdapter extends RecyclerView.Adapter<ParentAdapter.ParentViewHolder>{

    private List<ParentItem> parentItemList;
    private List<DataSnapshot> parentSnapShotList;
    ChildAdapter.ChildBtnListener btnListener;

    public ParentAdapter(ChildAdapter.ChildBtnListener btnListener){
        this.btnListener = btnListener;
    }
    public void setParentItemList(List<ParentItem> parentItemList){
        this.parentItemList = parentItemList;
    }

    public List<ParentItem> getParentItemList() {
        return parentItemList;
    }

    @NonNull
    @Override
    public ParentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_parent_item, parent,false);
        return new ParentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ParentViewHolder holder, int position) {

        ParentItem parentItem = parentItemList.get(position);
        holder.parentDate.setText(parentItem.getDate());

        holder.childRecyclerView.setHasFixedSize(false);
        holder.childRecyclerView.setLayoutManager(new LinearLayoutManager(holder.itemView.getContext()));
        ChildAdapter childAdapter = new ChildAdapter(btnListener, holder.getAdapterPosition());
        childAdapter.setChildItemList(parentItem.getChildItemList());
        holder.childRecyclerView.setAdapter(childAdapter);
        childAdapter.notifyDataSetChanged();
    }

    @Override
    public int getItemCount() {
        if (parentItemList != null) {
            return parentItemList.size();
        } else{
            return  0;
        }
    }

    public class ParentViewHolder extends RecyclerView.ViewHolder{
        private TextView parentDate;
        private RecyclerView childRecyclerView;
        public ParentViewHolder(@NonNull View itemView){
            super(itemView);

            parentDate = itemView.findViewById(R.id.parentDate);
            childRecyclerView = itemView.findViewById(R.id.childRecyclerView);
        }
    }
}

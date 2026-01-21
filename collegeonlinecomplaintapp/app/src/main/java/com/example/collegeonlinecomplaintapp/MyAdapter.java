package com.example.collegeonlinecomplaintapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.Viewholder> {
    ArrayList<feedback> mList;
    private MyAdapter.RecyclerViewClickListener listener;

    public MyAdapter(ArrayList<feedback> mList, RecyclerViewClickListener listener) {
        this.mList = mList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public Viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.data_list,parent,false);

        return new Viewholder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Viewholder holder, int position) {
        feedback vacancy1 = mList.get(position);
        holder.txtbname.setText(vacancy1.getSname());
        holder.txtaddress.setText(vacancy1.getTeachername());
        holder.txttype.setText(vacancy1.getEnterfeedback());
    }

    @Override
    public int getItemCount() {
        return mList.size();
    }
    public interface RecyclerViewClickListener{
        void onClick(View v, int position);
    }

    public class Viewholder extends RecyclerView.ViewHolder implements  View.OnClickListener{

        ImageView img1;
        TextView txtbname,txtaddress,txttype;

        public Viewholder(@NonNull View itemView) {
            super(itemView);


            txtbname = itemView.findViewById(R.id.txtbname);
            txtaddress = itemView.findViewById(R.id.txtprofile);
            txttype = itemView.findViewById(R.id.txtaddress);
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View view) {
            listener.onClick(view,getAdapterPosition());
        }
    }
}

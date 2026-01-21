package com.example.collegeonlinecomplaintapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

public class OurAdapter extends RecyclerView.Adapter<OurAdapter.Viewholder>{
    ArrayList<MyComplaint> mList;
   Context context;

    public OurAdapter(ArrayList<MyComplaint> mList, Context context) {
        this.mList = mList;
        this.context = context;
    }

    @NonNull
    @Override
    public Viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.useritem,parent,false);

        return new Viewholder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Viewholder holder, int position) {
        MyComplaint vacancy1 = mList.get(position);
        holder.txtbname.setText(vacancy1.getName());
        holder.txtaddress.setText(vacancy1.getMyclass());
        holder.txttype.setText(vacancy1.getDept());
        Glide.with(holder.img1.getContext()).load(vacancy1.getImageurl()).into(holder.img1);
        holder.relativeLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(v.getContext(), details.class);

                intent.putExtra("name", vacancy1.getName());
                intent.putExtra("class",vacancy1.getMyclass());
                intent.putExtra("department",vacancy1.getDept());
                intent.putExtra("batch",vacancy1.getBatch());
                intent.putExtra("des",vacancy1.getDes());
                intent.putExtra("location",vacancy1.getLocation());
                intent.putExtra("url",vacancy1.getImageurl());


                v.getContext().startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return mList.size();

    }

    public class Viewholder extends RecyclerView.ViewHolder{

        ImageView img1;
        TextView txtbname,txtaddress,txttype;
        RelativeLayout relativeLayout;

        public Viewholder(@NonNull View itemView) {


            super(itemView);

            img1 =itemView.findViewById(R.id.img1);
            txtbname = itemView.findViewById(R.id.nametext);
            txtaddress = itemView.findViewById(R.id.coursetext);
            txttype = itemView.findViewById(R.id.emailtext);
            relativeLayout=itemView.findViewById(R.id.relative);

        }


    }
}

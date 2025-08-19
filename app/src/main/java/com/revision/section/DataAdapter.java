package com.revision.section;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;


public class DataAdapter extends RecyclerView.Adapter<DataAdapter.MyViewHolder> {
    RecyclerVIewInterface recyclerVIewInterface;
    Context context;
    ArrayList<DataModel> arrayList;

    public DataAdapter(Context context, ArrayList<DataModel> arrayList) {
        this.context = context;
        this.arrayList = arrayList;

    }
    public DataAdapter(Context context, ArrayList<DataModel> arrayList,RecyclerVIewInterface recyclerVIewInterface) {
        this.context = context;
        this.arrayList = arrayList;
        this.recyclerVIewInterface=recyclerVIewInterface;
    }


    public void addModel(DataModel dataModel)
    {
      //  arrayList.add(dataModel);
      notifyDataSetChanged();
    }
    public void clear(){
       //arrayList.clear();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.data_row,parent,false);
        MyViewHolder myViewHolder=new MyViewHolder(view,recyclerVIewInterface);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        //holder.bindView(arrayList.get(position));
        holder.srText.setText(arrayList.get(position).fsr);
        holder.nameText.setText(arrayList.get(position).fname);
        holder.statusText.setText(arrayList.get(position).ftype);
        //holder.yearText.setText(arrayList.get(position).fcolor);
        holder.yearText.setText(arrayList.get(position).fyear);
        String s=arrayList.get(position).fcolor;
        //s=s.substring(3,10);
        //holder.mycardview.setBackgroundResource(R.drawable.cardviewbackground);
        holder.mycardview.setBackgroundColor(Color.parseColor(s));
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder{
        Button btnrow;

        private TextView srText,nameText,statusText,yearText;
        private CardView mycardview;
        public MyViewHolder(@NonNull View itemView,RecyclerVIewInterface recyclerVIewInterface) {
            super(itemView);

            srText=(TextView)itemView.findViewById(R.id.fsr_row);
            nameText=(TextView)itemView.findViewById(R.id.fname_row);
            statusText=(TextView)itemView.findViewById(R.id.fstatus_row);
            yearText=(TextView)itemView.findViewById(R.id.fyear_row);
            mycardview=(CardView) itemView.findViewById(R.id.mycardview);
            btnrow=(Button) itemView.findViewById(R.id.btnrow);
            btnrow.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if(recyclerVIewInterface!=null)
                    {
                        //int pos=getAdapterPosition();
                        //if(pos!=RecyclerView.NO_POSITION)
                          //  recyclerVIewInterface.OnItemClick(pos);

                    }
                    int pos=getAdapterPosition();

                        recyclerVIewInterface.OnItemClick(pos);
                       // recyclerVIewInterface.


                }

            });

        }


    }

}

package com.revision.section;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class DataAdapterEdit extends RecyclerView.Adapter<DataAdapterEdit.editViewHolder> {
    RecyclerViewEditInterface recyclerViewEditInterface;
    Context context;
    ArrayList<DataModel> arrayList;
    public DataAdapterEdit(Context context, ArrayList<DataModel> arrayList) {
        this.context = context;
        this.arrayList = arrayList;

    }

    public DataAdapterEdit(Context context,ArrayList<DataModel> arrayList, RecyclerViewEditInterface recyclerViewEditInterface) {
        this.context = context;
        this.arrayList = arrayList;
        this.recyclerViewEditInterface=recyclerViewEditInterface;
    }


    @NonNull
    @Override
    public DataAdapterEdit.editViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.data_rowedit,parent,false);
        editViewHolder editviewholder=new editViewHolder(view,recyclerViewEditInterface);
        return editviewholder;
    }

    @Override
    public void onBindViewHolder(@NonNull DataAdapterEdit.editViewHolder holder, int position) {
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

    public class editViewHolder extends RecyclerView.ViewHolder {
        private TextView srText,nameText,statusText,yearText;
        private CardView mycardview;

        public editViewHolder(@NonNull View itemView, RecyclerViewEditInterface recyclerViewEditInterface) {
            super(itemView);
            srText=(TextView)itemView.findViewById(R.id.fsr_row_edit);
            nameText=(TextView)itemView.findViewById(R.id.fname_row_edit);
            statusText=(TextView)itemView.findViewById(R.id.fstatus_row_edit);
            yearText=(TextView)itemView.findViewById(R.id.fyear_row_edit);
            mycardview=(CardView) itemView.findViewById(R.id.mycardview_edit);
            mycardview.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    int pos=getAdapterPosition();
                    recyclerViewEditInterface.OnItemClick(pos);


                }
            });

        }
    }
}

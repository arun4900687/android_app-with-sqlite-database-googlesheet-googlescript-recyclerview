package com.revision.section;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;


public class DataAdapterUpdate extends RecyclerView.Adapter<DataAdapterUpdate.MyViewHolder> {

  private final RecylerViewUpdateInterface recylerViewUpdateInterface;

    Context context;
    ArrayList<DataModel> arrayList;
/*
    public DataAdapterUpdate (Context context, ArrayList<DataModel> arrayList) {
        this.context = context;
        this.arrayList = arrayList;

    }

 */
    public DataAdapterUpdate (Context context, ArrayList<DataModel> arrayList,RecylerViewUpdateInterface recylerViewUpdateInterface) {
        this.context = context;
        this.arrayList = arrayList;
        this.recylerViewUpdateInterface=recylerViewUpdateInterface;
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
        View view= LayoutInflater.from(context).inflate(R.layout.data_row1,parent,false);
        MyViewHolder myViewHolder=new MyViewHolder(view,recylerViewUpdateInterface);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        //holder.bindView(arrayList.get(position));
        holder.srText.setText(arrayList.get(position).fsr);
        holder.nameText.setText(arrayList.get(position).fname);
        holder.statusText.setText(arrayList.get(position).ftype);
       holder.yearText.setText(arrayList.get(position).fyear);
       // holder.yearText.setText(arrayList.get(position).fx);
        boolean mycheckebox=arrayList.get(position).fcheck.equals("1");
        if (mycheckebox)
        {
            holder.checkBox.setChecked(true);
        }else
        {
            holder.checkBox.setChecked(false);
        }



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
       CheckBox checkBox;


        private TextView srText,nameText,statusText,yearText;
        private CardView mycardview;
        public MyViewHolder(@NonNull View itemView,RecylerViewUpdateInterface recylerViewUpdateInterface) {
            super(itemView);

            srText=(TextView)itemView.findViewById(R.id.fsr_row1);
            nameText=(TextView)itemView.findViewById(R.id.fname_row1);
            statusText=(TextView)itemView.findViewById(R.id.fstatus_row1);
            yearText=(TextView)itemView.findViewById(R.id.fyear_row1);
            mycardview=(CardView) itemView.findViewById(R.id.mycardview1);
           checkBox=(CheckBox) itemView.findViewById(R.id.checkbox1);
           checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
               @Override
               public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                   if(compoundButton.isChecked()){
                       String mycheck="1";
                       int pos=getAdapterPosition();
                       recylerViewUpdateInterface.OnItemClickupdate(pos,mycheck);
                   }else
                   {
                       String mycheck="0";
                       int pos=getAdapterPosition();
                       recylerViewUpdateInterface.OnItemClickupdate(pos,mycheck);

                   }

               }
           });


        }


    }

}

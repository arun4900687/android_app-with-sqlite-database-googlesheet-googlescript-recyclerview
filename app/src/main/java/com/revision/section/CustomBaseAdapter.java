package com.revision.section;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;

public class CustomBaseAdapter extends BaseAdapter {
    Context context;
    String []listfile;
    String []listcaralcr;
    String []listsrno;
    String []liststatus;
    LayoutInflater inflater;

    public CustomBaseAdapter(Context ctx,String[]files ,String[]caralcrs,String[]srnos,String[]statuss){
        this.context=ctx;
        this.listfile=files;
        this.listcaralcr=caralcrs;
        this.listsrno=srnos;
        this.liststatus=statuss;
        inflater=LayoutInflater.from(ctx);
    }

    @Override
    public int getCount() {
        return listfile.length;
    }

    @Override
    public Object getItem(int i) {
        return null;
    }

    @Override
    public long getItemId(int i) {
        return 0;
    }
TextView Fname,Caranotice,Srno,Status;
    Button btn;
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        convertView=inflater.inflate(R.layout.activity_custum_list_view,null);
         Fname=(TextView)convertView.findViewById(R.id.filename);
         Caranotice= (TextView)convertView.findViewById(R.id.caranotice);
         Srno= (TextView)convertView.findViewById(R.id.srno);
         Status= (TextView)convertView.findViewById(R.id.status);
         btn=(Button) convertView.findViewById(R.id.addbutton);
        Fname.setText(listfile[position]);
        Caranotice.setText(listcaralcr[position]);
        Srno.setText(listsrno[position]);
        Status.setText(liststatus[position]);
        return convertView;



    }
}

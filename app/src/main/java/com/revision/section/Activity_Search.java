package com.revision.section;



import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class Activity_Search extends AppCompatActivity implements RecyclerVIewInterface {

 //  public ArrayList<DataModel> arrayList; //arrayList=MainActivity.arrayList;
//FetchJsonData fetchJsonData=new FetchJsonData(this);
//    public ArrayList<DataModel> temp=FetchJsonData.arrayListfetch;
 ArrayList<DataModel> arrayLisrecycler=new ArrayList<>();
    ArrayList<DataModel> arrayListRegular=new ArrayList<>();
    ArrayList<DataModel> arrayListDefective=new ArrayList<>();
//    public static ArrayList<DataModel> arrayListfinal=new ArrayList<>();
    EditText editText;
    RecyclerView recyclerView;



    Button btnRegular,btnDefective;
    int btncheck=3;
    mySqldbhelper dbhelper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search);
       // fetchJsonData.loadJson();
        editText=(EditText)findViewById(R.id.editTextText);
        btnRegular=(Button)findViewById(R.id.btnRegular);
        btnDefective=(Button)findViewById(R.id.btnDefective);
        dbhelper=new mySqldbhelper(this);
        recyclerView=(RecyclerView)findViewById(R.id.myrecycler);
        recyclerView.setLayoutManager( new LinearLayoutManager(this));
        try{
           DataAdapter  dataAdapter=new DataAdapter(this,arrayLisrecycler,this);
            recyclerView.setAdapter(dataAdapter);

        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }

        //dataAdapter=new DataAdapter(getContext(),arrayLisrecycler,this);
        //recyclerView.setAdapter(dataAdapter);

        //Toast.makeText(getContext(),dataAdapter.getItemCount(), Toast.LENGTH_SHORT).show();
editText.setOnKeyListener(new View.OnKeyListener() {
    @Override
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if(keyEvent.getAction()==KeyEvent.ACTION_DOWN)
        {
            if(i==KeyEvent.KEYCODE_SPACE)
            {
      editText.getText().clear();
      return true;
            }
        }
        return false;
    }
});



        editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {


            }
            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                btncheck=3;
                int pos = editText.getText().length();
                editText.setSelection(pos);
                try {


                    if (editText.getText().length() == 7) {
                        arrayLisrecycler.clear();
                        arrayListDefective.clear();
                        arrayListRegular.clear();

                        Date mydate=new Date();
                        SimpleDateFormat sdf=new SimpleDateFormat("DD.MMY.YYY HH:MM:SS", Locale.getDefault());
                        String currentDate= sdf.format(mydate);
                        String remark= Build.MODEL;


                        dbhelper.insertdatatemp("N/A",editText.getText().toString(),"N/A","N/A","N/A","N/A","N/A","N/A",currentDate,currentDate,remark);
                        //FetchJsonData.arrayListfetch.clear();
                       // mySqldbhelper.myarraymain.clear();

/*
                        Handler handler=new Handler();
                        Runnable runnable=new Runnable() {
                            @Override
                            public void run() {
                                //data fetch




                                String url=Web_URL+"?&action=fetchdata&filename="+editText.getText();
                                JsonObjectRequest jsonObjectRequest=new JsonObjectRequest(Request.Method.GET, url, null, new Response.Listener<JSONObject>() {
                                    @Override
                                    public void onResponse(JSONObject response) {
                                        try {

                                            JSONArray jsonArray = null;
                                            try {
                                                jsonArray = response.getJSONArray("items");
                                            } catch (JSONException e) {
                                                throw new RuntimeException(e);
                                            }
                                            Log.d("Click","my cursur 2-Allay Length"+getString(jsonArray.length()));
                                            for(int i=0;i<jsonArray.length();i++)
                                            {
                                                JSONObject jsonObject=jsonArray.getJSONObject(i);

                                                String Fsr=jsonObject.getString("Fsr");
                                                String Fname=jsonObject.getString("Fname");
                                                String Ftype=jsonObject.getString("Ftype");
                                                String Fyear=jsonObject.getString("Fyear");
                                                String Fcolor=jsonObject.getString("Fcolor");
                                                String Fx=jsonObject.getString("Fx");
                                                String Fy=jsonObject.getString("Fy");
                                                String Fcheck="abc";

                                                //DataModel dataModel=new DataModel(Fsr,Fname,Ftype,Fyear,Fcolor,Fx,Fy,Fcheck);
                                                //arrayList.add(dataModel);

                                            }
                                            Log.d("Click","Total Data = "+getString(jsonArray.length()));
                                            Log.d("Click","my cursur 3");
                                        }catch (JSONException e)
                                        {
                                            Log.d("Click",e.getMessage());
                                            //e.printStackTrace();
                                            //  Toast.makeText(MainActivity.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                                            //msg(e.getMessage());
                                        }
                                    }
                                },new Response.ErrorListener(){
                                    @Override
                                    public void onErrorResponse(VolleyError error) {
                                        Log.d("Click",error.toString());
                                        //Toast.makeText(MainActivity.this, error.getMessage(), Toast.LENGTH_SHORT).show();
                                        //msg(error.getMessage());
                                    }

                                });

                                RequestQueue queue= Volley.newRequestQueue(Activity_Search.this);
                                queue.add(jsonObjectRequest);




                                //getData();
                                Log.d("Click","run function downloading....");
                                synchronized (this){
                                    try {
                                        wait(30000);
                                    } catch (InterruptedException e) {

                                        e.printStackTrace();
                                    }

                                }
                                handler.post(new Runnable() {
                                    @Override
                                    public void run() {
                                        //Toast.makeText(MainActivity.this,"30 second Downloading Done",Toast.LENGTH_SHORT).show();

                                        Log.d("Click","after 1 minuse");
                                    }
                                });
                                handler.postDelayed(new Runnable() {
                                    @Override
                                    public void run() {
                                        //  Toast.makeText(MainActivity.this,"Messege after 10 sec Downloading ",Toast.LENGTH_SHORT).show();
                                        Log.d("Click","Messege after 10 sec Downloading ");
                                    }
                                },10000);
                                Log.d("Click","Downloading Done");

                            }
                        };
                        Log.d("Click","Main Class");
                        Thread thread=new Thread(runnable);
                        thread.start();
                     */


                        //---------------------------------------------------------------------
                        /*
                        for (int x = 0; x < arrayList.size(); x++) {

                            if (arrayList.get(x).fname.contains(editText.getText())) {
                                arrayLisrecycler.add(arrayList.get(x));
                            }
                        }
                        */
                        //----------------------------------------
/*
                        fetchJsonData.searchJson(editText.getText().toString());
                      for(int l=0; l<FetchJsonData.arrayListfetch.size();l++)
                      {
                          arrayLisrecycler.add(FetchJsonData.arrayListfetch.get(l));
                      }
                      */
                      //.................................................
                        arrayLisrecycler = dbhelper.fetchDatamain(editText.getText().toString());
                        //arrayLisrecycler=mySqldbhelper.myarraymain;
                        ontxtchange();

                        //dataAdapter=new DataAdapter(getContext(),arrayLisrecycler,this);
                        //recyclerView.setAdapter(dataAdapter);

                    }
                }catch (Exception e)
                {
                    Toast.makeText(Activity_Search.this,e.getMessage(), Toast.LENGTH_SHORT).show();
                }


            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if(editText.hasFocus())
                {
                    try {
                        int pos = editText.getText().length();
                        editText.setSelection(pos);
                    }catch(Exception e)
                    {
                        Toast.makeText(Activity_Search.this,e.getMessage(), Toast.LENGTH_SHORT).show();
                    }

                }
            }

        });
        btnRegular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                btncheck=1;
                onbtnclick();
                //arrayLisrecycler.clear();
                //arrayLisrecycler.addAll(arrayListRegular);


            }
        });
        btnDefective.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                btncheck=0;
                onbtnclick();
                // arrayLisrecycler.clear();
                //arrayLisrecycler.addAll(arrayListDefective);
                //DataAdapter dataAdapter=new DataAdapter(getContext(),arrayListDefective,this);
                //recyclerView.setAdapter(dataAdapter);

            }
        });






    }

    private void ontxtchange()
    {
        try{
            DataAdapter dataAdapter=new DataAdapter(this,arrayLisrecycler,this);
            recyclerView.setAdapter(dataAdapter);

        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }


    }
    private void onbtnclick() {
        arrayListRegular.clear();
        arrayListDefective.clear();
        try {


            for (int x = 0; x < arrayLisrecycler.size(); x++) {

                if (arrayLisrecycler.get(x).fname.contains("D" + editText.getText()) || arrayLisrecycler.get(x).fname.contains("d" + editText.getText())) {
                    if (btncheck == 0) {
                        arrayListDefective.add(arrayLisrecycler.get(x));
                    }

                } else {
                    if (btncheck == 1) {
                        arrayListRegular.add(arrayLisrecycler.get(x));
                    }


                }
            }
            if (btncheck == 0) {

               DataAdapter dataAdapter = new DataAdapter(this, arrayListDefective, this);

                recyclerView.setAdapter(dataAdapter);


            } else if (btncheck == 1) {
               DataAdapter dataAdapter = new DataAdapter(this, arrayListRegular, this);
                //dataAdapterupdate=new DataAdapterUpdate(this,arrayListRegular,this);
                recyclerView.setAdapter(dataAdapter);

            }


        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }


    }
    @Override
    public void OnItemClick(int position) {

        try {
            mySqldbhelper dbhelper=new mySqldbhelper(this);
            Date myDate=new Date();
            SimpleDateFormat sdf=new SimpleDateFormat("DD.MMY.YYY HH:MM:SS", Locale.getDefault());
            String currentdate= sdf.format(myDate);
            String remark= Build.MODEL;
            String mycheck1="1";
            //dbhelper.myfunction();

            if(arrayListDefective.size()!=0  && btncheck==0) {
              //arrayListfinal.add(arrayListDefective.get(position));

                Boolean checkdatainsert = dbhelper.insertdata(arrayListDefective.get(position).fsr,arrayListDefective.get(position).fname,arrayListDefective.get(position).ftype,arrayListDefective.get(position).fyear,arrayListDefective.get(position).fcolor,Integer.parseInt(arrayListDefective.get(position).fx),Integer.parseInt(arrayListDefective.get(position).fy),mycheck1,currentdate,currentdate,remark);
                     if(checkdatainsert==true) {
                    Toast.makeText(this, "Data Added Successfully", Toast.LENGTH_SHORT).show();
                }
                else {
                    Toast.makeText(this, "Data Not Added", Toast.LENGTH_SHORT).show();
                }
            }
            else if(arrayListRegular.size()!=0 && btncheck==1)
            {
                //arrayListfinal.add(arrayListRegular.get(position));
                Boolean checkdatainsert = dbhelper.insertdata(arrayListRegular.get(position).fsr,arrayListRegular.get(position).fname,arrayListRegular.get(position).ftype,arrayListRegular.get(position).fyear,arrayListRegular.get(position).fcolor,Integer.parseInt(arrayListRegular.get(position).fx),Integer.parseInt(arrayListRegular.get(position).fy),mycheck1,currentdate,currentdate,remark);
                if(checkdatainsert.equals(true)) {
                    Toast.makeText(this, "Data Added Successfully", Toast.LENGTH_SHORT).show();
                }
                else {
                    Toast.makeText(this, "Data Not Added", Toast.LENGTH_SHORT).show();
                }
            }
            else if(arrayLisrecycler.size()!=0 && btncheck==3)
            {
                 //arrayListfinal.add(arrayLisrecycler.get(position));
                Boolean checkdatainsert = dbhelper.insertdata(arrayLisrecycler.get(position).fsr,arrayLisrecycler.get(position).fname,arrayLisrecycler.get(position).ftype,arrayLisrecycler.get(position).fyear,arrayLisrecycler.get(position).fcolor,Integer.parseInt(arrayLisrecycler.get(position).fx),Integer.parseInt(arrayLisrecycler.get(position).fy),mycheck1,currentdate,currentdate,remark);
                if(checkdatainsert==true) {
                    Toast.makeText(this, "Data Added Successfully", Toast.LENGTH_SHORT).show();
                }
                else {
                    Toast.makeText(this, "Data Not Added", Toast.LENGTH_SHORT).show();
                }
            }


        }
        catch (Exception e)
        {
            Toast.makeText(this,e.getMessage(), Toast.LENGTH_SHORT).show();
        }

        // Toast.makeText(getContext(),String.valueOf(arrayListfinal.size()), Toast.LENGTH_SHORT).show();
        //Toast.makeText(getContext(),"good", Toast.LENGTH_SHORT).show();


    }

}

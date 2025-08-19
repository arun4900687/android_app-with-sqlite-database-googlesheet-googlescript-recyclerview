package com.revision.section;

import static androidx.constraintlayout.widget.ConstraintSet.VISIBLE;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity implements LiveRowInterface,FetchgsLastRowInterface {
Toolbar toolbar;
int b=0;

    int noticerow,affirow,tcrrow,btcrrow,medirow;
    int noticegsrow=0,affigsrow=0,tcrgsrow=0,btcrgsrow=0,medigsrow=0;
    List<String> Lrow;
    Intent int_Search,int_Update,int_UpdateData;
Button btnupload,btnrefresh;
EditText editText,editTexttype,editTextyear,editTextcol,editTextendrow,editTextfsr;
    ProgressBar horizontalPB,cercularPB;
    TextView txtvNotice,txtvaffi,txtvtcr,txtvmedi;
    private DataAdapter dataAdapter;
FetchgsLastRow fetchgsLastRow;
    String Web_URL="https://script.google.com/macros/s/AKfycbwqH5Cu1UNGvZ2jU48CVnr_a0_b6ch90SFmMpEZNtY8mZTdIAR5OMiJbofCVPpunIVm/exec";

FetchgsDataMed fetchgsDataMed;
FetchgsDataAff fetchgsDataAff;
FetchgsDataNotice fetchgsDataNotice;
FetchgsdataTcr fetchgsdataTcr;
    mySqldbhelper dbhelper;
    ArrayList<DataModel> myarrayList=new ArrayList<>();
     @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

         btnupload=(Button)findViewById(R.id.btnUpload);
        horizontalPB=(ProgressBar)findViewById(R.id.horizontalProgrssbar);
        cercularPB=(ProgressBar)findViewById(R.id.cercularProgrssbar);
        txtvNotice=(TextView)findViewById(R.id.txtViewNotice);
         txtvaffi=(TextView)findViewById(R.id.txtViewAffi);
         txtvtcr=(TextView)findViewById(R.id.txtViewTcr);
         txtvmedi=(TextView)findViewById(R.id.txtViewMedi);
       int_Search = new Intent(this, Activity_Search.class);
       int_Update = new Intent(this, Activity_Update.class);
       fetchgsLastRow=new FetchgsLastRow(this,this);
         int_UpdateData = new Intent(this, Activity_UpdateData.class);
        editText=(EditText)findViewById(R.id.editTextTexturl);
        editTextendrow=(EditText)findViewById(R.id.editTextrowend);
         editTextcol=(EditText)findViewById(R.id.editTextcol);
         editTexttype=(EditText)findViewById(R.id.editTexttype);
         editTextyear=(EditText)findViewById(R.id.editTextyear);
         editTextfsr=(EditText)findViewById(R.id.editTextfsr);
        btnrefresh=(Button)findViewById(R.id.btnRefresh);
         dbhelper=new mySqldbhelper(this);

         fetchgsDataAff=new FetchgsDataAff(this);
         fetchgsdataTcr=new FetchgsdataTcr(this);
         fetchgsDataNotice=new FetchgsDataNotice(this);
         fetchgsDataMed=new FetchgsDataMed(this);

         btnrefresh.setOnClickListener(new View.OnClickListener() {
    @Override

    public void onClick(View view) {

 noticerow=dbhelper.maxrow(2);
 affirow=dbhelper.maxrow(4);
 tcrrow=dbhelper.maxrow(6);
 btcrrow=12;//dbhelper.maxrow(38);
 medirow=dbhelper.maxrow(38);
        txtvNotice.setText("Downloading (0)"+String.valueOf(noticerow));
        txtvaffi.setText("Downloading (0)"+String.valueOf(affirow));
        txtvtcr.setText("Downloading (0)"+String.valueOf(tcrrow));
        txtvmedi.setText("Downloading (0)"+String.valueOf(medirow));
fetchgsLastRow.fetchrow(noticerow,affirow,tcrrow,btcrrow,medirow,Web_URL);

        //dbhelper.myfunctiondroptabletemp();

        /*
        txtProgrss.setText("Downloading...");
        btnupload.setEnabled(false);
        cercularPB.setVisibility(view.VISIBLE);
        rowend=Integer.parseInt(editTextendrow.getText().toString());
        fetchgsdataTCR();
                 */
//getLastRow();

    }
});

         btnupload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {





//lop= Integer.parseInt(editText.getText().toString());

                /*
NetworkUtil networkUtil=new NetworkUtil(MainActivity.this);

                if (networkUtil.isOnline())
                {
                    Log.d("mydegugmsg", "if condition");

                    Toast.makeText(MainActivity.this,"You are online!!!!",Toast.LENGTH_SHORT).show();

                } else {

                    Toast.makeText(MainActivity.this,"Check Internet Connection!!!!",Toast.LENGTH_SHORT).show();
                    Log.v("Home", "You are not online!!!!");
                }



*/
                //txtProgrss.setText("Downloading...");
                //textViewNotice.setText("Downloading...");
                btnupload.setEnabled(false);
                cercularPB.setVisibility(view.VISIBLE);


               //Integer endRow=Integer.parseInt(editTextendrow.getText().toString());
               //Integer startRow=Integer.parseInt(editText.getText().toString());
                //String col=editTextcol.getText().toString();
                //String type=editTexttype.getText().toString();
                //String year=editTextyear.getText().toString();

                Log.d("mydegugmsg", "Data Added   button function");

                Runnable runnablenotice = new Runnable() {
                    @Override
                    public void run() {
                   fetchgsDataNotice.getdataNotice(Web_URL,"1","Notice", "2025",noticegsrow,MainActivity.this);
                       // for(int i=0;i<100;i++)
                        Log.d("mydegugmsg", "Data Added   run arrysize="+myarrayList.size());
                    }
                };

               Thread threadnotice = new Thread(runnablenotice);
                //

                Runnable runnableaff = new Runnable() {
                    @Override
                    public void run() {

                        fetchgsDataAff.getdataAff(Web_URL,"3","Aff", "2025",affigsrow,MainActivity.this);
                        //for(int i=0;i<100;i++)
                        // Log.d("mydegugmsg", "Data Added   run arrysize="+myarrayList.size());
                    }
                };
                Log.d("mydegugmsg", "Data Added   main function");
                Thread threadaff = new Thread(runnableaff);

                Runnable runnabletcr = new Runnable() {
                    @Override
                    public void run() {

                        fetchgsdataTcr.getdataTcr(Web_URL,"5","TCR", "2025",tcrgsrow,MainActivity.this);
                        //for(int i=0;i<100;i++)
                        // Log.d("mydegugmsg", "Data Added   run arrysize="+myarrayList.size());
                    }
                };
                Log.d("mydegugmsg", "Data Added   main function");
                Thread threadtcr = new Thread(runnabletcr);

                Runnable runnablemed = new Runnable() {
                    @Override
                    public void run() {

                        fetchgsDataMed.getdataMed(Web_URL,"37","Med", "2025",medigsrow,MainActivity.this);
                        //for(int i=0;i<100;i++)
                        // Log.d("mydegugmsg", "Data Added   run arrysize="+myarrayList.size());
                    }
                };
                Log.d("mydegugmsg", "Data Added   main function");
                Thread threadmed = new Thread(runnablemed);

                if(noticegsrow!=0 && noticerow<noticegsrow )
                {threadnotice.start();
                     }
                    if(affigsrow!=0 && affirow<affigsrow)
                    {threadaff.start();
                         }
                        if(tcrgsrow!=0 && tcrrow<tcrgsrow)
                        {threadtcr.start();
                        }
                            if(medigsrow!=0 && medirow<medigsrow)
                            { threadmed.start();
                                 }





//savedata("0");
               //for(int i=0;i<=5;i++) {
                 //  Log.d("mydebugmsg", "Data Fname");


                 //int  L = 4;
                    //for (int k = 1; k < L; k++) {



                    /*
if(b==1){
    Log.d("mydegugmsg", "mydebugmsg inside json data fetch success b=1 ");
    break;}
else {
    if (i != L - 1) {
        try {

            Log.d("mydegugmsg", "mydebugmsg inside json data fetch exception b=0");
            Thread.sleep(i * 1500);
        } catch (InterruptedException e) {

            throw new RuntimeException(e);
        }
    }
    if (i >= L - 1) {
    }
}
                }*/

//-----------------------------------------------------------------
                //}

/*
                Handler handler = new Handler();
                Runnable runnable = new Runnable() {
                    @Override
                    public void run() {
                        //data fetch
                      //  loadJson();


                        //getData();
                        Log.d("Click", "run function downloading....");
                        synchronized (this) {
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
                                txtProgrss.setText("Downloading Completed");
                                cercularPB.setVisibility(view.INVISIBLE);
                                btnupload.setEnabled(true);
                                Log.d("Click", "post function ");
                            }
                        });
                        handler.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                //  Toast.makeText(MainActivity.this,"Messege after 10 sec Downloading ",Toast.LENGTH_SHORT).show();
                                Log.d("Click", "Messege after 10 sec Downloading ");
                            }
                        }, 10000);
                        Log.d("Click", "Downloading Done");

                    }
                };
                Log.d("Click", "Main Class");
                Thread thread = new Thread(runnable);
                thread.start();
                */
            }
});

     }


    public void getLastRow() {



            //String noticerow=String.valueOf( dbhelper.fetchlastrownotice());
        //Log.d("mydegugmsg", "Data respone  = " + noticerow);
  /*
        String affirow="";
        String tcrrow="";
        String medirow="";
            String url = Web_URL + "?&action=fetchlastrow&noticerow=" + noticerow+"&affirow="+affirow+"&tcrrow="+tcrrow+"&medirow="+medirow ;
            StringRequest stringRequest = new StringRequest(Request.Method.GET, url, new Response.Listener<String>() {
                @Override
                public void onResponse(String response) {
                    //      Toast.makeText(Activity_Update.this,response, Toast.LENGTH_SHORT).show();

                    Log.d("mydegugmsg", "Data respone  = " + response);


                }
            }, new Response.ErrorListener() {
                @Override
                public void onErrorResponse(VolleyError error) {
                    Toast.makeText(MainActivity.this, error.getMessage(), Toast.LENGTH_SHORT).show();
                    //Log.d("error",error.toString());
                }
            });
            RequestQueue queue = Volley.newRequestQueue(this);
            stringRequest.setRetryPolicy(new DefaultRetryPolicy(0, -1, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            queue.add(stringRequest);

*/
    }

            @Override
            public boolean onCreateOptionsMenu(Menu menu) {
                new MenuInflater(this).inflate(R.menu.option_menu, menu);
                return super.onCreateOptionsMenu(menu);
            }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemId=item.getItemId();
        if(itemId==R.id.opt_Check)
        {

            startActivity(int_Search);
        }else if(itemId==R.id.opt_Update){
            startActivity(int_Update);
        }
        else if(itemId==R.id.opt_UpdateData){
            startActivity(int_UpdateData);
        }else if(itemId==R.id.opt_Add) {

        }else/*back button itemId==R.id.home*/    {

        }
         return super.onOptionsItemSelected(item);
    }


    @Override
    public void myrowlive(int position,int rowend,String msg,String type) {
         if(type.equals("notice")) {

             if (msg.equals("done")) {
                 txtvNotice.setText("Downloading Completed (" + position + ")" +rowend );
                 btnupload.setEnabled(true);
                 cercularPB.setVisibility(View.INVISIBLE);
                 Log.d("mydegugmsg", "Downloading Completed Notice");

             } else if (msg.equals("error")) {
                 txtvNotice.setText("Error  (" +position  + ")" + rowend);
                 btnupload.setEnabled(true);
                 cercularPB.setVisibility(View.INVISIBLE);
                 Log.d("mydegugmsg", "error");
             } else {
                 txtvNotice.setText("Downloading... (" +position  + ")" +rowend );
                 Log.d("mydegugmsg", "Downloading Notice... (" + position + ")" +rowend );

             }
         } else if(type.equals("aff")){
             if (msg.equals("done")) {
                 txtvaffi.setText("Downloading Completed (" + position + ")" +rowend );
                 btnupload.setEnabled(true);
                 cercularPB.setVisibility(View.INVISIBLE);
                 Log.d("mydegugmsg", "Downloading Completed Notice");

             } else if (msg.equals("error")) {
                 txtvaffi.setText("Error  (" +  position+ ")" +rowend );
                 btnupload.setEnabled(true);
                 cercularPB.setVisibility(View.INVISIBLE);
                 Log.d("mydegugmsg", "error");
             } else {
                 txtvaffi.setText("Downloading... (" + position + ")" + rowend);
                 Log.d("mydegugmsg", "Downloading Notice... (" + position + ")" +rowend );

             }
         } else if(type.equals("med")){
             if (msg.equals("done")) {
             txtvmedi.setText("Downloading Completed (" + position + ")" +rowend );
             btnupload.setEnabled(true);
             cercularPB.setVisibility(View.INVISIBLE);
             Log.d("mydegugmsg", "Downloading Completed Notice");

         } else if (msg.equals("error")) {
             txtvmedi.setText("Error  (" +position  + ")" +rowend );
             btnupload.setEnabled(true);
             cercularPB.setVisibility(View.INVISIBLE);
             Log.d("mydegugmsg", "error");
         } else {
             txtvmedi.setText("Downloading... (" +position  + ")" + rowend);
             Log.d("mydegugmsg", "Downloading Notice... (" +position  + ")" + rowend);

         }
         } else if(type.equals("tcr"))
         { if (msg.equals("done")) {
             txtvtcr.setText("Downloading Completed (" + position + ")" + rowend);
             btnupload.setEnabled(true);
             cercularPB.setVisibility(View.INVISIBLE);
             Log.d("mydegugmsg", "Downloading Completed Notice");

         } else if (msg.equals("error")) {
             txtvtcr.setText("Error  (" + position + ")" + rowend);
             btnupload.setEnabled(true);
             cercularPB.setVisibility(View.INVISIBLE);
             Log.d("mydegugmsg", "error");
         } else {
             txtvtcr.setText("Downloading... (" + position + ")" +rowend );
             Log.d("mydegugmsg", "Downloading Notice... (" + position + ")" +rowend );

         }
         } else {


         }
    }

    @Override
    public void gslastrow(int notice, int aff, int tcr, int med, int tcrb3) {
        Log.d("mydegugmsg", "Row Fetch main" + String.valueOf(notice) + " " + String.valueOf(noticerow));
        noticegsrow=notice;
        affigsrow=aff;
        tcrgsrow=tcr;
        btcrgsrow=tcrb3;
                medigsrow=med;
        txtvNotice.setText("Downloading... (" + noticerow + ")" +String.valueOf(notice));
        txtvaffi.setText("Downloading... (" + affirow + ")" +String.valueOf(aff));
        txtvtcr.setText("Downloading... (" + tcrrow + ")" +String.valueOf(tcr));
        txtvmedi.setText("Downloading... (" + medirow + ")" +String.valueOf(med));

    }
}

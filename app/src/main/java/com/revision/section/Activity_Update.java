package com.revision.section;



import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.ArrayList;

public class Activity_Update extends AppCompatActivity implements RecylerViewUpdateInterface {
    RecyclerView updaterecyclerview;
    Button btnUpdate,btnClear;
    String Web_URL="https://script.google.com/macros/s/AKfycbwqH5Cu1UNGvZ2jU48CVnr_a0_b6ch90SFmMpEZNtY8mZTdIAR5OMiJbofCVPpunIVm/exec";
    int ipos=0;
int del;
    ArrayList<DataModel> arrUpdaterecycler=new ArrayList<>();
    ArrayList<DataModel> arrUpload=new ArrayList<>();
    mySqldbhelper dbhelper=new mySqldbhelper(this);
ProgressBar HProgressBarUpdate;

    //public ArrayList<DataModel> arrayListfinal=HomeFragment.arrayListfinal;
    String sum;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update);
del=0;
        btnUpdate=(Button)findViewById(R.id.btnUpdate);
        btnClear=(Button)findViewById(R.id.btnClear);
       updaterecyclerview=(RecyclerView)findViewById(R.id.myrecyclerupdate);
        updaterecyclerview.setLayoutManager( new LinearLayoutManager(this));

        // Toast.makeText(getContext(),String.valueOf(arrayListfinal.size()), Toast.LENGTH_SHORT).show();

        HProgressBarUpdate=(ProgressBar) findViewById(R.id.horizontalProgrssbarUpdate);
//HProgressBarUpdate.getProgressDrawable().setColorFilter(Color.GREEN, PorterDuff.Mode.SRC_IN);
        try {
            arrUpdaterecycler.clear();
            arrUpdaterecycler=dbhelper.fetchData();
            if(!arrUpdaterecycler.isEmpty()) {
             DataAdapterUpdate dataAdapterUpdate = new DataAdapterUpdate(this, arrUpdaterecycler, this);
             updaterecyclerview.setAdapter(dataAdapterUpdate);
            }

        }catch (Exception e){
            Toast.makeText(this,e.getMessage(), Toast.LENGTH_SHORT).show();
        }



/*
        for (int i=0;i<arrUpdate.size();i++){
            String Sr=arrUpdate.get(i).col_Sr;
            String Name=arrUpdate.get(i).col_Name;
            String Type=arrUpdate.get(i).col_Type;
            String Year=arrUpdate.get(i).col_Year;
            String Color=arrUpdate.get(i).col_Color;
            String X=arrUpdate.get(i).col_x;
            String Y=arrUpdate.get(i).col_y;
            String ID=arrUpdate.get(i).col_Id;
            String myDate=arrUpdate.get(i).col_Date;
            String Remark=arrUpdate.get(i).col_Remark;
            sum=Sr+ Name+ Type+Year+Color+X+ Y+ID+myDate+Remark;
            Toast.makeText(this,sum, Toast.LENGTH_SHORT).show();
        }
*/

        //updaterecyclerview.setAdapter(dataAdapterUpdate);








        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                arrUpload.clear();
                arrUpload=dbhelper.fetchDataupload();
                if(arrUpload.size()!=0) {
                  Toast.makeText(Activity_Update.this, "Wait... for Updated Message", Toast.LENGTH_LONG).show();
                  HProgressBarUpdate.setMax(arrUpload.size());
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        HProgressBarUpdate.setMin(0);
                    }

                    ipos=0;
                    updateData();
                }

            }
        });

        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                del++;
                if(del==4){
                    Toast.makeText(Activity_Update.this,"On Next Click Data Clear", Toast.LENGTH_SHORT).show();
                }
                if(del==6){
                    Toast.makeText(Activity_Update.this,"On Next Click Clear Temp Data", Toast.LENGTH_SHORT).show();
                }
                if(del==5) {

                   try {

                      // dbhelper.myfunctiondroptable();
                       dbhelper.inserttabletemp();
                       Toast.makeText(Activity_Update.this,"Data Clear", Toast.LENGTH_SHORT).show();


                       arrUpdaterecycler.clear();
                       DataAdapterUpdate dataAdapterUpdate = new DataAdapterUpdate(Activity_Update.this, arrUpdaterecycler,Activity_Update.this);
                        updaterecyclerview.setAdapter(dataAdapterUpdate);


                    }catch (Exception e){
                        Toast.makeText(Activity_Update.this,e.getMessage(), Toast.LENGTH_SHORT).show();
                    }

                }
                if(del==7)
                {
                    dbhelper.droptabletemp();
                    del=0;
                    Toast.makeText(Activity_Update.this,"Temp Data Clear", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }

    String X="0";
    String Y="0";
public void updateData() {

if(ipos < arrUpload.size()){
    X = arrUpload.get(ipos).fx;
    Y = arrUpload.get(ipos).fy;

    String url = Web_URL + "?&action=updatedata&x=" + X + "&y=" + Y;
    StringRequest stringRequest = new StringRequest(Request.Method.GET, url, new Response.Listener<String>() {
        @Override
        public void onResponse(String response) {
            //      Toast.makeText(Activity_Update.this,response, Toast.LENGTH_SHORT).show();
            //Log.d("error",response);
            int p=ipos+1;
            HProgressBarUpdate.setProgress(p);
            Toast.makeText(Activity_Update.this, "wait...uploaded- "+String.valueOf(p), Toast.LENGTH_LONG).show();

            Log.d("mydegugmsg", "Data respone  = " + response + " ipos=  " + String.valueOf(ipos));
            ipos++;
            dbhelper.onUpdateRed(Integer.parseInt(X),Integer.parseInt(Y));
            updateData();


        }
    }, new Response.ErrorListener() {
        @Override
        public void onErrorResponse(VolleyError error) {
            Toast.makeText(Activity_Update.this, error.getMessage(), Toast.LENGTH_SHORT).show();
            //Log.d("error",error.toString());
        }
    });
    RequestQueue queue = Volley.newRequestQueue(this);
    stringRequest.setRetryPolicy(new DefaultRetryPolicy(0, -1, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
    queue.add(stringRequest);




}
    if(ipos == arrUpload.size()){
        Toast.makeText(Activity_Update.this, "Data Uploaded Successfully", Toast.LENGTH_LONG).show();
    }

}
    @Override
    public void OnItemClickupdate(int pos, String mycheck) {
        try {

            dbhelper.onUpdate(mycheck,pos);
        }
        catch (Exception e)
        {
            Toast.makeText(this,e.getMessage(),Toast.LENGTH_SHORT).show();
        }

       // dbhelper.onUpdate(mycheck,pos);
    }








    /*
    // Method for creating a pdf file from text, saving it then opening it for display
    public void createandDisplayPdf(String text) {

        Document doc = new Document();

        try {
            String path = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Dir";

            File dir = new File(path);
            if(!dir.exists())
                dir.mkdirs();

            File file = new File(dir, "newFile.pdf");
            FileOutputStream fOut = new FileOutputStream(file);

            PdfWriter.getInstance(doc, fOut);

            //open the document
            doc.open();

            Paragraph p1 = new Paragraph(text);
            Font paraFont= new Font(Font.COURIER);
            p1.setAlignment(Paragraph.ALIGN_CENTER);
            p1.setFont(paraFont);

            //add paragraph to document
            doc.add(p1);

        } catch (DocumentException de) {
            Log.e("PDFCreator", "DocumentException:" + de);
        } catch (IOException e) {
            Log.e("PDFCreator", "ioException:" + e);
        }
        finally {
            doc.close();
        }

        viewPdf("newFile.pdf", "Dir");
    }

    // Method for opening a pdf file
    private void viewPdf(String file, String directory) {

        File pdfFile = new File(Environment.getExternalStorageDirectory() + "/" + directory + "/" + file);
        Uri path = Uri.fromFile(pdfFile);

        // Setting the intent for pdf reader
        Intent pdfIntent = new Intent(Intent.ACTION_VIEW);
        pdfIntent.setDataAndType(path, "application/pdf");
        pdfIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

        try {
            startActivity(pdfIntent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(TableActivity.this, "No application has been found to open PDF files.", Toast.LENGTH_SHORT).show();
        }
    }

     */
}
package com.revision.section;

import android.content.Context;
import android.os.Build;
import android.util.Log;

import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;


public class FetchgsDataTcrB {
    LiveRowInterface liveRowInterface;
    private Context context;
    public FetchgsDataTcrB()
    {

    }
    public FetchgsDataTcrB(Context context) {
        this.context=context;
    }
    ArrayList<DataModel> myarrayList=new ArrayList<>();

    String url,col, type, year,Web_URL;
    public String myrow="0";
    public String msg="abc";
    Integer rowstart,rowend;
    mySqldbhelper dbhelper;
    public void getdataTcr( String Web_URL,String col,String type,String year,Integer rowend,LiveRowInterface liveRowInterface) {
        this.Web_URL=Web_URL;
        this.col=col;
        this.type=type;
        this.year=year;
        this.rowend=rowend;
        this.liveRowInterface=liveRowInterface;
        dbhelper=new mySqldbhelper(context);
  /*
        int mycol=Integer.parseInt(col);
        Integer max=dbhelper.maxrow((mycol+1));

        if(max.equals(0))
            this.rowstart=5;
        else
            this.rowstart=max;
*/
        this.rowstart=4;
        fetchdataTcr();

    }
    public void fetchdataTcr()
    {
        RequestQueue queue= Volley.newRequestQueue(context);
        Log.d("mydegugmsg", "within  fetchnotice");
        url=Web_URL+"?&action=fetchdatatcr&xrow="+rowstart+"&ycol="+col+"&type="+type+"&year="+year;
        //url=Web_URL+"?&action=fetchdata&xrow="+rowstart+"&ycol="+col+"&type="+type+"&year="+year;

        myarrayList.clear();
        JsonObjectRequest jsonObjectRequest=new JsonObjectRequest(Request.Method.GET, url, null, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {
                try {

                    JSONArray jsonArray=response.getJSONArray("items");
                    for(int i=0;i<jsonArray.length();i++) {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);

                        String Fsr = jsonObject.getString("Fsr");
                        String Fname = jsonObject.getString("Fname");
                        String Ftype = jsonObject.getString("Ftype");
                        String Fyear = jsonObject.getString("Fyear");
                        String Fcolor1 = jsonObject.getString("Fcolor");
                        String Fx = jsonObject.getString("Fx");
                        String Fy = jsonObject.getString("Fy");
                        String Fcheck="1";
                        String Fcolor=Fcolor1.substring(3,10);

                        DataModel dataModel=new DataModel(Fsr,Fname,Ftype,Fyear,Fcolor,Fx,Fy,Fcheck);
                        myarrayList.add(dataModel);

                        // Log.d("mydegugmsg", "Data= " + response.getString("Fname"));
                    }
                    if(rowstart<rowend) {

                        Date mydate=new Date();

                        SimpleDateFormat sdf=new SimpleDateFormat("dd.MM.yy", Locale.getDefault());
                        String currentDate= sdf.format(mydate);
                        String remark= Build.MODEL;
                        //String remark="N/A";
                        //int i=0;
                        for(int i=0;i<myarrayList.size();i++) {
                            /*
                            if(myarrayList.get(i).fsr.equals("N/A")){
                                srtcr=myarrayList.get(i).fname;
                            }
                            */
                            //Boolean checkdatainsert = dbhelper.insertdatamain(Fsr, Fname, Ftype, Fyear, Fcolor, Fx, Fy, mycheck1, currentdate, currentdate, remark);
                            // real  line open it
                            Boolean checkdatainsert=dbhelper.insertdatamain(myarrayList.get(i).fsr,myarrayList.get(i).fname,myarrayList.get(i).ftype,myarrayList.get(i).fyear,myarrayList.get(i).fcolor,Integer.parseInt(myarrayList.get(i).fx),Integer.parseInt(myarrayList.get(i).fy),myarrayList.get(i).fcheck, currentDate, currentDate, remark);
                            if (checkdatainsert.equals(true)) {

                                Log.d("mydegugmsg", "Data Added  = "+myarrayList.get(i).fsr+" "+myarrayList.get(i).fname+" "+myarrayList.get(i).fx);
                                //Log.d("mydegugmsg", "Data Added Successfully = "+myarrayList.get(i).fsr+" "+myarrayList.get(i).ftype);
                                rowstart=Integer.parseInt(myarrayList.get(i).fx);
                            } else {
                                Log.d("mydegugmsg", "Data Not Added");

                            }
                        }
                        liveRowInterface.myrowlive(rowstart,rowend,"abc","notice");
                        fetchdataTcr();

                    }
                    else
                    {
                        liveRowInterface.myrowlive(rowstart,rowend,"done","notice");


                    }


                }catch (Exception e)
                {

                    liveRowInterface.myrowlive(rowstart,rowend,"error","notice");
                    e.getStackTrace();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                liveRowInterface.myrowlive(rowstart,rowend,"error","notice");
            }
        });
        //jsonObjectRequest.setRetryPolicy(new DefaultRetryPolicy(3000,3,DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
        //jsonObjectRequest.setRetryPolicy(new DefaultRetryPolicy(3000,DefaultRetryPolicy.DEFAULT_MAX_RETRIES,DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
        jsonObjectRequest.setRetryPolicy(new DefaultRetryPolicy(0,-1,DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
        queue.add(jsonObjectRequest);

    }
}

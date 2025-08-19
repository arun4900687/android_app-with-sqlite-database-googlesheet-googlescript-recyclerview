package com.revision.section;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.Toast;

import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class FetchgsLastRow {
    FetchgsLastRowInterface fetchgsLastRowInterface;
    Context context;
     //String url,col, type, year;
    //String strrow="abc";
    public FetchgsLastRow()
    {}
    public FetchgsLastRow(Context context,FetchgsLastRowInterface fetchgsLastRowInterface)
    {
        this.context=context;
        this.fetchgsLastRowInterface=fetchgsLastRowInterface;
    }
    public void fetchrow(int noticerow,int affirow,int tcrrow,int btcrrow,int medirow,String Web_URL)
    {



        // Log.d("mydegugmsg", "within  fetchdata "+rowstart);

        Log.d("mydegugmsg", "within  fetchdata last row");
       String url=Web_URL+"?&action=fetchlastrow&noticerow="+noticerow+"&affirow="+affirow+"&tcrrow="+tcrrow+"&btcrrow="+btcrrow+"&medirow="+medirow;
        Log.d("mydegugmsg", "Row Fetch"+url);
        //String url = Web_URL + "?&action=fetchlastrow;
        RequestQueue queue= Volley.newRequestQueue(context);
        StringRequest stringRequest = new StringRequest(Request.Method.GET, url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

String strrow=response;
if(strrow!="") {
    List<String> Lrow = List.of(strrow.split(","));
    int notice = Integer.parseInt(Lrow.get(0));
    int aff = Integer.parseInt(Lrow.get(1));
    int tcr = Integer.parseInt(Lrow.get(2));
    int med = Integer.parseInt(Lrow.get(3));
    int btc = 12;

    Log.d("mydegugmsg", "Row Fetch" + String.valueOf(notice) + " " + String.valueOf(med));
    fetchgsLastRowInterface.gslastrow(notice,aff,tcr,med,btc);
}
else
{
    fetchgsLastRowInterface.gslastrow(0,0,0,0,0);
}
           }

        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                //Log.d("error",error.toString());
            }
        });
        stringRequest.setRetryPolicy(new DefaultRetryPolicy(0,-1,DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
        queue.add(stringRequest);

    }
}

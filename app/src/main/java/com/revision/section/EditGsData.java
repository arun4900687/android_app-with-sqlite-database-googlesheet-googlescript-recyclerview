package com.revision.section;

import android.content.Context;
import android.util.Log;
import android.widget.Toast;

import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

public class EditGsData {

    Context context;
    EditMsgInteface editMsgInteface;
    public EditGsData(Context context) {
        this.context = context;

    }


    public void EditGsData()
    {}

    public void editdata(String Web_URL,String fsr,String fname,int X,int Y)
    {
        /*
        mySqldbhelper dbhelper=new mySqldbhelper(context);
        String url = Web_URL + "?&action=edit&x=" + X + "&y=" + Y+ "&fsr=" + fsr+ "&fname=" + fname;
        StringRequest stringRequest = new StringRequest(Request.Method.GET, url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                String ms=response;
                //      Toast.makeText(Activity_Update.this,response, Toast.LENGTH_SHORT).show();
                //Log.d("error",response);
                if(response.equals("edit")) {
                    //dbhelper.UpdateRowData(fsr,fname,X,Y);
editMsgInteface.Msg("done");
                    Log.d("mydegugmsg", "Data Edited Success "+response);
                }
                Log.d("mydegugmsg", "Data Edited Success out of responce "+response);
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

                //Log.d("error",error.toString());
            }
        });
        RequestQueue queue = Volley.newRequestQueue(context);
        stringRequest.setRetryPolicy(new DefaultRetryPolicy(0, -1, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
        queue.add(stringRequest);

*/
    }
}

package com.revision.section;

import android.content.Context;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class FetchJsonData {
    public static ArrayList<DataModel> arrayListfetch=new ArrayList<DataModel>();
private Context context;
String json;
    public FetchJsonData() {

    }

    public FetchJsonData(Context context) {
        this.context=context;
    }

    public void loadJson() {
        try {

            InputStream inputStream = context.getAssets().open("echo.json");
            int size = inputStream.available();
            byte[] buffer = new byte[size];
            inputStream.read(buffer);
            inputStream.close();
            //String json;
            int max;
            json = new String(buffer, StandardCharsets.UTF_8);
        } catch (Exception e) {
            Log.d("Click", "Load Error " + e.getMessage());
        }
        }
        public void searchJson(String str)
        {
            try {
            //JSONArray jsonArray=new JSONArray(json);
            JSONObject obj = new JSONObject(json);
            //max=jsonArray.length();


            JSONArray jsonArray = obj.getJSONArray("items");
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject jsonObject = jsonArray.getJSONObject(i);

                String Fsr = jsonObject.getString("Fsr");
                String Fname = jsonObject.getString("Fname");
                String Ftype = jsonObject.getString("Ftype");
                String Fyear = jsonObject.getString("Fyear");
                String Fcolor = jsonObject.getString("Fcolor");
                String Fx = jsonObject.getString("Fx");
                String Fy = jsonObject.getString("Fy");
                String Fcheck = "abc";
                Log.d("Click", "Data= " + Fsr + " " + Fname + " " + Ftype + " " + Fyear);
                //boolean bmatch = Fyear.equals("2025");
                boolean bmatch = Fname.contains(str);
                if (bmatch) {
                    DataModel dataModel = new DataModel(Fsr, Fname, Ftype, Fyear, Fcolor, Fx, Fy, Fcheck);
                    arrayListfetch.add(dataModel);
                }

            }
            Log.d("Click", "Array Size = " + arrayListfetch.size());
            } catch (Exception e) {
                Log.d("Click", "Load Error " + e.getMessage());
            }
        }


}


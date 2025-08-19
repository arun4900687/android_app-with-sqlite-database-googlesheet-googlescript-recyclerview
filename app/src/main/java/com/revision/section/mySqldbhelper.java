package com.revision.section;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class mySqldbhelper extends SQLiteOpenHelper {


    private  static final  String DB_Name="crlrDB.db";
    private  static final  int DB_Version=1;
    private static final   String DB_TableName="crlrTable";
    private static final   String DB_TableNameTemp="crlrTableTemp";
    private static final   String DB_TableNamemain="crlrTableMain";
    private  static final String col_Id="myId";
    private  static final String col_Sr="Sr";
    private  static final String col_Name="Name";
    private  static final   String col_Type="Type";
    private  static final   String col_Year="Year";
    private  static final   String col_Coloor="Coloor";
    private  static final   String col_x="X";
    private  static final   String col_y="Y";
    private  static final   String col_Check="myCheck";
    private  static final   String col_fdate="firstDate";
    private  static final   String col_ndate="newDate";
    private  static final   String col_remark="remark";
    public static ArrayList<DataModel> myarraymain=new ArrayList<DataModel>();

    public mySqldbhelper(Context context) {
        super(context, DB_Name, null, DB_Version);

    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        //db.execSQL("create table if not exists "+DB_TableName+

        db.execSQL("create table "+DB_TableName+
                "("
                +col_Id+ " INTEGER NOT NULL PRIMARY KEY, "+
                col_Sr+ " TEXT, "+
                col_Name+ " TEXT, "+
                col_Type+ " TEXT, "+
                col_Year+ " TEXT, "+
                col_Coloor+ " TEXT, "+
                col_x+ " INTEGER, "+
                col_y+ " INTEGER, "+
                col_Check+ " TEXT, "+
                col_fdate+ " TEXT, "+
                col_ndate+ " TEXT, "+
                col_remark + " TEXT "+

                ")");


    }
    public void onCreatemain(SQLiteDatabase db) {

        //db.execSQL("create table if not exists "+DB_TableName+

        db.execSQL("create table "+DB_TableNamemain+
                "("
                +col_Id+ " INTEGER NOT NULL PRIMARY KEY, "+
                col_Sr+ " TEXT, "+
                col_Name+ " TEXT, "+
                col_Type+ " TEXT, "+
                col_Year+ " TEXT, "+
                col_Coloor+ " TEXT, "+
                col_x+ " INTEGER, "+
                col_y+ " INTEGER, "+
                col_Check+ " TEXT, "+
                col_fdate+ " TEXT, "+
                col_ndate+ " TEXT, "+
                col_remark + " TEXT "+
                ")");

    }
       public void onCreateTemp(SQLiteDatabase db) {

        //db.execSQL("create table if not exists "+DB_TableName+

        db.execSQL("create table "+DB_TableNameTemp+
                "("
                +col_Id+ " INTEGER NOT NULL PRIMARY KEY, "+
                col_Sr+ " TEXT, "+
                col_Name+ " TEXT, "+
                col_Type+ " TEXT, "+
                col_Year+ " TEXT, "+
                col_Coloor+ " TEXT, "+
                col_x+ " INTEGER, "+
                col_y+ " INTEGER, "+
                col_Check+ " TEXT, "+
                col_fdate+ " TEXT, "+
                col_ndate+ " TEXT, "+
                col_remark + " TEXT "+

                ")");


    }

    public void onUpdate(String checkvalue,Integer POS) {
int pos=POS+1;
        //db.execSQL("create table if not exists "+DB_TableName+
        SQLiteDatabase db=this.getWritableDatabase();
        db.execSQL(" UPDATE " +DB_TableName+ " SET "+col_Check+" = "+checkvalue+ " WHERE "+col_Id+" = "+pos);
        db.close();
        /*
        ContentValues cv=new ContentValues();
        cv.put(col_Check,mycheck);
        long result=db.update(DB_TableName,cv,col_Id+" = "+pos,null);

        db.close();

        if(result==-1){
            return false;
        }else {
            return true;
        }*/
    }
    public void onUpdateRed(Integer x,Integer y) {

        //db.execSQL("create table if not exists "+DB_TableName+
        String col="#FF0000";
        SQLiteDatabase db=this.getWritableDatabase();
        db.execSQL(" UPDATE " +DB_TableNamemain+ " SET "+col_Coloor+" ='#FF0000' WHERE "+col_x+" = "+x+" AND "+col_y+" = "+y);

        db.close();
/*
        ContentValues cv=new ContentValues();
        cv.put(col_Color,col);
        //long result=db.update(DB_TableName,cv,col_Id+" = "+pos,null);
        db.update(DB_TableNamemain,cv,col_x+" = "+x,null);

        db.close();

        if(result==-1){
            return false;
        }else {
            return true;
        }*/
    }
    public void UpdateRowData(String fsr,String fname, int x,int y) {

        //db.execSQL("create table if not exists "+DB_TableName+
       // String col="#FF0000";
        SQLiteDatabase db=this.getWritableDatabase();
       db.execSQL(" UPDATE " +DB_TableNamemain+ " SET "+col_Sr+" = '"+fsr+"' , "+col_Name+" = '"+fname+"' WHERE "+col_x+" = "+x+" AND "+col_y+" = "+y);
        //db.execSQL(" Delete from " +DB_TableNamemain+ " WHERE "+col_x+" = "+x+" AND "+col_y+" = "+y);

        db.close();
/*
        ContentValues cv=new ContentValues();
        cv.put(col_Color,col);
        //long result=db.update(DB_TableName,cv,col_Id+" = "+pos,null);
        db.update(DB_TableNamemain,cv,col_x+" = "+x,null);

        db.close();

        if(result==-1){
            return false;
        }else {
            return true;
        }*/
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int i, int i1) {
//db.execSQL("drop table if exists "+DB_TableName);
//onCreate(db);
    }
    public boolean insertdata(String Sr,String Name,String Type,String Year,String Coloor,Integer X,Integer Y, String myCheck1,String date1,String date2,String remark)
    {
        SQLiteDatabase db=this.getWritableDatabase();
        //  db.execSQL("drop table if exists "+DB_TableName);
       // onCreate(db);
        ContentValues values=new ContentValues();
        values.put(col_Sr,Sr);
        values.put(col_Name,Name);
        values.put(col_Type,Type);
        values.put(col_Year,Year);
        values.put(col_Coloor,Coloor);
        values.put(col_x,X);
        values.put(col_y,Y);
        values.put(col_Check,myCheck1);
        values.put(col_fdate,date1);
        values.put(col_ndate,date2);
        values.put(col_remark,remark);
       long result=  db.insert(DB_TableName,null,values);
        db.close();

      if(result==-1){
          return false;
      }else {
          return true;
      }
    }
    public boolean insertdatamain(String Sr,String Name,String Type,String Year,String Coloor,Integer X,Integer Y, String myCheck1,String date1,String date2,String remark)
    {
        SQLiteDatabase db=this.getWritableDatabase();
        //  db.execSQL("drop table if exists "+DB_TableName);
        // onCreate(db);
        ContentValues values=new ContentValues();
        values.put(col_Sr,Sr);
        values.put(col_Name,Name);
        values.put(col_Type,Type);
        values.put(col_Year,Year);
        values.put(col_Coloor,Coloor);
        values.put(col_x,X);
        values.put(col_y,Y);
        values.put(col_Check,myCheck1);
        values.put(col_fdate,date1);
        values.put(col_ndate,date2);
        values.put(col_remark,remark);
        long result=  db.insert(DB_TableNamemain,null,values);
        db.close();

        if(result==-1){
            return false;
        }else {
            return true;
        }
    }
    public boolean insertdatatemp(String Sr,String Name,String Type,String Year,String Coloor,String X,String Y, String myCheck1,String date1,String date2,String remark)
    {
        SQLiteDatabase db=this.getWritableDatabase();
        //  db.execSQL("drop table if exists "+DB_TableName);
        // onCreate(db);
        ContentValues values=new ContentValues();
        values.put(col_Sr,Sr);
        values.put(col_Name,Name);
        values.put(col_Type,Type);
        values.put(col_Year,Year);
        values.put(col_Coloor,Coloor);
        values.put(col_x,X);
        values.put(col_y,Y);
        values.put(col_Check,myCheck1);
        values.put(col_fdate,date1);
        values.put(col_ndate,date2);
        values.put(col_remark,remark);
        long result=  db.insert(DB_TableNameTemp,null,values);
        db.close();

        if(result==-1){
            return false;
        }else {
            return true;
        }
    }

    public void myfunctiondroptable()
    {
        SQLiteDatabase db=this.getReadableDatabase();
        db.execSQL("drop table if exists "+DB_TableName);
        onCreate(db);

    }


    public void deleteData()
    {
        SQLiteDatabase db=this.getReadableDatabase();
        db.execSQL("delete from crlrtablemain where year='2021' and Y='28'");
        db.execSQL("delete from crlrtablemain where year='2022' and Y='22'");


    }
    public int maxrow(int coly) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("Select max(" + col_x + ") from " + DB_TableNamemain + " where " + col_y +" = "+ coly, null);
        int maxValue = 0;
        if (cursor != null && cursor.moveToFirst()) {
            maxValue = cursor.getInt(0);
        }
        return maxValue;
    }


    public void droptabletemp()
    {
        SQLiteDatabase db=this.getReadableDatabase();
        db.execSQL("drop table if exists "+DB_TableNameTemp);
                onCreateTemp(db);

    }
    public void inserttabletemp()
    {
        SQLiteDatabase db=this.getReadableDatabase();
        try {
            db.execSQL("insert into " + DB_TableNameTemp + " select * from " + DB_TableName);
        }catch (Exception e)
        {
            e.getStackTrace();
        }
        myfunctiondroptable();

    }
    public Integer fetchlastrownotice()
    {
        SQLiteDatabase db=this.getReadableDatabase();
        //Cursor cursor = db.rawQuery("Select max("+col_x+") from " + DB_TableNamemain+" where "+col_y+"=2", null);
        //int maxValue=-1;
        //if(cursor!=null && cursor.moveToFirst())
        //{
         //   maxValue=cursor.getInt(0);
        //}
        db.rawQuery("Select max("+col_x+") from " + DB_TableNamemain+" where "+col_y+"=2", null);
        db.close();
        return 1; //maxValue;
    }
    public ArrayList<DataModel> fetchDataupload()
    {
        SQLiteDatabase db=this.getReadableDatabase();
         Cursor cursor = db.rawQuery("Select * from " + DB_TableName+" where "+col_Check+"=1", null);
       // Cursor cursor = db.rawQuery("Select * from " + DB_TableName, null);
        ArrayList<DataModel> myarrayUpdatecol = new ArrayList<>();
        myarrayUpdatecol.clear();
        if (cursor.getCount() != 0) {
            while (cursor.moveToNext()) {


                String fsr = cursor.getString(1);
                String fname = cursor.getString(2);
                String ftype = cursor.getString(3);
                String fyear = cursor.getString(4);
                String fcoloor = cursor.getString(5);
                String fx = cursor.getString(6);
                String fy = cursor.getString(7);
                String fcheck = cursor.getString(8);
                DataModel dmUpdate = new DataModel(fsr,fname,ftype,fyear,fcoloor,fx,fy,fcheck);
                myarrayUpdatecol.add(dmUpdate);

            }
        }
        db.close();
        return myarrayUpdatecol;





    }
    public ArrayList<DataModel> fetchData()
    {
         SQLiteDatabase db=this.getReadableDatabase();
        //     Cursor cursor = db.rawQuery("Select * from " + DB_TableName+" where "+col_Check+"=1", null);
        Cursor cursor = db.rawQuery("Select * from " + DB_TableName, null);
             ArrayList<DataModel> myarrayUpdate = new ArrayList<>();
             myarrayUpdate.clear();
             if (cursor.getCount() != 0) {
                 while (cursor.moveToNext()) {


                     String fsr = cursor.getString(1);
                     String fname = cursor.getString(2);
                     String ftype = cursor.getString(3);
                     String fyear = cursor.getString(4);
                     String fcoloor = cursor.getString(5);
                     String fx = cursor.getString(6);
                     String fy = cursor.getString(7);
                     String fcheck = cursor.getString(8);
                     DataModel dmUpdate = new DataModel(fsr,fname,ftype,fyear,fcoloor,fx,fy,fcheck);
                     myarrayUpdate.add(dmUpdate);

                 }
             }
             db.close();
             return myarrayUpdate;





    }
    public ArrayList<DataModel> fetchDatamain(String txt)
    {
        myarraymain.clear();
        SQLiteDatabase db=this.getReadableDatabase();
       Cursor cursor = db.rawQuery("Select * from " + DB_TableNamemain +" where "+col_Name+" LIKE '%"+txt+"%' order by Coloor DESC", null);
        //Cursor cursor = db.rawQuery("Select * from " + DB_TableNamemain, null);

        if (cursor.getCount() != 0) {
            while (cursor.moveToNext()) {


                String fsr = cursor.getString(1);
                String fname = cursor.getString(2);
                String ftype = cursor.getString(3);
                String fyear = cursor.getString(4);
                String fcoloor = cursor.getString(5);
                String fx = cursor.getString(6);
                String fy = cursor.getString(7);
                String fcheck = cursor.getString(8);
                DataModel dmUpdate = new DataModel(fsr,fname,ftype,fyear,fcoloor,fx,fy,fcheck);
                myarraymain.add(dmUpdate);

            }
        }
        db.close();
        return myarraymain;





    }

}

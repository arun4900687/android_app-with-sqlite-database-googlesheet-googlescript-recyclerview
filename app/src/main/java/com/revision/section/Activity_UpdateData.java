package com.revision.section;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Activity_UpdateData extends AppCompatActivity implements RecyclerViewEditInterface,EditMsgInteface {


Integer row=0,col=0;
    Button btnSearch,btnupdate,btnclear;
    EditText editTextsr,editTextfname,editTextSearch;
    mySqldbhelper dbhelper=new mySqldbhelper(this);
    RecyclerView recyclerView;
    EditGsData editGsData;
    ArrayList<DataModel> arrayLisrecyclerEdit=new ArrayList<>();
    String Web_URL="https://script.google.com/macros/s/AKfycbwqH5Cu1UNGvZ2jU48CVnr_a0_b6ch90SFmMpEZNtY8mZTdIAR5OMiJbofCVPpunIVm/exec";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update_data);

        btnclear=(Button) findViewById(R.id.btnclear);
        btnupdate=(Button) findViewById(R.id.btnUpdate);
        editTextsr=(EditText) findViewById(R.id.editTextfsr);
        editTextfname=(EditText) findViewById(R.id.editTextfname);
        editTextSearch=(EditText) findViewById(R.id.editTextSearch);
        recyclerView=(RecyclerView)findViewById(R.id.recyclerEdit);
        recyclerView.setLayoutManager( new LinearLayoutManager(this));
editGsData=new EditGsData(this);


        btnclear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                editTextsr.setText("");
                editTextfname.setText("");
                editTextSearch.setText("");

            }
        });
        btnupdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!editTextsr.getText().toString().equals("") && !editTextfname.getText().toString().equals("") && !row.equals(0) && !col.equals(0))
                {
                    String sr=editTextsr.getText().toString();
                            String name=editTextfname.getText().toString();
                    //dbhelper.UpdateRowData(editTextsr.getText().toString(), editTextfname.getText().toString(),Integer.parseInt( editTextrow.getText().toString()), Integer.parseInt(editTextcolumn.getText().toString()));
                    //editGsData.editdata(Web_URL,sr,name,row,col);
                    dbhelper.UpdateRowData(sr,name,row,col);
                Toast.makeText(Activity_UpdateData.this, "Row Updated", Toast.LENGTH_SHORT).show();
            }
        }
        });


        editTextSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (editTextSearch.getText().length() == 7) {
                    arrayLisrecyclerEdit = dbhelper.fetchDatamain(editTextSearch.getText().toString());
                    //arrayLisrecycler=mySqldbhelper.myarraymain;
                    ontxtchange();

                }
                }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });


    }
    private void ontxtchange()
    {
        try{
            DataAdapterEdit dataAdapterEdit=new DataAdapterEdit(this,arrayLisrecyclerEdit,this);
            recyclerView.setAdapter(dataAdapterEdit);

        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }


    }
    @Override
    public void OnItemClick(int position) {
        editTextfname.setText(arrayLisrecyclerEdit.get(position).fname);
        editTextsr.setText(arrayLisrecyclerEdit.get(position).fsr);
        row=Integer.parseInt(arrayLisrecyclerEdit.get(position).fx);
        col=Integer.parseInt(arrayLisrecyclerEdit.get(position).fy);
    }

    @Override
    public void Msg(String msg) {
        Toast.makeText(this,"Data Updated",Toast.LENGTH_SHORT).show();
    }
}
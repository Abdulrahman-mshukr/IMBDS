package com.example.IMBDS;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import java.util.ArrayList;

public class bloodBank extends AppCompatActivity {
    EditText txtPatientID;
    ListView listPatients;
    String hospitalID;
    Button btnSearch;
    bloodBankDataBase db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_blood_bank);

        db=new bloodBankDataBase(this);
        Intent n=getIntent();
        String recID=n.getStringExtra("rID");
        hospitalID=n.getStringExtra("h");

        listPatients=(ListView)findViewById(R.id.bloodBankList) ;
        txtPatientID=(EditText)findViewById(R.id.bloodBankTxtPatientID);
        btnSearch=(Button)findViewById(R.id.bloodBankBtn);
        loadBloodBank();
        btnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               loadPatientBloodBank();
            }
        });
    }
    private void loadBloodBank()
    {

            ArrayList<String> bloodBankList = new ArrayList<>();
            ArrayAdapter myAdapter;
            Cursor res = db.getData("SELECT patient.patientName,bloodBank.bloodType,sum(bloodBank.numberOfUnit) FROM patient,bloodBank,hospital WHERE bloodBank.patientID=patient.patientID AND bloodBank.hospitalID=hospital.hospitalID AND bloodBank.hospitalID=? GROUP BY patient.patientName, bloodBank.bloodType", hospitalID);
            if (res.getCount() > 0) {
                res.moveToFirst();

                while (res.isAfterLast()==false) {
                    String patientName = res.getString(0);
                    String bloodType = res.getString(1);
                    String nOfUnit =res.getString(2);

                    bloodBankList.add("Patient Name: " + patientName
                            + "\n" + "Blood Type: " + bloodType
                            + "\n" + "Units: " + nOfUnit);
                    res.moveToNext();
                }
                myAdapter =new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1,bloodBankList);
                listPatients.setAdapter(myAdapter);
            }
            else
            {
                mess("No Data Found","NO DATA");
            }
    }
    private void loadPatientBloodBank()
    {
        ArrayList<String> bloodBankList = new ArrayList<>();
        ArrayAdapter myAdapter;
        Cursor res = db.getPatientBank(hospitalID,txtPatientID.getText().toString());
        if (res.getCount() > 0) {
            res.moveToFirst();

            while (res.isAfterLast()==false) {
                String patientName = res.getString(0);
                String bloodType = res.getString(1);
                String nOfUnit =res.getString(2);

                bloodBankList.add("Patient Name: " + patientName
                        + "\n" + "Blood Type: " + bloodType
                        + "\n" + "Units: " + nOfUnit);
                res.moveToNext();
            }
            myAdapter =new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1,bloodBankList);
            listPatients.setAdapter(myAdapter);
        }
        else
        {
            mess("No Data Found","NO DATA");
        }
    }
    private void mess(String txt,String tit)
    {
        AlertDialog.Builder alert= new AlertDialog.Builder(bloodBank.this);
        alert.setMessage(txt)
                .setIcon(android.R.drawable.stat_notify_error)
                .setTitle(tit).show();
    }
}
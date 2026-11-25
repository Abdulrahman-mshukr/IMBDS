package com.example.IMBDS;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Adapter;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import java.util.ArrayList;

public class donorPreviousRequest extends AppCompatActivity {
    bloodBankDataBase db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donor_previous_request);
        db=new bloodBankDataBase(this);
        Intent n = getIntent();
       String r = n.getStringExtra("dID");

        loadList(r);

    }
    private void loadList(String doid)
    {
        ArrayList<String> donationRequestList= new ArrayList<>();
        ArrayAdapter myAdapter;
        Cursor res=db.getData("select donationrequest.requestID,hospital.hospitalName,hospital.hospitalCity,patient.patientName,donationrequest.requestStatus,donationrequest.donationDone,donationrequest.donationAccepted from patient,donationrequest,hospital WHERE donationrequest.requestHospital=hospital.hospitalID AND patient.patientID=donationrequest.requestPatient AND donationrequest.donorID=?",doid);


        if(res.getCount()>0)
        {
            res.moveToFirst();
            while (res.isAfterLast()==false)
            {
                //donationrequest.requestID,hospital.hospitalName,hospital.hospitalCity from donationrequest,hospital
                String donationID=res.getString(res.getColumnIndex("donationrequest.requestID"));
                String city=res.getString(res.getColumnIndex("hospital.hospitalCity"));
                String hospital=res.getString(res.getColumnIndex("hospital.hospitalName"));
                String donationStatus=res.getString(res.getColumnIndex("donationrequest.requestStatus"));
                String patient=res.getString(res.getColumnIndex("patient.patientName"));
                String donationDone=res.getString(res.getColumnIndex("donationrequest.donationDone"));
                String donationAccepted=res.getString(res.getColumnIndex("donationrequest.donationAccepted"));

                donationRequestList.add("donationID: "+donationID+"\n"+"city: "+city+"\n"+"hospital: "+hospital+"\n"+"donation Status: "+donationStatus+"\n"
                        +"patient: "+patient+"\n"+"donation Done: "+donationDone+"\n"+"donationAccepted: "+donationAccepted);
                res.moveToNext();
            }
            myAdapter =new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1,donationRequestList);
            ListView lsDonation=(ListView)findViewById(R.id.preRequestListView);
            lsDonation.setAdapter(myAdapter);
        }
    }
}
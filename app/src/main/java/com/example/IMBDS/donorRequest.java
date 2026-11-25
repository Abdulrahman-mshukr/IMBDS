package com.example.IMBDS;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import java.util.ArrayList;
import java.util.List;

public class donorRequest extends AppCompatActivity {
    bloodBankDataBase db;
    String r;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donor_request);


        db=new bloodBankDataBase(this);
        Intent n = getIntent();
         r = n.getStringExtra("dID");

        loadList(r);
    }
    private void loadList(String doid)
    {
        ArrayList<donorRequestList> donationRequestList= new ArrayList<donorRequestList>();
        donorListAdapter myAdapter;
        Cursor res=db.getData("select donationrequest.requestID,hospital.hospitalName,hospital.hospitalCity,patient.patientName,donationrequest.requestStatus from patient,donationrequest,hospital WHERE donationrequest.donationAccepted=\"NO\" And donationrequest.requestHospital=hospital.hospitalID And patient.patientID=donationrequest.requestPatient And donationrequest.donorID=?",doid);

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

                donationRequestList.add(new donorRequestList(donationID,city,hospital,donationStatus,patient));
                res.moveToNext();
            }
            myAdapter =new donorListAdapter(donationRequestList);
            ListView lsDonation=(ListView)findViewById(R.id.donorRequestListView);
            lsDonation.setAdapter(myAdapter);
        }
    }
    private void acceptDonation(String donationID)
    {
        ContentValues contentValues=new ContentValues();
        contentValues.put("donationAccepted","YAS");
        db.updateData("donationrequest",contentValues,"requestID",donationID);
        loadList(r);
    }
    public class donorListAdapter extends BaseAdapter
    {
        public ArrayList<donorRequestList> donationList;
        public donorListAdapter(ArrayList<donorRequestList> donationList)
        {
            this.donationList=donationList;
        }
        @Override
        public int getCount() {
            return donationList.size();
        }

        @Override
        public Object getItem(int position) {
            return null;
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            LayoutInflater mInflater = getLayoutInflater();
            View myView = mInflater.inflate(R.layout.donor_request_list_item, null);
            final donorRequestList s=donationList.get(position);

            EditText donationData=(EditText)myView.findViewById(R.id.donationItemEditTxt);
            Button btnAccept=(Button)myView.findViewById(R.id.donationItemButton);
            btnAccept.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    acceptDonation(s.donationID);

                }
            });

            donationData.setText("Donation ID: "+s.donationID+"\n "+"Patient Name: "+s.patient+" \n"+"donation Status: "+s.donationStatus+"\n "+"City: "+s.city+"\n "+"Hospital: "+s.hospital);
            return myView;
        }
    }
}
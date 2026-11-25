package com.example.IMBDS;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class receptionDonationConfirm extends AppCompatActivity {
    bloodBankDataBase db;
    EditText txtDonationID,txtDonationData;
    Button btnSearch,btnComplete;
    String patientID,hospitalID,bloodType;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reception_donation_confirm);
        db=new bloodBankDataBase(this);
        txtDonationID=(EditText)findViewById(R.id.completeDonationTxtDonationID);
        txtDonationData=(EditText)findViewById(R.id.completeDonationTxtData);
        btnSearch=(Button)findViewById(R.id.completeDonationBtn);
        btnComplete=(Button)findViewById(R.id.completeDonationBtnComplete) ;

        btnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {


                Cursor donationCursor=db.getData("SELECT * FROM donationrequest WHERE requestID=?",txtDonationID.getText().toString());
                donationCursor.moveToFirst();
                Cursor donorCursor=db.getData("SELECT * FROM donor WHERE donorID=?",donationCursor.getString(donationCursor.getColumnIndex("donorID")));
                donorCursor.moveToFirst();
                Cursor patientCursor=db.getData("SELECT patientName FROM patient WHERE patientID=?",donationCursor.getString(donationCursor.getColumnIndex("requestPatient")));
                patientCursor.moveToFirst();
                Cursor hospitalCursor=db.getData("select * from hospital where hospitalID=?",donationCursor.getString(donationCursor.getColumnIndex("requestHospital")));
                hospitalCursor.moveToFirst();
                txtDonationData.setText("DonationID: "+donationCursor.getString(donationCursor.getColumnIndex("requestID"))
                                         +" / donation Completed: "+ donationCursor.getString(donationCursor.getColumnIndex("donationDone"))
                                         +" / donation Accepted: "+ donationCursor.getString(donationCursor.getColumnIndex("donationAccepted"))
                                         +" \n\n Donor ID: "+ donorCursor.getString(donorCursor.getColumnIndex("donorID"))
                                         +" / Donor Name :"+ donorCursor.getString(donorCursor.getColumnIndex("donorName"))
                                         +" \n\n Patient Name: "+ patientCursor.getString(patientCursor.getColumnIndex("patientName"))
                                         +" \n\n Hospital Name: "+ hospitalCursor.getString(hospitalCursor.getColumnIndex("hospitalName")));
                patientID=donationCursor.getString(donationCursor.getColumnIndex("requestPatient"));
                hospitalID=donationCursor.getString(donationCursor.getColumnIndex("requestHospital"));
                bloodType=donationCursor.getString(donationCursor.getColumnIndex("requestBloodType"));
                }
                catch (Exception e)
                {
                    AlertDialog.Builder alert= new AlertDialog.Builder(receptionDonationConfirm.this);
                    alert.setMessage(e.getMessage())
                            .setIcon(android.R.drawable.stat_notify_error)
                            .setTitle("Alert").show();
                }
            }
        });
        btnComplete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ContentValues con=new ContentValues();
                con.put("donationDone","YES");
                db.updateData("donationrequest",con,"requestID",txtDonationID.getText().toString());

                ContentValues bloodBankContent=new ContentValues();
                bloodBankContent.put("patientID",patientID);
                bloodBankContent.put("bloodType",bloodType);
                bloodBankContent.put("hospitalID",hospitalID);
                bloodBankContent.put("numberOfUnit",1);
               if( db.insertData("bloodBank",bloodBankContent))
               {}
               else
               {}

            }
        });



    }
}
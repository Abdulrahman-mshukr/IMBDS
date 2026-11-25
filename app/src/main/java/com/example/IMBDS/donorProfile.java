package com.example.IMBDS;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;

public class donorProfile extends AppCompatActivity {
    bloodBankDataBase db;
    EditText donoridTXT,donorNameTXT,donorPhone,donorCity,helthStatus,donorEmail,donorPass;
    TextView donorBloodTxt,donorGener;
    Spinner bloodType;
    RadioButton maleGender,femaleGender;
    Button saveButton;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donor_profile);

        db=new bloodBankDataBase(this);
        donoridTXT=(EditText)findViewById(R.id.donorProfileTxtID);
        donorNameTXT=(EditText)findViewById(R.id.donorProfileTxtName);
        donorBloodTxt=(TextView) findViewById(R.id.donorProfileTxtBT) ;
        bloodType=(Spinner)findViewById(R.id.donorProfileSpnBT);
        donorPhone=(EditText)findViewById(R.id.donorProfileTxtPhone);
        donorCity=(EditText)findViewById(R.id.donorProfileTxtCity);
        helthStatus=(EditText)findViewById(R.id.donorProfileTxtHelth);
        donorEmail=(EditText)findViewById(R.id.donorProfileTxtEmail);
        donorGener=(TextView)findViewById(R.id.donorProfileTxGender);
        maleGender=(RadioButton)findViewById(R.id.donorProfileRBmale);
        femaleGender=(RadioButton)findViewById(R.id.donorProfileRBfemale);
        donorPass=(EditText)findViewById(R.id.donorProfileTxtPass);
        saveButton=(Button)findViewById(R.id.donorProfileBtnSave);

        Intent intent=getIntent();
        String r = intent.getStringExtra("dID");
        donoridTXT.setText(r);

        showData();

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ContentValues contentValues = new ContentValues();
                String gender;
                contentValues.put("donorName", donorNameTXT.getText().toString());
                contentValues.put("bloodType", bloodType.getSelectedItem().toString());
                contentValues.put("donorPhone", donorPhone.getText().toString());
                contentValues.put("donorCity", donorCity.getText().toString());
                contentValues.put("helthStatus", helthStatus.getText().toString());
                contentValues.put("donorEmail", donorEmail.getText().toString());
                if (maleGender.isChecked())
                    gender = "Male";
                else
                    gender = "Female";
                contentValues.put("donorGender", gender);
                contentValues.put("donorPass", donorPass.getText().toString());
                db.updateData("donor",contentValues,"donorID",donoridTXT.getText().toString());
                showData();
            }
        });



    }
    private void showData()
    {
        Cursor res=db.getData("SELECT * FROM donor WHERE donorID=?",donoridTXT.getText().toString());
        res.moveToFirst();
        donorNameTXT.setText(res.getString(res.getColumnIndex("donorName")));
        donorBloodTxt.setText("( "+res.getString(res.getColumnIndex("bloodType"))+" )");
        donorPhone.setText(res.getString(res.getColumnIndex("donorPhone")));
        donorCity.setText(res.getString(res.getColumnIndex("donorCity")));
        helthStatus.setText(res.getString(res.getColumnIndex("helthStatus")));
        donorEmail.setText(res.getString(res.getColumnIndex("donorEmail")));
        donorGener.setText("( "+res.getString(res.getColumnIndex("donorGender"))+" )");
        donorPass.setText(res.getString(res.getColumnIndex("donorPass")));
    }
}
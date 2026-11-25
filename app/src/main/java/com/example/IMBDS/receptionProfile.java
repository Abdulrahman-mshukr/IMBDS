package com.example.IMBDS;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class receptionProfile extends AppCompatActivity {
    bloodBankDataBase db;
    Spinner spnHospital;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reception_profile);

        db=new bloodBankDataBase(this);
        EditText txtID=(EditText)findViewById(R.id.receptionProfilTxtID);
        Intent intent=getIntent();
        String s=intent.getStringExtra("rID");
        txtID.setText(s);

        TextView txtName = (TextView) findViewById(R.id.receptionProfilTxtName);
        TextView txtPhone = (TextView) findViewById(R.id.receptionProfilTxtPhone);
        TextView txtEmail = (TextView) findViewById(R.id.receptionProfilTxtEmail);
        TextView txtHospital = (TextView) findViewById(R.id.receptionProfileTxtHospital);
         spnHospital = (Spinner) findViewById(R.id.receptionProfilSpinnerHosp);
        TextView txtGender=(TextView) findViewById(R.id.receptionProfilTxtGender) ;
        RadioButton radMale = (RadioButton) findViewById(R.id.receptionProfilRadioMale);
        RadioButton radFemale = (RadioButton) findViewById(R.id.receptionProfilRadioFemale);
        TextView txtPassword = (TextView) findViewById(R.id.receptionProfilTxtPassword);
        Button btnSave = (Button) findViewById(R.id.receptionProfilBtnSave);

        loadHospital();
        Cursor res=db.getData("SELECT * FROM reception WHERE receptionID=?",s);
        res.moveToFirst();
        Cursor res2=db.getData("select * from hospital where hospitalID=?",res.getString(res.getColumnIndex("receptionHospital")));
        res2.moveToFirst();

        txtName.setText(res.getString(res.getColumnIndex("receptionName")));
        txtPhone.setText(res.getString(res.getColumnIndex("receptionPhone")));
        txtEmail.setText(res.getString(res.getColumnIndex("receptionEmail")));
        txtGender.setText("Gender: "+res.getString(res.getColumnIndex("receptionGender")));
        txtPassword.setText(res.getString(res.getColumnIndex("receptionPass")));
        txtHospital.setText("Hospital: "+res2.getString(res2.getColumnIndex("hospitalName")));

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ContentValues contentValues = new ContentValues();
                String gender;
                contentValues.put("receptionName", txtName.getText().toString());
                contentValues.put("receptionPhone", txtPhone.getText().toString());
                contentValues.put("receptionEmail", txtEmail.getText().toString());
                contentValues.put("receptionHospital", db.getHospitalId(spnHospital.getSelectedItem().toString()));
                if (radMale.isChecked())
                    gender = "Mail";
                else
                    gender = "Female";
                contentValues.put("receptionGender", gender);
                contentValues.put("receptionPass", txtPassword.getText().toString());
                db.updateData("reception",contentValues,"receptionID",s);
            }
        });
    }
    private void loadHospital()
    {
        final List<String> hospitalNameSpinner = new ArrayList<String>();
        Cursor res = db.getData("select hospitalName from hospital");
        res.moveToFirst();
        while (res.isAfterLast() == false) {
            hospitalNameSpinner.add(res.getString(res.getColumnIndex("hospitalName")));
            res.moveToNext();
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, hospitalNameSpinner);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnHospital.setAdapter(adapter);
    }
}
package com.example.IMBDS;

import androidx.appcompat.app.AlertDialog;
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

public class doctorProfile extends AppCompatActivity {
    bloodBankDataBase db;
    EditText doctorlIDTXT,doctorlNameTXT,doctorlPhoneTXT,doctorlEmailTXT,doctorlCityTXT,doctorlPassTXT;
    Spinner doctorHospitalSpin;
    TextView docHospitalName ,docGender;
    RadioButton doctorMaleGender,doctorFemaleGender;


    Button btnSaveDoctor;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_profile);

        db = new bloodBankDataBase(this);
        doctorlIDTXT = (EditText) findViewById(R.id.doctorProfileTXTid);
        doctorlNameTXT = (EditText) findViewById(R.id.doctorProfileTxtName);
        doctorlPhoneTXT = (EditText) findViewById(R.id.doctorProfileTxtPhone);
        doctorlEmailTXT = (EditText) findViewById(R.id.doctorProfileTxtEmail);
        doctorHospitalSpin = (Spinner) findViewById(R.id.doctorProfileSpnHospital);
        docHospitalName = (TextView) findViewById(R.id.doctorProfileTxtHName);
        docGender = (TextView) findViewById(R.id.doctorProfileTxtGender);
        doctorMaleGender = (RadioButton) findViewById(R.id.doctorProfileRBmale);
        doctorFemaleGender = (RadioButton) findViewById(R.id.doctorProfileRBfemale);
        doctorlCityTXT = (EditText) findViewById(R.id.doctorProfileTxtCity);
        doctorlPassTXT = (EditText) findViewById(R.id.doctorProfileTxtPassword);

        btnSaveDoctor = (Button) findViewById(R.id.doctorProfileBtnSave);


        Intent n = getIntent();
        String r = n.getStringExtra("dID");
        doctorlIDTXT.setText(r);

        loadHospital();

        showData();

        btnSaveDoctor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isCorrectData()) {
                    ContentValues contentValues = new ContentValues();
                    String gender;

                    contentValues.put("doctorName", doctorlNameTXT.getText().toString());
                    contentValues.put("doctorPhone", doctorlPhoneTXT.getText().toString());
                    contentValues.put("doctorEmail", doctorlEmailTXT.getText().toString());
                    contentValues.put("doctorHospital", db.getHospitalId(doctorHospitalSpin.getSelectedItem().toString()));
                    if (doctorMaleGender.isChecked())
                        gender = "Male";
                    else
                        gender = "Female";
                    contentValues.put("doctorGender", gender);
                    contentValues.put("doctorCity", doctorlCityTXT.getText().toString());
                    contentValues.put("doctorPass", doctorlPassTXT.getText().toString());
                    db.updateData("doctor", contentValues, "doctorlID", doctorlIDTXT.getText().toString());
                    showData();
                } else {
                    AlertDialog.Builder alert = new AlertDialog.Builder(doctorProfile.this);
                    alert.setMessage("Pleas, Verify tha data entered ... ")
                            .setIcon(android.R.drawable.stat_notify_error)
                            .setTitle("Alert").show();
                }
            }
        });
    }
    private void showData()
    {
        Cursor res = db.getData("SELECT doctor.doctorlID,doctor.doctorName,doctor.doctorPhone,doctor.doctorEmail,hospital.hospitalName,doctor.doctorGender,doctor.doctorCity,doctor.doctorPass FROM doctor,hospital WHERE doctor.doctorHospital=hospital.hospitalID AND doctorlID=?",doctorlIDTXT.getText().toString());
        res.moveToFirst();
        doctorlNameTXT.setText(res.getString(res.getColumnIndex("doctor.doctorName")));
        doctorlPhoneTXT.setText(res.getString(res.getColumnIndex("doctor.doctorPhone")));
        doctorlEmailTXT.setText(res.getString(res.getColumnIndex("doctor.doctorEmail")));
        doctorlCityTXT.setText(res.getString(res.getColumnIndex("doctor.doctorCity")));
        doctorlPassTXT.setText(res.getString(res.getColumnIndex("doctor.doctorPass")));
        docHospitalName.setText(res.getString(res.getColumnIndex("hospital.hospitalName")));
        docGender.setText("( "+res.getString(res.getColumnIndex("doctor.doctorGender"))+" )");
    }
    private void loadHospital()
    {
        final List<String> hospitalNameSpinner=new ArrayList<String>();
        //Cursor resHospital=db.getHospitalName();
        Cursor resHospital=db.getData("select hospitalName from hospital");

        resHospital.moveToFirst();
        while(resHospital.isAfterLast()==false)
        {
            hospitalNameSpinner.add(resHospital.getString(resHospital.getColumnIndex("hospitalName")));
            resHospital.moveToNext();
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this,android.R.layout.simple_spinner_item,hospitalNameSpinner);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        doctorHospitalSpin.setAdapter(adapter);
    }
    private boolean isCorrectData()
    {
        boolean a=true;
        if(doctorlIDTXT.getText().equals(""))
            a=false;
        if(doctorlNameTXT.getText().equals(""))
            a=false;
        if(doctorlPhoneTXT.getText().equals(""))
            a=false;
        if(doctorlEmailTXT.getText().equals(""))
            a=false;
        if(doctorHospitalSpin.getSelectedItem().equals(null))
            a=false;
        if(doctorlCityTXT.getText().equals(""))
            a=false;
        if(doctorMaleGender.isChecked()==false && doctorFemaleGender.isChecked()==false)
            a=false;
        if(doctorlPassTXT.getText().equals(""))
            a=false;

        return a;
    }

}
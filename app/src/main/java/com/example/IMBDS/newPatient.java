package com.example.IMBDS;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class newPatient extends AppCompatActivity {
    Spinner spnHospital;
    EditText txtID;
    EditText txtName;
    Spinner spnBlod ;

    RadioButton radMale;
    RadioButton radFemale;
    EditText txtPhone;
    Button btnSavePatient;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_patient);

    bloodBankDataBase db=new bloodBankDataBase(this);
     spnHospital=(Spinner)findViewById(R.id.newPatientSpnHospital);
     txtID = (EditText) findViewById(R.id.newPatientTxtID);
     txtName = (EditText) findViewById(R.id.newPatientTxtName);
     spnBlod = (Spinner) findViewById(R.id.newPatientSpnBlod);

     radMale = (RadioButton) findViewById(R.id.newPatientRadMale);
     radFemale = (RadioButton) findViewById(R.id.newPatientRadFemale);
     txtPhone = (EditText) findViewById(R.id.newPatientTxtPhone);
     btnSavePatient=(Button)findViewById(R.id.newPatientBtnSave);

    //======load hospital to spinner==============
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
    //================ END LOAD===================

    btnSavePatient.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            if (isCorrectData()) {
                ContentValues contentValues = new ContentValues();
                String gender;
                contentValues.put("patientID", txtID.getText().toString());
                contentValues.put("patientName", txtName.getText().toString());
                contentValues.put("bloodType", spnBlod.getSelectedItem().toString());
                contentValues.put("patientHospital", db.getHospitalId(spnHospital.getSelectedItem().toString()));
                if (radMale.isChecked())
                    gender = "Mail";
                else
                    gender = "Female";
                contentValues.put("patientGender", gender);
                contentValues.put("patientPhone", txtPhone.getText().toString());


                if (db.insertData("patient", contentValues)) {
                    Toast.makeText(newPatient.this, "The Doctor Profile Created", Toast.LENGTH_LONG).show();
                    clearData();
                } else {
                    Toast.makeText(newPatient.this, "An Error Occurred ", Toast.LENGTH_LONG).show();
                }


            }
            else
            {
                AlertDialog.Builder alert= new AlertDialog.Builder(newPatient.this);
                alert.setMessage("Pleas, Verify tha data entered ... ")
                        .setIcon(android.R.drawable.stat_notify_error)
                        .setTitle("Alert").show();
            }
        }
    });


    }
    private boolean isCorrectData() {

        boolean a = true;
        if (txtID.getText().equals(""))
            a = false;
        if (txtName.getText().equals(""))
            a = false;
        if (txtPhone.getText().equals(""))
            a = false;
        if (spnHospital.getSelectedItem().equals(null))
            a = false;
        if (spnBlod.getSelectedItem().equals(null))
            a = false;
        if (radMale.isChecked() == false && radFemale.isChecked() == false)
            a = false;
        return a;
    }
    private void clearData()
    {
        txtID.setText("");
        txtName.setText("");
        txtPhone.setText("");
        spnHospital.setSelection(0);
        spnBlod.setSelection(0);
        radMale.setChecked(false);
        radFemale.setChecked(false);
    }

}
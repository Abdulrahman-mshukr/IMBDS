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
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class doctorRegister extends AppCompatActivity {
    bloodBankDataBase db;
    EditText doctorlIDTXT,doctorlNameTXT,doctorlPhoneTXT,doctorlEmailTXT,doctorlCityTXT,doctorlPassTXT;
    Spinner doctorHospitalSpin;
    RadioButton doctorMaleGender,doctorFemaleGender;
    Button btnSaveDoctor;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_register);

         db=new bloodBankDataBase(this);
         doctorlIDTXT=(EditText)findViewById(R.id.doctorRegisterTXTid);
         doctorlNameTXT=(EditText)findViewById(R.id.doctorRegisterTxtName);
         doctorlPhoneTXT=(EditText)findViewById(R.id.doctorRegisterTxtPhone);
         doctorlEmailTXT=(EditText)findViewById(R.id.doctorRegisterTxtEmail);
         doctorHospitalSpin=(Spinner)findViewById(R.id.doctorRegisterSpnHospital);
         doctorMaleGender=(RadioButton)findViewById(R.id.doctorRegisterRBmale);
         doctorFemaleGender=(RadioButton)findViewById(R.id.doctorRegisterRBfemale);
         doctorlCityTXT=(EditText)findViewById(R.id.doctorRegisterTxtCity);
         doctorlPassTXT=(EditText)findViewById(R.id.doctorRegisterTxtPassword);
         btnSaveDoctor=(Button)findViewById(R.id.doctorRegisterBtnSave);

        loadHospital();

        btnSaveDoctor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isCorrectData()) {
                    ContentValues contentValues = new ContentValues();
                    String gender;
                    contentValues.put("doctorlID", doctorlIDTXT.getText().toString());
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

                    if (db.insertData("doctor", contentValues)) {
                        Toast.makeText(doctorRegister.this, "The Doctor Profile Created", Toast.LENGTH_LONG).show();
                        clearData();
                        Intent goToLogin = new Intent(doctorRegister.this, logIn.class);
                        startActivity(goToLogin);
                    } else {
                        Toast.makeText(doctorRegister.this, "An Error Occurred ", Toast.LENGTH_LONG).show();
                    }

                }
                else
                {
                    AlertDialog.Builder alert= new AlertDialog.Builder(doctorRegister.this);
                alert.setMessage("Pleas, Verify tha data entered ... ")
                        .setIcon(android.R.drawable.stat_notify_error)
                        .setTitle("Alert").show();
                }
            }

        });

    }
    private void loadHospital()
    {
        final List<String>hospitalNameSpinner=new ArrayList<String>();
        Cursor res=db.getData("select hospitalName from hospital");
        res.moveToFirst();
        while(res.isAfterLast()==false)
        {
            hospitalNameSpinner.add(res.getString(res.getColumnIndex("hospitalName")));
            res.moveToNext();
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
    private void clearData()
    {
        doctorlIDTXT.setText("");
        doctorlNameTXT.setText("");
        doctorlPhoneTXT.setText("");
        doctorlEmailTXT.setText("");
        doctorHospitalSpin.setSelection(0);
        doctorMaleGender.setChecked(false);
        doctorFemaleGender.setChecked(false);
        doctorlCityTXT.setText("");
        doctorlPassTXT.setText("");
    }
}
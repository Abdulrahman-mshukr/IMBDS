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
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class receptionRegister extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reception_register);
try {


    bloodBankDataBase db = new bloodBankDataBase(this);
    TextView txtId = (TextView) findViewById(R.id.receptionRegTxtID);
    TextView txtName = (TextView) findViewById(R.id.receptionRegTxtName);
    TextView txtPhone = (TextView) findViewById(R.id.receptionRegTxtPhone);
    TextView txtEmail = (TextView) findViewById(R.id.receptionRegTxtEmail);
    Spinner spnHospital = (Spinner) findViewById(R.id.receptionRegSpinnerHosp);
    RadioButton radMale = (RadioButton) findViewById(R.id.receptionRegRadioMale);
    RadioButton radFemale = (RadioButton) findViewById(R.id.receptionRegRadioFemale);
    TextView txtPassword = (TextView) findViewById(R.id.receptionRegTxtPassword);
    Button btnSave = (Button) findViewById(R.id.receptionRegBtnSave);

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
    btnSave.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {


            ContentValues contentValues = new ContentValues();
            String gender;
            contentValues.put("receptionID", txtId.getText().toString());
            contentValues.put("receptionName", txtName.getText().toString());
            contentValues.put("receptionPhone", txtPhone.getText().toString());
            contentValues.put("receptionEmail", txtEmail.getText().toString());
            contentValues.put("receptionHospital", db.getHospitalId(spnHospital.getSelectedItem().toString()));//cursor.getString(0));
            if (radMale.isChecked())
                gender = "Mail";
            else
                gender = "Female";
            contentValues.put("receptionGender", gender);
            contentValues.put("receptionPass", txtPassword.getText().toString());

            if (db.insertData("reception", contentValues)) {
                Toast.makeText(receptionRegister.this, "The reception employee Profile Created", Toast.LENGTH_LONG).show();
                Intent goToLogin = new Intent(receptionRegister.this, logIn.class);
                startActivity(goToLogin);
            } else {
                Toast.makeText(receptionRegister.this, "An Error Occurred ", Toast.LENGTH_LONG).show();
            }
        }
    });
}
catch (Exception e)
{
    AlertDialog.Builder alert= new AlertDialog.Builder(receptionRegister.this);
    alert.setMessage(e.getMessage().toString())
            .setIcon(android.R.drawable.stat_notify_error)
            .setTitle("Alert").show();
}

    }
}

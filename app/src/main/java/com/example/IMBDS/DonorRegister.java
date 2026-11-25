package com.example.IMBDS;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.Toast;

public class DonorRegister extends AppCompatActivity {
    EditText donoridTXT,donorNameTXT,donorPhone,donorCity,helthStatus,donorEmail,donorPass;
    Spinner bloodType;
    RadioButton maleGender,femaleGender;
    Button saveButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donor_register);

            bloodBankDataBase db=new bloodBankDataBase(this);

             donoridTXT=(EditText)findViewById(R.id.RegisterDonorTxtID);
             donorNameTXT=(EditText)findViewById(R.id.RegisterDonorTxtName);
             bloodType=(Spinner)findViewById(R.id.RegisterDonorSpnBT);
             donorPhone=(EditText)findViewById(R.id.RegisterDonorTxtPhone);
             donorCity=(EditText)findViewById(R.id.RegisterDonorTxtCity);
             helthStatus=(EditText)findViewById(R.id.RegisterDonorTxtHelth);
             donorEmail=(EditText)findViewById(R.id.RegisterDonorTxtEmail);
             maleGender=(RadioButton)findViewById(R.id.RegisterDonorRBmale);
             femaleGender=(RadioButton)findViewById(R.id.RegisterDonorRBfemale);
             donorPass=(EditText)findViewById(R.id.RegisterDonorTxtPass);
             saveButton=(Button)findViewById(R.id.RegisterDonorSave);

            saveButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (isCorrectData()) {
                        ContentValues contentValues = new ContentValues();
                        String gender;
                        contentValues.put("donorId", donoridTXT.getText().toString());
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
                        if (db.insertData("donor", contentValues)) {
                            Toast.makeText(DonorRegister.this, "The Donor Profile Created", Toast.LENGTH_LONG).show();
                            Intent goToLogin = new Intent(DonorRegister.this, logIn.class);
                            startActivity(goToLogin);
                        } else {
                            Toast.makeText(DonorRegister.this, "An Error Occurred ", Toast.LENGTH_LONG).show();
                        }

                    }
                    else
                    {
                        AlertDialog.Builder alert= new AlertDialog.Builder(DonorRegister.this);
                        alert.setMessage("Pleas, Verify tha data entered ... ")
                                .setIcon(android.R.drawable.stat_notify_error)
                                .setTitle("Alert").show();
                    }
                }

            });
    }
    private boolean isCorrectData()
    {

        boolean a=true;
        if(donoridTXT.getText().equals(""))
            a=false;
        if(donorNameTXT.getText().equals(""))
            a=false;
        if(donorPhone.getText().equals(""))
            a=false;
        if(donorCity.getText().equals(""))
            a=false;
        if(bloodType.getSelectedItem().equals(null))
            a=false;
        if(helthStatus.getText().equals(""))
            a=false;
        if(maleGender.isChecked()==false && femaleGender.isChecked()==false)
            a=false;
        if(donorEmail.getText().equals(""))
            a=false;
        if(donorPass.getText().equals(""))
            a=false;

        return a;
    }
    private void clearData()
    {
        donoridTXT.setText("");
        donorNameTXT.setText("");
        donorPhone.setText("");
        donorCity.setText("");
        bloodType.setSelection(0);
        maleGender.setChecked(false);
        femaleGender.setChecked(false);
        helthStatus.setText("");
        donorEmail.setText("");
        donorPass.setText("");
    }
}
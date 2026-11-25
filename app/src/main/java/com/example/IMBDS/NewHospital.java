package com.example.IMBDS;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class NewHospital extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_hospital);
        bloodBankDataBase db=new bloodBankDataBase(this);
        EditText hospitalName=(EditText)findViewById(R.id.ActHospitalNameTXT);
        EditText hospitalCity=(EditText)findViewById(R.id.ActHospitalCityTXT);
        EditText hospitalNeighborhood=(EditText)findViewById(R.id.ActHospitalNeighborhoodTXT);
        EditText hospitalStreet=(EditText)findViewById(R.id.ActHospitalStretTXT);
        EditText hospitalPhone=(EditText)findViewById(R.id.ActHospitalPhoneTXT);
        Button hospitalBtnSave=(Button)findViewById(R.id.ActHospitalSaveBTN);

        hospitalBtnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("hospitalNam", hospitalName.getText().toString());
                contentValues.put("hospitalCity", hospitalCity.getText().toString());
                contentValues.put("neighborhood", hospitalNeighborhood.getText().toString());
                contentValues.put("street", hospitalStreet.getText().toString());
                contentValues.put("phone",hospitalPhone.getText().toString() );

                if(db.insertData("hospital",contentValues))
                {
                    Toast.makeText(NewHospital.this,"The Hospital Profile Created",Toast.LENGTH_LONG).show();}
                else
                {Toast.makeText(NewHospital.this,"An Error Occurred ",Toast.LENGTH_LONG).show();}
            }
        });

    }
}
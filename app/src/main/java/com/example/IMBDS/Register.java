package com.example.IMBDS;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class Register extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        TextView txtDonor=(TextView)findViewById(R.id.registerTxvDonor);
        TextView txtDoctor=(TextView)findViewById(R.id.registerTxvDoctor);
        TextView txtReception=(TextView)findViewById(R.id.registerTxvReception);



        txtDonor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent donorIntent=new Intent(Register.this,DonorRegister.class);
                startActivity(donorIntent);
            }
        });
        txtDoctor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent doctorIntent=new Intent(Register.this,doctorRegister.class);
                startActivity(doctorIntent);
            }
        });
        txtReception.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent Reception=new Intent(Register.this,receptionRegister.class);
                startActivity(Reception);
            }
        });

    }
}
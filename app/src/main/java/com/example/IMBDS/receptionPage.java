package com.example.IMBDS;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

public class receptionPage extends AppCompatActivity {
    ImageView imgConfirm,imgProfile,imgLogout,imgBloodBank;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reception_page);

        TextView txtName=(TextView)findViewById(R.id.receptionPageTxt);
        Intent intent=getIntent();
        String s=intent.getStringExtra("rname");
        String n=intent.getStringExtra("rID");
        String h=intent.getStringExtra("h");
        txtName.setText(s+"\n"+n);

        imgConfirm=(ImageView)findViewById(R.id.receptionImgConfirm);
        imgLogout=(ImageView)findViewById(R.id.receptionImgLogout);
        imgProfile=(ImageView)findViewById(R.id.receptionImgProfile);
        imgBloodBank=(ImageView)findViewById(R.id.receptionImgBloodBank);

        imgConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent goToConfirm=new Intent(receptionPage.this,receptionDonationConfirm.class);
                startActivity(goToConfirm);
            }
        });
        imgProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent goToProfile=new Intent(receptionPage.this,receptionProfile.class);
                goToProfile.putExtra("rID",n);
                startActivity(goToProfile);
            }
        });
        imgLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent logout=new Intent(receptionPage.this,MainActivity.class);
                startActivity(logout);
                finish();
            }
        });
        imgBloodBank.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent goToBloodBank=new Intent(receptionPage.this,bloodBank.class);
                goToBloodBank.putExtra("rID",n);
                goToBloodBank.putExtra("h",h);
                startActivity(goToBloodBank);
            }
        });

    }
}
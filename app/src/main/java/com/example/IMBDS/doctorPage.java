package com.example.IMBDS;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

public class doctorPage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_page);

        TextView txtName=(TextView)findViewById(R.id.doctorPageTxtName);
        Intent n=getIntent();
        String s=n.getStringExtra("dname");
        String r=n.getStringExtra("dID");
        txtName.setText(s+"\n"+r);

        ImageView imgProfile=(ImageView) findViewById(R.id.doctorPageImgProfile);
        ImageView imgNewPatient=(ImageView) findViewById(R.id.doctorPageImgNewPatient);
        ImageView imgSendRequest=(ImageView)findViewById(R.id.doctorPageImgSendRequest) ;
        ImageView imgLogout=(ImageView)findViewById(R.id.doctorPageImgLogout) ;

        imgProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent goToProfile=new Intent(doctorPage.this,doctorProfile.class);
                goToProfile.putExtra("dID",r);
                startActivity(goToProfile);
            }
        });
        imgNewPatient.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent goToPatient=new Intent(doctorPage.this,newPatient.class);
                startActivity(goToPatient);
            }
        });
        imgSendRequest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent goToSendRequest=new Intent(doctorPage.this,donationRequests.class);
                goToSendRequest.putExtra("doctorID",r);
                startActivity(goToSendRequest);
            }
        });
        imgLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent logout=new Intent(doctorPage.this,MainActivity.class);
                startActivity(logout);
               finish();
            }
        });

    }
}
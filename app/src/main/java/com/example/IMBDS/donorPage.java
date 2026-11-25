package com.example.IMBDS;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

public class donorPage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donor_page);

        TextView txtName=(TextView)findViewById(R.id.donorPageTxtName);
        Intent intent=getIntent();
        String s=intent.getStringExtra("dname");
        String n=intent.getStringExtra("dID");
        txtName.setText(s+"\n"+n);

        ImageView imgProfile=(ImageView)findViewById(R.id.donorPageImgProfile);
        ImageView imgRequest=(ImageView)findViewById(R.id.donorPageImgRequest);
        ImageView imgPreRequest=(ImageView)findViewById(R.id.donorPageImgPreRequest);
        ImageView imgLogout=(ImageView)findViewById(R.id.donorPageImgLogout);

        imgProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent goToProfile=new Intent(donorPage.this,donorProfile.class);
                goToProfile.putExtra("dID",n);
                startActivity(goToProfile);

            }
        });
        imgRequest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent goToRequest=new Intent(donorPage.this,donorRequest.class);
                goToRequest.putExtra("dID",n);
                startActivity(goToRequest);
            }
        });
        imgPreRequest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent goToPreRequest=new Intent(donorPage.this,donorPreviousRequest.class);
                goToPreRequest.putExtra("dID",n);
                startActivity(goToPreRequest);
            }
        });

        imgLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            Intent logout=new Intent(donorPage.this,MainActivity.class);
            startActivity(logout);
            finish();
            }
        });


    }
}
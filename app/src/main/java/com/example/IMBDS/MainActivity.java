package com.example.IMBDS;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        Button btLogin=(Button)findViewById(R.id.MainActivityBtnLogin);
        Button btRegister=(Button)findViewById(R.id.MainActivityBtnSignup);


        btRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

               Intent myIntent=new Intent(MainActivity.this,Register.class);
               startActivity(myIntent);

            }
        });

        btLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent goToLogin=new Intent(MainActivity.this,logIn.class);
                startActivity(goToLogin);
            }
        });
    }
}
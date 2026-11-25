package com.example.IMBDS;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;

public class logIn extends AppCompatActivity {
    EditText EtxtPhone,EtxtPass;
    RadioButton radDonor,radDoctor,radReception;
    Button btnLogin;
    TextView txtSignup;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log_in);

        bloodBankDataBase db=new bloodBankDataBase(this);

         txtSignup=(TextView)findViewById(R.id.loginTxtvSignup);

         btnLogin=(Button)findViewById(R.id.loginBtnLogin) ;
         EtxtPhone=(EditText)findViewById(R.id.loginEtxtPhone);
         EtxtPass=(EditText)findViewById(R.id.loginEtxtPass);
         radDonor=(RadioButton)findViewById(R.id.loginRadDonor);
         radDoctor=(RadioButton)findViewById(R.id.loginRadDoctor);
         radReception=(RadioButton)findViewById(R.id.loginRadReception);

        txtSignup.setOnClickListener(new View.OnClickListener() {
         @Override
            public void onClick(View v) {
                Intent goToSignup=new Intent(logIn.this,Register.class);
                startActivity(goToSignup);
            }
        });

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String phone=EtxtPhone.getText().toString();
                String pass=EtxtPass.getText().toString();


               if(radDonor.isChecked())
                {
                    Cursor res=db.loginDonor(phone,pass);
                    if(res.getCount()>=1)
                    {
                        Intent goToDonor =new Intent(logIn.this,donorPage.class);
                        res.moveToFirst();
                        String s = res.getString(res.getColumnIndex("donorName"));
                        String n=res.getString(res.getColumnIndex("donorID"));
                        goToDonor.putExtra("dname", s);
                        goToDonor.putExtra("dID",n);
                        startActivity(goToDonor);
                        EtxtPass.setText("");
                        EtxtPhone.setText("");
                    }
                    else
                    {
                        AlertDialog.Builder alert= new AlertDialog.Builder(logIn.this);
                        alert.setMessage("Wrong phone number or password !!!")
                                .setIcon(android.R.drawable.stat_notify_error)
                                .setTitle("Alert").show();
                    }

                }
                else if(radDoctor.isChecked())
                {
                    Cursor res=db.loginDoctor(phone,pass);
                    if(res.getCount()>=1)
                    {
                            Intent goToDoctor = new Intent(logIn.this, doctorPage.class);
                            res.moveToFirst();
                            String s = res.getString(res.getColumnIndex("doctorName"));
                            String n=res.getString(res.getColumnIndex("doctorlID"));
                            goToDoctor.putExtra("dname", s);
                            goToDoctor.putExtra("dID", n);
                            startActivity(goToDoctor);
                            EtxtPass.setText("");
                            EtxtPhone.setText("");
                    }
                    else
                    {
                        AlertDialog.Builder alert= new AlertDialog.Builder(logIn.this);
                        alert.setMessage("Wrong phone number or password !!!")
                                .setIcon(android.R.drawable.stat_notify_error)
                                .setTitle("Alert").show();
                    }
                }
                else if(radReception.isChecked())
                {
                    Cursor res=db.loginReception(phone,pass);
                    if(res.getCount()>=1) {
                        Intent goToReception = new Intent(logIn.this, receptionPage.class);
                        res.moveToFirst();
                        String s=res.getString(res.getColumnIndex("receptionName"));
                        String n=res.getString(res.getColumnIndex("receptionID"));
                        String h=res.getString(res.getColumnIndex("receptionHospital"));
                        goToReception.putExtra("rname",s);
                        goToReception.putExtra("rID",n);
                        goToReception.putExtra("h",h);
                        startActivity(goToReception);
                        EtxtPass.setText("");
                        EtxtPhone.setText("");
                    }
                    else
                    {
                        AlertDialog.Builder alert= new AlertDialog.Builder(logIn.this);
                        alert.setMessage("Wrong phone number or password !!!")
                                .setIcon(android.R.drawable.stat_notify_error)
                                .setTitle("Alert").show();
                    }

                }

            }
        });


    }

}
package com.example.IMBDS;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class donationRequests extends AppCompatActivity {
    bloodBankDataBase db;
    String donationID, donorID, hospital, patient, bloodType;
    Spinner spnPatient, spnBloodType;
    EditText txtData, txtCity;
    ListView lisDonorData;
    Button btnSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donation_requests);
        db = new bloodBankDataBase(this);
        spnPatient = (Spinner) findViewById(R.id.donationRequestsSpnPatient);
        spnBloodType = (Spinner) findViewById(R.id.donationRequestsSpnBloodType);
        txtData = (EditText) findViewById(R.id.donationRequestsTxtData);
        txtCity = (EditText) findViewById(R.id.donationRequestsTxtCity);
        lisDonorData = (ListView) findViewById(R.id.donationRequestsListBox);
        btnSearch = (Button) findViewById(R.id.donationRequestsBtnSearch);

        try {
            Intent n=getIntent();
            String doctorID=n.getStringExtra("doctorID");

            //================ load patient to spinner===================
            final List<String> patientNameSpn = new ArrayList<String>();
            final List<String> patientIdS = new ArrayList<>();
            String DH=db.getStringData("Select doctorCity from doctor where doctorlID=?",doctorID,"doctorCity");
            Cursor res = db.getData("SELECT patient.patientID,patient.patientName,hospital.hospitalCity FROM patient,hospital WHERE patient.patientHospital=hospital.hospitalID AND hospital.hospitalCity=?",DH);
            res.moveToFirst();
            while (res.isAfterLast() == false) {
                patientNameSpn.add(res.getString(res.getColumnIndex("patientName")));
                patientIdS.add(res.getString(res.getColumnIndex("patientID")));
                res.moveToNext();
            }
            ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, patientNameSpn);
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spnPatient.setAdapter(adapter);
            //==========================================================================

            //========== when user select patient ==================
            spnPatient.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    //get patient data
                    patient = patientIdS.get(position);
                    Cursor pData = db.getData("SELECT * FROM patient WHERE  patientID=?",patient);
                    pData.moveToNext();
                    String pDataString = pData.getString(pData.getColumnIndex("patientName"))
                            + " / " + pData.getString(pData.getColumnIndex("bloodType"))
                            + " / " + pData.getString(pData.getColumnIndex("patientGender"));
                    //get hospital data
                    hospital = pData.getString(pData.getColumnIndex("patientHospital"));
                    Cursor hData = db.getData("select * from hospital where hospitalID=?",hospital);
                    hData.moveToFirst();
                    //hospitalID INTEGER PRIMARY KEY AUTOINCREMENT,hospitalName TEXT,hospitalCity TEXT,neighborhood TEXT,	street TEXT,phone
                    String hDataString = hData.getString(hData.getColumnIndex("hospitalName"))
                            + " / " + hData.getString(hData.getColumnIndex("hospitalCity"))
                            + " / " + hData.getString(hData.getColumnIndex("neighborhood"))
                            + " \n " + hData.getString(hData.getColumnIndex("street"))
                            + " / " + hData.getString(hData.getColumnIndex("phone"));
                    txtData.setText(pDataString + "\n" + hDataString);
                    txtCity.setText(hData.getString(hData.getColumnIndex("hospitalCity")));

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {
                    spnPatient.setSelection(0);
                }
            });
            //==============================================================================
            btnSearch.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ArrayList<donor_post>listData = new ArrayList<donor_post>();
                    listAdapter myadapter;
                    bloodType=spnBloodType.getSelectedItem().toString();
                    Cursor donorData=db.getDonorAccepted(bloodType,txtCity.getText().toString());
                    donorData.moveToFirst();
                    int n=donorData.getCount();
                    if(n>0 )
                    {
                        while (donorData.isAfterLast() == false) {
                            String dId = donorData.getString(donorData.getColumnIndex("donorID"));
                            String dName = donorData.getString(donorData.getColumnIndex("donorName"));
                            String dCity = donorData.getString(donorData.getColumnIndex("donorCity"));
                            String dBloodType = donorData.getString(donorData.getColumnIndex("bloodType"));
                            String dGender = donorData.getString(donorData.getColumnIndex("donorGender"));
                            String donorHS = donorData.getString(donorData.getColumnIndex("helthStatus"));

                            listData.add(new donor_post(dId, dName, dBloodType, "0", dCity, donorHS, dGender));
                            donorData.moveToNext();
                        }
                    }
                    else
                    {
                        listData.add(new donor_post(null, null, null, "No Data", null, null, null));
                    }
                    myadapter=new listAdapter(listData);
                    lisDonorData.setAdapter(myadapter);
                }
            });
        } catch (Exception e) {
            AlertDialog.Builder alert = new AlertDialog.Builder(donationRequests.this);
            alert.setMessage(e.getMessage())
                    .setIcon(android.R.drawable.stat_notify_error)
                    .setTitle("Alert").show();
        }

    }
    private void saveDonation()
    {
        try {


        //requestID INTEGER PRIMARY KEY,donorID INTEGER,requestHospital INTEGER,requestPatient INTEGER,requestBloodType TEXT,requestStatus TEXT,requestNumberUnit INTEGER,donationDone TEXT,donationAccepted
        ContentValues contentValues=new ContentValues();
        // donationID=String.valueOf(db.donationMaxID()+1);
            bloodType=spnBloodType.getSelectedItem().toString();
       // contentValues.put("requestID",donationID);
        contentValues.put("donorID",donorID);
        contentValues.put("requestHospital",hospital);
        contentValues.put("requestPatient",patient);
        contentValues.put("requestBloodType",bloodType);
        contentValues.put("requestStatus","Quick");
        contentValues.put("requestNumberUnit",1);
        contentValues.put("donationDone","NO");
        contentValues.put("donationAccepted","NO");
       if( db.insertData("donationrequest",contentValues))
       { Toast.makeText(donationRequests.this,"The Request was Created",Toast.LENGTH_LONG).show();}

        }catch (Exception e) {
            AlertDialog.Builder alert = new AlertDialog.Builder(donationRequests.this);
            alert.setMessage(e.getMessage())
                    .setIcon(android.R.drawable.stat_notify_error)
                    .setTitle("Alert").show();
        }




    }

    private class listAdapter extends BaseAdapter{
        public ArrayList<donor_post> listDataAdpater;
        public listAdapter (ArrayList<donor_post> listDataAdpater) {
            this.listDataAdpater = listDataAdpater;
        }
        @Override
        public int getCount() {
            return listDataAdpater.size();
        }

        @Override
        public Object getItem(int position) {
            return null;
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            LayoutInflater mInflater = getLayoutInflater();
            View myView = mInflater.inflate(R.layout.donation_donor_lsit_items, null);

            final donor_post s = listDataAdpater.get(position);

            EditText donorData=(EditText)myView.findViewById(R.id.editTxtDonorData);
            Button btnSend=(Button)myView.findViewById(R.id.donationBtnSend);
            String d=s.doID+" / "+s.doName+" / "+ s.doBloodType+"\n"+s.doHelthStatus+"\n"+s.doCity+" / "+s.doGender;
            donorData.setText(d);
            btnSend.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                        donorID = s.doID;
                        saveDonation();

                }
            });
            return myView;
        }
    }

}
package com.example.IMBDS;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class bloodBankDataBase extends SQLiteOpenHelper {
    public static final String dbName="bloodBankDB.db";

    public static final int dbVersion=4;


    public bloodBankDataBase(@Nullable Context context){
        super(context, dbName, null, dbVersion);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE IF NOT EXISTS hospital(hospitalID INTEGER PRIMARY KEY AUTOINCREMENT,hospitalName TEXT,hospitalCity TEXT,neighborhood TEXT,	street TEXT,phone TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS donor(donorID INTEGER PRIMARY KEY,donorName TEXT,bloodType TEXT,donorPhone TEXT,donorCity TEXT, helthStatus TEXT,donorEmail TEXT, donorGender TEXT, donorPass TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS doctor(doctorlID INTEGER,doctorName TEXT,doctorPhone TEXT,doctorEmail TEXT,doctorHospital INTEGER,doctorGender TEXT,doctorCity TEXT,doctorPass TEXT,PRIMARY key(doctorlID),FOREIGN KEY (doctorHospital) REFERENCES hospital(hospitalID))");
        db.execSQL("CREATE TABLE IF NOT EXISTS reception(receptionID INTEGER ,receptionName TEXT,receptionPhone TEXT,receptionEmail TEXT,receptionHospital INTEGER,receptionGender TEXT,receptionPass TEXT,PRIMARY KEY (receptionID),FOREIGN KEY (receptionHospital)REFERENCES hospital(hospitalID))");
        db.execSQL("CREATE TABLE IF NOT EXISTS bloodBank(bbID INTEGER PRIMARY KEY,patientID INTEGER,bloodType TEXT,numberOfUnit INTEGER,hospitalID INTEGER,FOREIGN KEY (hospitalID) REFERENCES hospital(hospitalID))");
        db.execSQL("CREATE TABLE IF NOT EXISTS patient(patientID INTEGER PRIMARY KEY,patientName TEXT,bloodType TEXT,patientHospital TEXT,patientGender TEXT,patientPhone TEXT,FOREIGN key (patientHospital)REFERENCES hospital(hospitalID))");
        db.execSQL("CREATE TABLE IF NOT EXISTS donationrequest(requestID INTEGER PRIMARY KEY,donorID INTEGER,requestHospital INTEGER,requestPatient INTEGER,requestBloodType TEXT,requestStatus TEXT,requestNumberUnit INTEGER,donationDone TEXT,donationAccepted Text,FOREIGN KEY (requestHospital)REFERENCES hospital(hospitalID),FOREIGN KEY (donorID)REFERENCES donor(donorID),FOREIGN KEY (requestPatient)REFERENCES patient(patientID))");


    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS donor");
        db.execSQL("DROP TABLE IF EXISTS hospital");
        db.execSQL("DROP TABLE IF EXISTS doctor");
        db.execSQL("DROP TABLE IF EXISTS patient");
        db.execSQL("DROP TABLE IF EXISTS reception");
        db.execSQL("DROP TABLE IF EXISTS bloodBank");
        db.execSQL("DROP TABLE IF EXISTS donationrequest");
        onCreate(db);
        db.execSQL("INSERT INTO \"hospital\" (\"hospitalID\",\"hospitalName\",\"hospitalCity\",\"neighborhood\",\"street\",\"phone\") VALUES (2,'Hospital1','Tabuk','N1','S1','0111111111')");
        db.execSQL("INSERT INTO \"hospital\" (\"hospitalID\",\"hospitalName\",\"hospitalCity\",\"neighborhood\",\"street\",\"phone\") VALUES (3,'Hospital2','Madina','N1','S1','0122222222')");
    }
//================insert data to table============================================================
    public boolean insertData (String TableName,ContentValues values)//add new donor to donor table
    {
        SQLiteDatabase db = this.getWritableDatabase();
        boolean saveStatus=false;

        try
        {
            db.insert(TableName, null, values);
            saveStatus=true;
        }
        catch (Exception ex)
        {
            saveStatus=false;
        }
        return saveStatus;
    }
    public boolean updateData(String tableName,ContentValues values,String where, String xID)//edit donor data
    {
        SQLiteDatabase db=this.getWritableDatabase();
        db.update(tableName,values,where+"=?",new String[]{xID});
      return true;
    }
    public boolean deleteDonor(int donorID)//delete donor profile
    {
        return true;
    }

    public int getHospitalId(String hName)
    {
        SQLiteDatabase db=this.getReadableDatabase();
        Cursor a=db.rawQuery("select hospitalID from hospital where hospitalName=?",new String[]{hName});
        a.moveToFirst();
        int hid=Integer.parseInt( a.getString(a.getColumnIndex("hospitalID")));
        return  hid;
    }


    //=====================log in ====================================

    public Cursor loginDonor(String phone,String pass)
    {
       SQLiteDatabase db=this.getReadableDatabase();
        Cursor res;
        res=db.rawQuery("SELECT * FROM donor WHERE donorPhone=? AND donorPass=?",new String[]{phone,pass});
        return res;
    }
    public Cursor loginDoctor(String phone,String pass)
    {
        SQLiteDatabase db=this.getReadableDatabase();
        Cursor res;
        res=db.rawQuery("SELECT * FROM doctor WHERE doctorPhone=? AND doctorPass=?",new String[]{phone,pass});
        return res;
    }
    public Cursor loginReception(String phone,String pass)
    {
        SQLiteDatabase db=this.getReadableDatabase();
        Cursor res;
        res=db.rawQuery("SELECT * FROM reception WHERE receptionPhone=? AND receptionPass=?",new String[]{phone,pass});
        return res;
    }

    public Cursor getDonorAccepted(String bloodType,String city)
    {
        SQLiteDatabase db=this.getReadableDatabase();
        Cursor a=db.rawQuery("SELECT * FROM donor WHERE donorCity=? AND bloodType=?",new String[]{city,bloodType});
        return a;
    }

    public Cursor getData(String Sql)
    {
        SQLiteDatabase db=this.getReadableDatabase();
        Cursor a=db.rawQuery(Sql,null);
        return a;
    }
    public Cursor getData(String Sql,String condition)
    {
        SQLiteDatabase db=this.getReadableDatabase();
        Cursor a=db.rawQuery(Sql,new String[]{condition});
        return a;
    }
    public String getStringData(String Sql,String condition,String columnName)
    {
        SQLiteDatabase db=this.getReadableDatabase();
        Cursor a=db.rawQuery(Sql,new String[]{condition});
        a.moveToFirst();
        String s=a.getString(a.getColumnIndex(columnName));
        return s;
    }
    public Cursor getPatientBank(String hospital,String patientID)
    {
        SQLiteDatabase db=this.getReadableDatabase();
        Cursor a=db.rawQuery("SELECT patient.patientName,bloodBank.bloodType,sum(bloodBank.numberOfUnit) FROM patient,bloodBank,hospital WHERE bloodBank.patientID=patient.patientID AND bloodBank.hospitalID=hospital.hospitalID AND bloodBank.hospitalID=? AND patient.patientID=? GROUP BY patient.patientName, bloodBank.bloodType",new String[]{hospital,patientID});
        return a;
    }
}

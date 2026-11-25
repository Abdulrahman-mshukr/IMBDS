package com.example.IMBDS;

public class donorRequestList {
    public String donationID;
    public String city;
    public String hospital;
    public String donationStatus;
    public String patient;
    //select donationrequest.requestID,hospital.hospitalName,hospital.hospitalCity,patient.patientName,donationrequest.requestStatus from patient,donationrequest,hospital WHERE donationrequest.donationAccepted="NO" And donationrequest.requestHospital=hospital.hospitalID And donationrequest.donorID=123456789
    public donorRequestList(String donationID,String city,String hospital,String donationStatus,String patient)
    {
        this.donationID=donationID;
        this.city=city;
        this.hospital=hospital;
        this.donationStatus=donationStatus;
        this.patient=patient;
    }
}

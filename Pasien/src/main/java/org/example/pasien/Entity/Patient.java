package org.example.pasien.Entity;

public class Patient {
    private String patientId;
    private String patientName;
    private String patientPhoneNum;
    private String patientAddress;
    private Integer patientHeight;
    private Integer patientWeight;
    private Integer patientAge;
    private String patientEmail;

    public Patient(String patientId, String patientName, String patientPhoneNum, String patientAddress, Integer patientHeight, Integer patientWeight, Integer patientAge, String patientEmail) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.patientPhoneNum = patientPhoneNum;
        this.patientAddress = patientAddress;
        this.patientHeight = patientHeight;
        this.patientWeight = patientWeight;
        this.patientAge = patientAge;
        this.patientEmail = patientEmail;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPatientPhoneNum() {
        return patientPhoneNum;
    }

    public void setPatientPhoneNum(String patientPhoneNum) {
        this.patientPhoneNum = patientPhoneNum;
    }

    public String getPatientAddress() {
        return patientAddress;
    }

    public void setPatientAddress(String patientAddress) {
        this.patientAddress = patientAddress;
    }

    public Integer getPatientHeight() {
        return patientHeight;
    }

    public void setPatientHeight(Integer patientHeight) {
        this.patientHeight = patientHeight;
    }

    public Integer getPatientWeight() {
        return patientWeight;
    }

    public void setPatientWeight(Integer patientWeight) {
        this.patientWeight = patientWeight;
    }

    public Integer getPatientAge() {
        return patientAge;
    }

    public void setPatientAge(Integer patientAge) {
        this.patientAge = patientAge;
    }

    public String getPatientEmail() {
        return patientEmail;
    }

    public void setPatientEmail(String patientEmail) {
        this.patientEmail = patientEmail;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "patientId='" + patientId + '\'' +
                ", patientName='" + patientName + '\'' +
                ", patientPhoneNum='" + patientPhoneNum + '\'' +
                ", patientAddress='" + patientAddress + '\'' +
                ", patientHeight=" + patientHeight +
                ", patientWeight=" + patientWeight +
                ", patientAge=" + patientAge +
                ", patientEmail='" + patientEmail + '\'' +
                '}';
    }
}

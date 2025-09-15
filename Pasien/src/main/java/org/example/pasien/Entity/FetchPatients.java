package org.example.pasien.Entity;
import lombok.*;

@Data
public class FetchPatients {
    private String patientId;
    private String patientName;
    private String patientPhoneNum;
    private String patientAddress;
    private Integer patientHeight;
    private Integer patientWeight;
    private Integer patientAge;
    private String patientEmail;
}

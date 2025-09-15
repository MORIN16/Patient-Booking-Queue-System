package org.example.pasien.Entity;

import java.util.Date;

public class Queue {
    private int queueId;
    private String patientId;
    private Date queueDate;
    private String status;
    private String queueType;

    public Queue() {}

    public Queue(int queueId, String patientId, Date queueDate, String status, String queueType) {
        this.queueId = queueId;
        this.patientId = patientId;
        this.queueDate = queueDate;
        this.status = status;
        this.queueType = queueType;
    }

    public int getQueueId() {
        return queueId;
    }

    public void setQueueId(int queueId) {
        this.queueId = queueId;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public Date getQueueDate() {
        return queueDate;
    }

    public void setQueueDate(Date queueDate) {
        this.queueDate = queueDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getQueueType() {
        return queueType;
    }

    public void setQueueType(String queueType) {
        this.queueType = queueType;
    }

    @Override
    public String toString() {
        return "Queue{" +
                "queueId=" + queueId +
                ", patientId='" + patientId + '\'' +
                ", queueDate=" + queueDate +
                ", status='" + status + '\'' +
                ", queueType='" + queueType + '\'' +
                '}';
    }
}

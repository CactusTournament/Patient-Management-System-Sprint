package com.patientmanagement;

public class Patient {

    private final int id;
    private final String name;
    private final String reasonForVisit;

    public Patient(int id, String name, String reasonForVisit) {
        this.id = id;
        this.name = name;
        this.reasonForVisit = reasonForVisit;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getReasonForVisit() {
        return reasonForVisit;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", reasonForVisit='" + reasonForVisit + '\'' +
                '}';
    }
}
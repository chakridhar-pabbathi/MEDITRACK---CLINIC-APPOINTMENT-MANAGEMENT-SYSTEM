package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.constants.Specialization;
import com.airtribe.meditrack.exception.InvalidDataException;

/**
 * Doctor entity extending Person.
 */
public class Doctor extends Person {
    private Specialization specialization;
    private double consultationFee;
    private String availability; // Simple string for now (e.g., "Mon-Fri 9-5")

    public Doctor(long id, String name, int age, String gender, String phone, String email,
            Specialization specialization, double consultationFee, String availability) throws InvalidDataException {
        super(id, name, age, gender, phone, email);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.availability = availability;
    }

    public Specialization getSpecialization() {
        return specialization;
    }

    public void setSpecialization(Specialization specialization) {
        this.specialization = specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

    @Override
    public String toString() {
        return "Doctor [" + super.toString() + ", Specialization: " + specialization + ", Fee: " + consultationFee
                + "]";
    }

    public String toCSV() {
        return id + "," + name + "," + age + "," + gender + "," + phone + "," + (email == null ? "" : email) + ","
                + specialization + "," + consultationFee + "," + availability;
    }

    public static Doctor fromCSV(String csvLine) throws Exception {
        String[] data = csvLine.split(",");
        // id,name,age,gender,phone,email,spec,fee,avail
        return new Doctor(
                Long.parseLong(data[0]),
                data[1],
                Integer.parseInt(data[2]),
                data[3],
                data[4],
                data[5].isEmpty() ? null : data[5],
                Specialization.valueOf(data[6]),
                Double.parseDouble(data[7]),
                data[8]);
    }
}

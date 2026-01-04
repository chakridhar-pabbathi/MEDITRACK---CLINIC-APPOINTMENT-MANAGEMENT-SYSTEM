package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.constants.AppointmentStatus;
import java.time.LocalDateTime;

/**
 * Appointment entity. Implements Cloneable.
 */
public class Appointment extends MedicalEntity implements Cloneable {
    private long doctorId;
    private long patientId;
    private LocalDateTime dateTime;
    private AppointmentStatus status;

    public Appointment(long id, long doctorId, long patientId, LocalDateTime dateTime) {
        super(id);
        this.doctorId = doctorId;
        this.patientId = patientId;
        this.dateTime = dateTime;
        this.status = AppointmentStatus.PENDING;
    }

    public long getDoctorId() {
        return doctorId;
    }

    public long getPatientId() {
        return patientId;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    @Override
    public Appointment clone() {
        try {
            return (Appointment) super.clone();
            // LocalDateTime is immutable, so shallow copy is fine for it.
            // primitives are copied by value.
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    @Override
    public String toString() {
        return "Appointment [ID: " + id + ", DocID: " + doctorId + ", PatID: " + patientId
                + ", Date: " + dateTime + ", Status: " + status + "]";
    }

    public String toCSV() {
        return id + "," + doctorId + "," + patientId + "," + dateTime + "," + status;
    }

    public static Appointment fromCSV(String csvLine) {
        String[] data = csvLine.split(",");
        Appointment appt = new Appointment(
                Long.parseLong(data[0]),
                Long.parseLong(data[1]),
                Long.parseLong(data[2]),
                LocalDateTime.parse(data[3]));
        appt.setStatus(AppointmentStatus.valueOf(data[4]));
        return appt;
    }
}

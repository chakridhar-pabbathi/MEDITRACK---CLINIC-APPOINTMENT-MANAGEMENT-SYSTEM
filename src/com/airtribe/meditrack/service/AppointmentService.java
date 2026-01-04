package com.airtribe.meditrack.service;

import com.airtribe.meditrack.constants.AppointmentStatus;
import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.Bill;
import com.airtribe.meditrack.entity.BillSummary;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.util.CSVUtil;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class AppointmentService {
    private final DataStore<Appointment> appointmentStore;

    public AppointmentService() {
        this.appointmentStore = new DataStore<>();
    }

    public Appointment bookAppointment(long doctorId, long patientId, LocalDateTime dateTime) {
        long id = IdGenerator.getInstance().generateAppointmentId();
        Appointment appointment = new Appointment(id, doctorId, patientId, dateTime);
        appointmentStore.add(id, appointment);
        return appointment;
    }

    public Appointment getAppointment(long id) throws AppointmentNotFoundException {
        return appointmentStore.get(id)
                .orElseThrow(() -> new AppointmentNotFoundException("Appointment with ID " + id + " not found."));
    }

    public List<Appointment> getAllAppointments() {
        return appointmentStore.getAll();
    }

    public void cancelAppointment(long id) throws AppointmentNotFoundException {
        Appointment appt = getAppointment(id);
        appt.setStatus(AppointmentStatus.CANCELLED);
    }

    public BillSummary generateBill(long appointmentId, double consultationFee, String patientName)
            throws AppointmentNotFoundException {
        Appointment appt = getAppointment(appointmentId);
        Bill bill = new Bill(appt.getId(), appt.getId(), consultationFee); // Bill ID matches Appt ID for simplicity
        // Could add medication cost here
        appt.setStatus(AppointmentStatus.COMPLETED);
        return bill.generateSummary(patientName);
    }

    public List<Appointment> getAppointmentsForDoctor(long doctorId) {
        return appointmentStore.getAll().stream()
                .filter(a -> a.getDoctorId() == doctorId)
                .collect(Collectors.toList());
    }

    public void saveToFile() {
        List<String> lines = appointmentStore.getAll().stream()
                .map(Appointment::toCSV)
                .collect(Collectors.toList());
        try {
            CSVUtil.writeLines(Constants.APPOINTMENT_FILE_PATH, lines);
            System.out.println("Appointments saved to " + Constants.APPOINTMENT_FILE_PATH);
        } catch (IOException e) {
            System.err.println("Error saving appointments: " + e.getMessage());
        }
    }

    public void loadFromFile() {
        try {
            List<String> lines = CSVUtil.readLines(Constants.APPOINTMENT_FILE_PATH);
            for (String line : lines) {
                try {
                    Appointment a = Appointment.fromCSV(line);
                    appointmentStore.add(a.getId(), a);
                } catch (Exception e) {
                    System.err.println("Skipping invalid appointment record: " + line);
                }
            }
            System.out.println("Appointments loaded: " + appointmentStore.getAll().size());
        } catch (IOException e) {
            System.out.println("No existing appointment data found.");
        }
    }
}

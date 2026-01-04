package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.exception.InvalidDataException;
import java.util.ArrayList;
import java.util.List;

/**
 * Patient entity. Implements Cloneable to demonstrate Deep Copy.
 */
public class Patient extends Person implements Cloneable {
    private List<String> medicalHistory; // A list of previous ailments

    public Patient(long id, String name, int age, String gender, String phone, String email)
            throws InvalidDataException {
        super(id, name, age, gender, phone, email);
        this.medicalHistory = new ArrayList<>();
    }

    public List<String> getMedicalHistory() {
        return medicalHistory;
    }

    public void addMedicalHistory(String record) {
        this.medicalHistory.add(record);
    }

    // Demonstrate Deep Copy
    @Override
    public Patient clone() {
        try {
            Patient cloned = (Patient) super.clone();
            // Deep copy of the mutable list
            cloned.medicalHistory = new ArrayList<>(this.medicalHistory);
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(); // Should not happen
        }
    }

    @Override
    public String toString() {
        return "Patient [" + super.toString() + ", History: " + medicalHistory + "]";
    }

    public String toCSV() {
        // Simple serialization of list with semicolon separation
        String historyStr = String.join(";", medicalHistory);
        return id + "," + name + "," + age + "," + gender + "," + phone + "," + (email == null ? "" : email) + ","
                + historyStr;
    }

    public static Patient fromCSV(String csvLine) throws Exception {
        String[] parts = csvLine.split(",", -1); // -1 to keep empty strings
        Patient p = new Patient(
                Long.parseLong(parts[0]),
                parts[1],
                Integer.parseInt(parts[2]),
                parts[3],
                parts[4],
                parts[5].isEmpty() ? null : parts[5]);
        if (parts.length > 6 && !parts[6].isEmpty()) {
            String[] history = parts[6].split(";");
            for (String h : history) {
                p.addMedicalHistory(h);
            }
        }
        return p;
    }
}

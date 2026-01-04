package com.airtribe.meditrack.constants;

public class Constants {
    // Tax rate for billing (e.g., 5%)
    public static final double TAX_RATE = 0.05;

    // File paths for persistence
    public static final String DOCTOR_FILE_PATH = "data/doctors.csv";
    public static final String PATIENT_FILE_PATH = "data/patients.csv";
    public static final String APPOINTMENT_FILE_PATH = "data/appointments.csv";

    // Application level constants
    public static final String APP_NAME = "MediTrack";
    public static final String CURRENCY_SYMBOL = "$";

    // Prevent instantiation
    private Constants() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

package com.airtribe.meditrack.util;

import java.util.concurrent.atomic.AtomicLong;

/**
 * Singleton class to generate unique IDs for entities.
 * Demonstrates Singleton pattern and Atomic variables for thread safety.
 */
public class IdGenerator {
    private static IdGenerator instance;
    private final AtomicLong doctorIdCounter;
    private final AtomicLong patientIdCounter;
    private final AtomicLong appointmentIdCounter;

    private IdGenerator() {
        // Private constructor to prevent instantiation
        doctorIdCounter = new AtomicLong(1);
        patientIdCounter = new AtomicLong(1);
        appointmentIdCounter = new AtomicLong(1);
    }

    public static synchronized IdGenerator getInstance() {
        if (instance == null) {
            instance = new IdGenerator();
        }
        return instance;
    }

    public long generateDoctorId() {
        return doctorIdCounter.getAndIncrement();
    }

    public long generatePatientId() {
        return patientIdCounter.getAndIncrement();
    }

    public long generateAppointmentId() {
        return appointmentIdCounter.getAndIncrement();
    }
}

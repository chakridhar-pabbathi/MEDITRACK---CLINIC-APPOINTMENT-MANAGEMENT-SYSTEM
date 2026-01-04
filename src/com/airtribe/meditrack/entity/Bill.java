package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.interfaces.Payable;

public class Bill extends MedicalEntity implements Payable {
    private long appointmentId;
    private double consultationFee;
    private double medicationCost; // Extra costs

    public Bill(long id, long appointmentId, double consultationFee) {
        super(id);
        this.appointmentId = appointmentId;
        this.consultationFee = consultationFee;
        this.medicationCost = 0.0;
    }

    public void setMedicationCost(double medicationCost) {
        this.medicationCost = medicationCost;
    }

    @Override
    public double getPayableAmount() {
        double subtotal = consultationFee + medicationCost;
        return subtotal + (subtotal * Constants.TAX_RATE);
    }

    public BillSummary generateSummary(String patientName) {
        return new BillSummary(this.id, patientName, getPayableAmount(), java.time.LocalDate.now().toString());
    }

    @Override
    public String toString() {
        return "Bill [ID=" + id + ", ApptID=" + appointmentId + ", Total=" + String.format("%.2f", getPayableAmount())
                + "]";
    }
}

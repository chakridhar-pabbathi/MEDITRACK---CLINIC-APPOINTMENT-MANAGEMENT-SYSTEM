package com.airtribe.meditrack.entity;

/**
 * Immutable final class for Bill Summary.
 * Demonstrates Immutability.
 */
public final class BillSummary {
    private final long billId;
    private final String patientName;
    private final double totalAmount;
    private final String date;

    public BillSummary(long billId, String patientName, double totalAmount, String date) {
        this.billId = billId;
        this.patientName = patientName;
        this.totalAmount = totalAmount;
        this.date = date;
    }

    public long getBillId() {
        return billId;
    }

    public String getPatientName() {
        return patientName;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "BillSummary [ID=" + billId + ", Patient=" + patientName +
                ", Total=" + totalAmount + ", Date=" + date + "]";
    }
}

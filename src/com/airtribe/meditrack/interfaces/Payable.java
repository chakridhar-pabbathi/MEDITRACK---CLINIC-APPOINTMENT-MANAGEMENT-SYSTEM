package com.airtribe.meditrack.interfaces;

/**
 * Interface for entities dealing with payment calculation.
 */
public interface Payable {
    /**
     * Calculate payable amount.
     * 
     * @return the amount to be paid
     */
    double getPayableAmount();
}

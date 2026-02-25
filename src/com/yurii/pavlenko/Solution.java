package com.yurii.pavlenko;

/**
 * Report system simulation for practicing multi-level Stack Trace analysis.
 */
public class Solution {

    public static void main(String[] args) {
        // Entry point: Starting the reporting process
        calculateReportData();
    }

    /**
     * Intermediate method that prepares data for calculation.
     */
    public static void calculateReportData() {
        // Delegating numerical processing to a specialized method
        processRawNumbers();
    }

    /**
     * Low-level method where actual calculations occur.
     */
    public static void processRawNumbers() {
        // Intentional division by zero to trigger a system-wide failure
        int baseValue = 100;
        int divisor = 0;
        int result = baseValue / divisor;

        System.out.println("Processing result: " + result);
    }
}
package com.example.loancalculator;

/**
 * LoanCalculator class handles all loan-related calculations
 * including EMI, total amount, and total interest calculations
 */
public class LoanCalculator {
    
    /**
     * Calculate EMI (Equated Monthly Installment)
     * @param principal Loan amount
     * @param annualRate Annual interest rate in percentage
     * @param tenureMonths Loan tenure in months
     * @return Monthly EMI amount
     */
    public static double calculateEMI(double principal, double annualRate, int tenureMonths) {
        if (principal <= 0 || annualRate <= 0 || tenureMonths <= 0) {
            return 0;
        }
        
        // Convert annual rate to monthly rate
        double monthlyRate = annualRate / (12 * 100);
        
        // EMI = P * r * (1 + r)^n / ((1 + r)^n - 1)
        double emi = principal * monthlyRate * Math.pow(1 + monthlyRate, tenureMonths) 
                     / (Math.pow(1 + monthlyRate, tenureMonths) - 1);
        
        return Math.round(emi * 100.0) / 100.0; // Round to 2 decimal places
    }
    
    /**
     * Calculate total amount payable
     * @param emi Monthly EMI
     * @param tenureMonths Loan tenure in months
     * @return Total amount payable
     */
    public static double calculateTotalAmount(double emi, int tenureMonths) {
        return Math.round(emi * tenureMonths * 100.0) / 100.0;
    }
    
    /**
     * Calculate total interest payable
     * @param totalAmount Total amount payable
     * @param principal Original loan amount
     * @return Total interest amount
     */
    public static double calculateTotalInterest(double totalAmount, double principal) {
        return Math.round((totalAmount - principal) * 100.0) / 100.0;
    }
    
    /**
     * Get interest rate based on loan category and profile
     * Based on the Excel data provided
     */
    public static double getInterestRate(String loanType, String profile, String cibilScore, String ticketSize) {
        // Default rates based on the Excel data shown
        if ("Home Loan".equals(loanType) && "Salaried".equals(profile)) {
            // Parse CIBIL score range
            if (cibilScore.contains("<785")) {
                // For ticket size >15-20 Lacs and CIBIL <785
                if (ticketSize.contains("15-20")) {
                    return 11.45; // RM Rate
                }
            }
        }
        
        // Default rate if no specific match
        return 10.5;
    }
    
    /**
     * Validate loan inputs
     */
    public static class ValidationResult {
        public boolean isValid;
        public String errorMessage;
        
        public ValidationResult(boolean isValid, String errorMessage) {
            this.isValid = isValid;
            this.errorMessage = errorMessage;
        }
    }
    
    public static ValidationResult validateInputs(double principal, double rate, int tenure) {
        if (principal <= 0) {
            return new ValidationResult(false, "Loan amount must be greater than 0");
        }
        if (principal > 10000000) { // 1 Crore limit
            return new ValidationResult(false, "Loan amount cannot exceed ₹1 Crore");
        }
        if (rate <= 0 || rate > 50) {
            return new ValidationResult(false, "Interest rate must be between 0.1% and 50%");
        }
        if (tenure <= 0 || tenure > 360) { // 30 years max
            return new ValidationResult(false, "Loan tenure must be between 1 and 360 months");
        }
        
        return new ValidationResult(true, "");
    }
}
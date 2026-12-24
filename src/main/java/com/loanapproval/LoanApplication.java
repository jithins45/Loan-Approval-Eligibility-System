package com.loanapproval;

/**
 * Stores the details of the loan requested by an applicant.
 * Student 1 - Project overview and input module.
 */
public class LoanApplication {

    private final double requestedLoanAmount;

    public LoanApplication(double requestedLoanAmount) {
        this.requestedLoanAmount = requestedLoanAmount;
    }

    public double getRequestedLoanAmount() {
        return requestedLoanAmount;
    }

    @Override
    public String toString() {
        return "LoanApplication{"
                + "requestedLoanAmount=" + requestedLoanAmount
                + '}';
    }
}

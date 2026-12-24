package com.loanapproval;

/**
 * Contains the business logic of the Loan Approval Eligibility System.
 *
 * The applicant is checked against predefined educational rules in a fixed
 * order. The first failed rule gives a NO decision with its reason. If every
 * rule passes, the decision is YES.
 *
 * Student 2 - Eligibility logic and system design.
 */
public class LoanEligibilityService {

    public static final int MIN_AGE = 21;
    public static final int MAX_AGE = 60;
    public static final double MIN_MONTHLY_INCOME = 25000;
    public static final int MIN_CREDIT_SCORE = 700;
    public static final double MAX_EMI_PERCENT_OF_INCOME = 0.40;
    public static final double MAX_LOAN_MULTIPLE_OF_MONTHLY_INCOME = 20;

    /**
     * Checks whether an applicant is eligible for the requested loan.
     *
     * @param applicant       applicant personal and financial details
     * @param loanApplication requested loan details
     * @return YES with a success message, or NO with the reason for rejection
     */
    public String checkEligibility(Applicant applicant,
                                   LoanApplication loanApplication) {
        if (applicant == null || loanApplication == null
                || applicant.getAge() <= 0
                || applicant.getMonthlyIncome() <= 0
                || applicant.getCreditScore() < 300
                || applicant.getCreditScore() > 900
                || applicant.getExistingMonthlyEmi() < 0
                || loanApplication.getRequestedLoanAmount() <= 0) {
            return "NO - Invalid input details";
        }

        if (applicant.getAge() < MIN_AGE || applicant.getAge() > MAX_AGE) {
            return "NO - Age must be between 21 and 60 years";
        }

        if (applicant.getMonthlyIncome() < MIN_MONTHLY_INCOME) {
            return "NO - Insufficient monthly income";
        }

        if (applicant.getCreditScore() < MIN_CREDIT_SCORE) {
            return "NO - Credit score below 700";
        }

        double maximumAllowedEmi =
                applicant.getMonthlyIncome() * MAX_EMI_PERCENT_OF_INCOME;
        if (applicant.getExistingMonthlyEmi() > maximumAllowedEmi) {
            return "NO - Existing EMI exceeds 40% of monthly income";
        }

        double maximumAllowedLoan = applicant.getMonthlyIncome()
                * MAX_LOAN_MULTIPLE_OF_MONTHLY_INCOME;
        if (loanApplication.getRequestedLoanAmount() > maximumAllowedLoan) {
            return "NO - Requested loan amount exceeds 20 times monthly income";
        }

        return "YES - Eligible for loan";
    }

    /**
     * Convenience method when only a true/false answer is needed.
     */
    public boolean isEligible(Applicant applicant,
                              LoanApplication loanApplication) {
        return checkEligibility(applicant, loanApplication).startsWith("YES");
    }
}

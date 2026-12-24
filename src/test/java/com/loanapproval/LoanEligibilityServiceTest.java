package com.loanapproval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the loan eligibility rules.
 * Student 3 - Testing, Maven and GitHub Actions.
 */
class LoanEligibilityServiceTest {

    private LoanEligibilityService service;

    @BeforeEach
    void setUp() {
        service = new LoanEligibilityService();
    }

    @Test
    void eligibleApplicantShouldGetYes() {
        Applicant applicant = new Applicant(28, 50000, 750, 5000);
        LoanApplication loan = new LoanApplication(500000);

        assertEquals("YES - Eligible for loan",
                service.checkEligibility(applicant, loan));
        assertTrue(service.isEligible(applicant, loan));
    }

    @Test
    void lowIncomeApplicantShouldGetNo() {
        Applicant applicant = new Applicant(28, 15000, 750, 2000);
        LoanApplication loan = new LoanApplication(300000);

        assertEquals("NO - Insufficient monthly income",
                service.checkEligibility(applicant, loan));
        assertFalse(service.isEligible(applicant, loan));
    }

    @Test
    void underAgeApplicantShouldGetNo() {
        Applicant applicant = new Applicant(19, 50000, 750, 5000);
        LoanApplication loan = new LoanApplication(500000);

        assertEquals("NO - Age must be between 21 and 60 years",
                service.checkEligibility(applicant, loan));
    }

    @Test
    void overAgeApplicantShouldGetNo() {
        Applicant applicant = new Applicant(65, 50000, 750, 5000);
        LoanApplication loan = new LoanApplication(500000);

        assertEquals("NO - Age must be between 21 and 60 years",
                service.checkEligibility(applicant, loan));
    }

    @Test
    void lowCreditScoreApplicantShouldGetNo() {
        Applicant applicant = new Applicant(28, 50000, 650, 5000);
        LoanApplication loan = new LoanApplication(500000);

        assertEquals("NO - Credit score below 700",
                service.checkEligibility(applicant, loan));
    }

    @Test
    void highExistingEmiApplicantShouldGetNo() {
        Applicant applicant = new Applicant(28, 50000, 750, 25000);
        LoanApplication loan = new LoanApplication(500000);

        assertEquals("NO - Existing EMI exceeds 40% of monthly income",
                service.checkEligibility(applicant, loan));
    }

    @Test
    void veryHighLoanAmountShouldGetNo() {
        Applicant applicant = new Applicant(28, 50000, 750, 5000);
        LoanApplication loan = new LoanApplication(1100000);

        assertEquals(
                "NO - Requested loan amount exceeds 20 times monthly income",
                service.checkEligibility(applicant, loan));
    }

    @Test
    void boundaryValuesShouldGetYes() {
        // Age 21, income Rs.25,000, credit score 700,
        // EMI exactly 40% of income, loan exactly 20 times income.
        Applicant applicant = new Applicant(21, 25000, 700, 10000);
        LoanApplication loan = new LoanApplication(500000);

        assertEquals("YES - Eligible for loan",
                service.checkEligibility(applicant, loan));
    }

    @Test
    void invalidLoanAmountShouldGetNo() {
        Applicant applicant = new Applicant(28, 50000, 750, 5000);
        LoanApplication loan = new LoanApplication(0);

        assertEquals("NO - Invalid input details",
                service.checkEligibility(applicant, loan));
    }
}

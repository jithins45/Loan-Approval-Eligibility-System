package com.loanapproval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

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

    @Test
    void nullAndOutOfRangeInputsShouldGetNo() {
        Applicant validApplicant = new Applicant(28, 50000, 750, 5000);
        LoanApplication validLoan = new LoanApplication(500000);

        assertEquals("NO - Invalid input details",
                service.checkEligibility(null, validLoan));
        assertEquals("NO - Invalid input details",
                service.checkEligibility(validApplicant, null));
        assertEquals("NO - Invalid input details",
                service.checkEligibility(new Applicant(0, 50000, 750, 5000), validLoan));
        assertEquals("NO - Invalid input details",
                service.checkEligibility(new Applicant(28, 0, 750, 5000), validLoan));
        assertEquals("NO - Invalid input details",
                service.checkEligibility(new Applicant(28, 50000, 299, 5000), validLoan));
        assertEquals("NO - Invalid input details",
                service.checkEligibility(new Applicant(28, 50000, 901, 5000), validLoan));
        assertEquals("NO - Invalid input details",
                service.checkEligibility(new Applicant(28, 50000, 750, -1), validLoan));
    }

    @Test
    void modelToStringShouldIncludeFieldValues() {
        Applicant applicant = new Applicant(28, 50000, 750, 5000);
        LoanApplication loan = new LoanApplication(500000);

        assertTrue(applicant.toString().contains("age=28"));
        assertTrue(applicant.toString().contains("creditScore=750"));
        assertTrue(loan.toString().contains("requestedLoanAmount=500000.0"));
    }

    @Test
    void mainShouldPrintResultForValidInput() {
        String output = runMainWithInput("28\n50000\n750\n5000\n500000\n");
        assertTrue(output.contains("Result: YES - Eligible for loan"));
    }

    @Test
    void mainShouldHandleNonNumericInput() {
        String output = runMainWithInput("abc\n");
        assertTrue(output.contains("Result: NO - Invalid input details"));
    }

    private String runMainWithInput(String input) {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(captured, true, StandardCharsets.UTF_8));
            Main.main(new String[0]);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
        return captured.toString(StandardCharsets.UTF_8);
    }
}

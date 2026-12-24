package com.loanapproval;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Entry point of the Loan Approval Eligibility System.
 * Accepts applicant details and displays the YES/NO decision with a reason.
 * Student 1 - Project overview and input module.
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println(" Loan Approval Eligibility System");
        System.out.println("========================================");

        try {
            System.out.print("Enter age: ");
            int age = scanner.nextInt();

            System.out.print("Enter monthly income (Rs.): ");
            double monthlyIncome = scanner.nextDouble();

            System.out.print("Enter credit score (300-900): ");
            int creditScore = scanner.nextInt();

            System.out.print("Enter existing monthly EMI (Rs.): ");
            double existingMonthlyEmi = scanner.nextDouble();

            System.out.print("Enter requested loan amount (Rs.): ");
            double requestedLoanAmount = scanner.nextDouble();

            Applicant applicant = new Applicant(
                    age, monthlyIncome, creditScore, existingMonthlyEmi);
            LoanApplication loanApplication =
                    new LoanApplication(requestedLoanAmount);

            LoanEligibilityService service = new LoanEligibilityService();
            String result = service.checkEligibility(applicant, loanApplication);

            System.out.println();
            System.out.println("Result: " + result);
        } catch (InputMismatchException e) {
            System.out.println("Result: NO - Invalid input details");
            System.out.println("Please enter numbers only and try again.");
        } finally {
            scanner.close();
        }
    }
}

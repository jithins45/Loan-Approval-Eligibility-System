package com.loanapproval;

/**
 * Stores the personal and financial details of a loan applicant.
 * Student 1 - Project overview and input module.
 */
public class Applicant {

    private final int age;
    private final double monthlyIncome;
    private final int creditScore;
    private final double existingMonthlyEmi;

    public Applicant(int age, double monthlyIncome, int creditScore,
                     double existingMonthlyEmi) {
        this.age = age;
        this.monthlyIncome = monthlyIncome;
        this.creditScore = creditScore;
        this.existingMonthlyEmi = existingMonthlyEmi;
    }

    public int getAge() {
        return age;
    }

    public double getMonthlyIncome() {
        return monthlyIncome;
    }

    public int getCreditScore() {
        return creditScore;
    }

    public double getExistingMonthlyEmi() {
        return existingMonthlyEmi;
    }

    @Override
    public String toString() {
        return "Applicant{"
                + "age=" + age
                + ", monthlyIncome=" + monthlyIncome
                + ", creditScore=" + creditScore
                + ", existingMonthlyEmi=" + existingMonthlyEmi
                + '}';
    }
}

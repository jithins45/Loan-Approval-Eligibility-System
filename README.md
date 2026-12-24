# Loan Approval Eligibility System

**Loan Approval Eligibility System Using Java Maven with Jenkins and SonarQube Integration**

A Java-based system that checks whether a person qualifies for a loan based on
predefined financial and personal eligibility criteria. It produces a simple
**YES or NO** decision with a reason.

> These are sample educational rules, not actual bank lending criteria.

## Problem

Banks and financial institutions receive thousands of loan applications.
Manually checking age, income, credit score and existing financial commitments
takes time and can lead to inconsistent decisions. This system automates the
initial loan eligibility verification process.

## Inputs

1. Age
2. Monthly income
3. Credit score
4. Existing monthly EMI
5. Requested loan amount

## Eligibility rules

| Rule | Condition to pass |
|---|---|
| Age | Between 21 and 60 years |
| Monthly income | At least Rs. 25,000 |
| Credit score | At least 700 |
| Existing EMI | Not more than 40% of monthly income |
| Loan amount | Not more than 20 times monthly income |

If any rule fails, the result is **NO** with the reason. If all rules pass,
the result is **YES - Eligible for loan**.

## Sample cases

### Eligible applicant

| Input | Value |
|---|---|
| Age | 28 |
| Monthly income | Rs. 50,000 |
| Credit score | 750 |
| Existing EMI | Rs. 5,000 |
| Loan amount | Rs. 5,00,000 |
| **Result** | **YES - Eligible for loan** |

### Ineligible applicant

| Input | Value |
|---|---|
| Age | 28 |
| Monthly income | Rs. 15,000 |
| Credit score | 750 |
| Existing EMI | Rs. 2,000 |
| Loan amount | Rs. 3,00,000 |
| **Result** | **NO - Insufficient monthly income** |

## Technologies used

| Technology | Purpose |
|---|---|
| Java 17 | Application logic |
| Maven | Build and dependency management |
| JUnit 5 | Unit testing |
| Git and GitHub | Version control and repository |
| GitHub Actions | Automated build and testing on push |
| Jenkins | CI/CD pipeline automation |
| SonarQube | Code quality and static analysis |
| Docker (optional) | Containerise the application |

## Project structure

```text
loan-approval-eligibility-system/
|-- pom.xml
|-- Jenkinsfile
|-- sonar-project.properties
|-- Dockerfile
|-- .github/workflows/maven.yml
|-- docs/
|   |-- student-1-overview-and-input-module.md
|   |-- student-2-eligibility-logic.md
|   |-- student-3-testing-and-ci.md
|   `-- student-4-jenkins-sonarqube.md
`-- src/
    |-- main/java/com/loanapproval/
    |   |-- Applicant.java
    |   |-- LoanApplication.java
    |   |-- LoanEligibilityService.java
    |   `-- Main.java
    `-- test/java/com/loanapproval/
        `-- LoanEligibilityServiceTest.java
```

## How to run

Build and run tests:

```bash
mvn clean test
```

Run the application:

```bash
mvn clean package
java -jar target/loan-approval-eligibility-system-1.0-SNAPSHOT.jar
```

Optional Docker run (interactive, because the app asks for input):

```bash
docker build -t loan-approval-eligibility-system .
docker run -it loan-approval-eligibility-system
```

## DevOps pipeline

```text
GitHub -> Jenkins -> Maven Build -> JUnit Tests -> SonarQube Analysis -> Quality Gate
```

GitHub Actions also builds and tests the project automatically on every push
to the `main` branch.

## Team contribution

| Student | Contribution |
|---|---|
| Student 1 - @jithins45 | Project overview, README, `Applicant.java`, `LoanApplication.java`, `Main.java` |
| Student 2 - @LIKITH-AI | Eligibility logic in `LoanEligibilityService.java`, rules and system design |
| Student 3 - @malli-kr | `pom.xml`, JUnit tests, GitHub Actions workflow |
| Student 4 - @niharrk2006 | `Jenkinsfile`, SonarQube configuration, optional `Dockerfile` |

Add the team members' full names and roll numbers next to their GitHub usernames.

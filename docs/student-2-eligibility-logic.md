# Student 2 - Eligibility Logic and System Design

## My contribution

- Created `LoanEligibilityService.java`, the main business-logic class.
- Implemented the eligibility rules in a fixed order and returned NO with a clear reason for the first failed rule.

## Eligibility rules implemented

| Rule | Condition to pass |
|---|---|
| Age | 21 to 60 years |
| Monthly income | At least Rs.25,000 |
| Credit score | At least 700 |
| Existing EMI | Maximum 40% of monthly income |
| Loan amount | Maximum 20 times monthly income |

## Decision flow

```text
Enter details -> Validate input -> Check age -> Check income ->
Check credit score -> Check existing EMI -> Check loan amount ->
YES (all pass) or NO with reason (first failure)
```

## Files uploaded by me

- `src/main/java/com/loanapproval/LoanEligibilityService.java`
- `docs/student-2-eligibility-logic.md`

GitHub: @LIKITH-AI  Name: ______________________  Roll No.: ______________________

package lib.services.rules.impl;

import java.util.Optional;

import lib.models.Expense;
import lib.services.rules.ExpenseRule;
import lib.services.rules.Violation;

public class MaxAmountRule implements ExpenseRule {
    
    private final double maxAmount;

    public MaxAmountRule(double maxAmount) {
        this.maxAmount = maxAmount;
    }

    @Override
    public Optional<Violation> checkExpense(Expense expense) {
        if (expense.getAmountUsed() > maxAmount) {
            return Optional.of(Violation.createViolation("Expense " + expense.getExpenseId() + " amount exceeds maximum allowed: " + expense.getAmountUsed()));
        }
        return Optional.empty();
    }
    
}

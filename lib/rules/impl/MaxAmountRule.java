package lib.rules.impl;

import java.util.Optional;

import lib.models.Expense;
import lib.rules.ExpenseRule;
import lib.rules.Violation;

public class MaxAmountRule implements ExpenseRule {
    
    private final double maxAmount;

    public MaxAmountRule(double maxAmount) {
        this.maxAmount = maxAmount;
    }

    @Override
    public Optional<Violation> checkExpense(Expense expense) {
        if (expense.getAmountUsed() > maxAmount) {
            return Optional.of(Violation.createViolation("Expense amount exceeds maximum allowed: " + expense.getAmountUsed()));
        }
        return Optional.empty();
    }
    
}

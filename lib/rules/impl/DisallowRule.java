package lib.rules.impl;

import java.util.Optional;

import lib.models.Expense;
import lib.rules.ExpenseRule;
import lib.rules.Violation;

public class DisallowRule implements ExpenseRule {
    
    @Override
    public Optional<Violation> checkExpense(Expense expense) {
        return Optional.of(Violation.createViolation("Disallowed expense: " + expense.getExpenseType()));
    }
    
}

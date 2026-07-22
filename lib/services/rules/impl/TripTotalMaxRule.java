package lib.services.rules.impl;

import java.util.List;
import java.util.Optional;

import lib.models.Expense;
import lib.services.rules.TripRule;
import lib.services.rules.Violation;
import lib.utils.ExpenseUtils;

public class TripTotalMaxRule implements TripRule {

    private final double maxTotalAmount;

    public TripTotalMaxRule(double maxTotalAmount) {
        this.maxTotalAmount = maxTotalAmount;
    }

    @Override
    public Optional<Violation> checkTrip(String tripId, List<Expense> expenses) {       

        if (!ExpenseUtils.areExpensesofSameTrrip(expenses)) {
            return Optional.of(Violation.createViolation("Expenses do not belong to the same trip."));
        }
        
        double totalAmount = expenses.stream().mapToDouble(Expense::getAmountUsed).sum();
        if (totalAmount > maxTotalAmount) {
            return Optional.of(Violation.createViolation("Trip " + tripId + " total amount exceeds maximum allowed: " + totalAmount));
        }
        return Optional.empty();
    }
    
}

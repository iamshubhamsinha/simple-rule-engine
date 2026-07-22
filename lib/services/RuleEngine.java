package lib.services;

import java.util.List;
import java.util.Map;

import lib.models.Expense;
import lib.models.ExpenseType;
import lib.services.rules.ExpenseRule;
import lib.services.rules.TripRule;
import lib.services.rules.Violation;

public interface RuleEngine {

    List<Violation> evaluateRules(
        List<Expense> expenses, // List of expenses to evaluate
        Map<ExpenseType, List<ExpenseRule>> expenseRulesRegistry, // Map of expense type to corresponding rules
        List<ExpenseRule> allExpenseRulesRegistry, // List of all expense rules
        List<TripRule> tripRulesRegistry // List of trip rules
    );
    
}

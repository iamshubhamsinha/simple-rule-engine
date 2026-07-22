package lib.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import lib.models.Expense;
import lib.models.ExpenseType;
import lib.services.RuleEngine;
import lib.services.rules.ExpenseRule;
import lib.services.rules.TripRule;
import lib.services.rules.Violation;

public class SimpleRuleEngine implements RuleEngine {

    @Override
    public List<Violation> evaluateRules(List<Expense> expenses,
            Map<ExpenseType, List<ExpenseRule>> expenseRulesRegistry, List<ExpenseRule> allExpenseRulesRegistry,
            List<TripRule> tripRulesRegistry) {
                
                List<Violation> violations = new ArrayList<>();

                // Evaluate expense rules for each expense
                for (Expense expense : expenses) {
                    ExpenseType expenseType = expense.getExpenseType();
                    List<ExpenseRule> rulesForType = expenseRulesRegistry.get(expenseType);
                        evaluateExpenseAgainstRules(expense, rulesForType, violations);
                        evaluateExpenseAgainstRules(expense, allExpenseRulesRegistry, violations);
                }

                for(TripRule tripRule : tripRulesRegistry) {
                    tripRule.checkTrip(expenses.get(0).getTripId(), expenses).ifPresent(violations::add);
                }

                return violations;
    }

    private void evaluateExpenseAgainstRules(Expense expense, List<ExpenseRule> rules, List<Violation> violations) {
        for (ExpenseRule rule : rules) {
            rule.checkExpense(expense).ifPresent(violations::add);
        }
    }
    
}

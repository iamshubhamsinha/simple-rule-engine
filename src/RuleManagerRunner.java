import java.util.List;
import java.util.Map;

import lib.models.Expense;
import lib.models.ExpenseType;
import lib.registry.RuleRegistry;
import lib.services.RuleEngine;
import lib.services.rules.ExpenseRule;
import lib.services.rules.TripRule;
import lib.services.rules.Violation;

public class RuleManagerRunner {
    
    private final RuleEngine ruleEngine;

    public RuleManagerRunner(RuleEngine ruleEngine) {
        this.ruleEngine = ruleEngine;
    }

    public void execute(List<Expense> expense) {
        Map<ExpenseType, List<ExpenseRule>> expenseRulesRegistry = RuleRegistry.getExpenseRulesRegistry();
        List<ExpenseRule> allExpenseRulesRegistry = RuleRegistry.getAllExpenseRulesRegistry();
        List<TripRule> tripRulesRegistry = RuleRegistry.getAllTripRulesRegistry();

        List<Violation> violations = ruleEngine.evaluateRules(expense, expenseRulesRegistry, allExpenseRulesRegistry, tripRulesRegistry);

        for (Violation violation : violations) {
            System.out.println(violation.getMessage());
        }
    }

}

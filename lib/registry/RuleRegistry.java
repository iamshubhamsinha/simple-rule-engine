package lib.registry;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lib.models.ExpenseType;
import lib.rules.ExpenseRule;
import lib.rules.impl.DisallowRule;

public class RuleRegistry {

    public static void registerRules() {
        
        Map<ExpenseType, List<ExpenseRule>> expenseRules = new HashMap<>();

        expenseRules.put(ExpenseType.RESTAURANT, List.of(
            new DisallowRule()
        ));

        expenseRules.put(ExpenseType.AIRFARE, List.of(
            new DisallowRule()
        ));

        expenseRules.put(ExpenseType.ENTERTAINMENT, List.of(
            new DisallowRule()
        ));

    }
    
}

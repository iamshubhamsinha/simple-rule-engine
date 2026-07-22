import java.util.List;

import lib.models.Expense;
import lib.models.ExpenseType;
import lib.services.impl.SimpleRuleEngine;

public class App {
    public static void main(String[] args) throws Exception {
       
        List<Expense> expenses = List.of(
            new Expense("E1", "T1", 10.0, ExpenseType.RESTAURANT),
            // new Expense("E2", "T1", 50.0, ExpenseType.AIRFARE),
            new Expense("E3", "T1", 75.0, ExpenseType.RESTAURANT),
            new Expense("E4", "T1", 200.0, ExpenseType.ACCOMMODATION),
            new Expense("E5", "T1", 200.0, ExpenseType.ACCOMMODATION)
        );

        RuleManagerRunner ruleManagerRunner = new RuleManagerRunner(new SimpleRuleEngine());
        ruleManagerRunner.execute(expenses);
    }
}

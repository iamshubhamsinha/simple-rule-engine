package lib.utils;

import java.util.List;

import lib.models.Expense;

public class ExpenseUtils {
    
    public static boolean areExpensesofSameTrrip(List<Expense> expenses) {
        if (expenses == null || expenses.isEmpty()) {
            return true;
        }
        
        String tripId = expenses.get(0).getTripId();
        for (Expense expense : expenses) {
            if (!tripId.equals(expense.getTripId())) {
                return false;
            }
        }
        return true;
    }
}

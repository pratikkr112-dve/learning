package splitwise.strategy;

import splitwise.entities.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class EqualSplitStrategy implements SplitStrategy {
    @Override
    public List<ExpenseSplit> calculateSplits(String expenseId, User payer, double amount,
                                              List<User> participants, Map<User, Double> args) {
        double splitAmount = Math.floor((amount / participants.size()) * 100) / 100.0; // Floor to 2 decimals
        double remainder = amount - (splitAmount * participants.size());

        List<ExpenseSplit> splits = new ArrayList<>();

        for (int i = 0; i < participants.size(); i++) {
            // Give the pennies to the first person (or random) to make the math exact
            double oweAmount = splitAmount + (i == 0 ? remainder : 0);
            splits.add(new ExpenseSplit(expenseId, participants.get(i).getId(), oweAmount));
        }
        return splits;
    }
}

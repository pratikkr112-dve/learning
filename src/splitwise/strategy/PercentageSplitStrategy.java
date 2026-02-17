package splitwise.strategy;

import splitwise.entities.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class PercentageSplitStrategy implements SplitStrategy {
    @Override
    public List<ExpenseSplit> calculateSplits(String expenseId, User payer, double amount,
                                              List<User> participants, Map<User, Double> percentageMap) {
        List<ExpenseSplit> splits = new ArrayList<>();

        // Validate total percentage is 100% (omitted for brevity)

        for (User user : participants) {
            double percent = percentageMap.get(user);
            double oweAmount = (amount * percent) / 100.0;
            splits.add(new ExpenseSplit(expenseId, user.getId(), oweAmount));
        }
        return splits;
    }
}

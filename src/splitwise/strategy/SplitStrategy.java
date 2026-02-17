package splitwise.strategy;

import splitwise.entities.*;

import java.util.List;
import java.util.Map;

public interface SplitStrategy {

    List<ExpenseSplit> calculateSplits(String expenseId, User payer, double amount,
                                       List<User> participants, Map<User, Double> arguments);
}

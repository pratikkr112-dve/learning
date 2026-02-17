package splitwise.strategy;

import splitwise.entities.Transaction;

import java.util.List;
import java.util.Map;

public interface SimplificationStrategy {
    List<Transaction> simplify(Map<String, Double> netBalances);
}

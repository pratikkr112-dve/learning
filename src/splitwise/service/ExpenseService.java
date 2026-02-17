//package splitwise.service;
//
//import splitwise.entities.*;
//import splitwise.repository.SplitwiseRepository;
//import splitwise.strategy.SimplificationStrategy;
//import splitwise.strategy.SplitStrategy;
//
//import java.util.Collection;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.UUID;
//
//public class ExpenseService {
//    private final SplitwiseRepository repository;
//    private final SimplificationStrategy simplificationStrategy; // Injected dependency
//
//    public ExpenseService(SplitwiseRepository repository, SimplificationStrategy simplificationStrategy) {
//        this.repository = repository;
//        this.simplificationStrategy = simplificationStrategy;
//    }
//
//    // THIS IS THE "TRANSACTION"
//    public void addExpense(String groupId, String paidById, double totalAmount,
//                           String description, List<String> participantIds) {
//
//        // 1. Create Expense Entity
//        String expenseId = UUID.randomUUID().toString();
//       Expense expense = new Expense(expenseId, groupId, paidById, totalAmount, description);
//
//        // 2. Calculate Splits (Strategy Logic - keeping it simple Equal Split here)
//        // In a real app, you'd inject a SplitStrategy interface here
//        double splitAmount = totalAmount / participantIds.size();
//        List<ExpenseSplit> splits = participantIds.stream()
//                .map(uid -> new ExpenseSplit(expenseId, uid, splitAmount))
//                .toList();
//
//        // 3. Save Expense & Splits (Append-Only Log)
//        repository.saveExpense(expense, splits);
//
//        // 4. Update Balances (The Derived View)
//        updateBalances(groupId, paidById, splits);
//    }
//
//    private void updateBalances(String groupId, String payerId, List<ExpenseSplit> splits) {
//        for (ExpenseSplit split : splits) {
//            String debtorId = split.getUserId();
//
//            // If payer is the debtor (paying for themselves), no debt created
//            if (payerId.equals(debtorId)) continue;
//
//            // Get the Balance Row (simulating DB Lock)
//            Balance balanceRow = repository.getBalanceOrInit(groupId, payerId, debtorId);
//
//            // Determine direction.
//            // Logic: We want to record "Debtor owes Payer".
//            // If the balanceRow is stored as (Payer, Debtor), we add.
//            // If stored as (Debtor, Payer), we subtract.
//
//            if (balanceRow.getUser1Id().equals(debtorId)) {
//                // Row is: Debtor owes User2. Payer is User2.
//                // So Debtor owes Payer -> Add to balance.
//                balanceRow.addAmount(split.getAmountOwed());
//            } else {
//                // Row is: Payer owes Debtor.
//                // We want to record Debtor owes Payer. So we Subtract.
//                balanceRow.addAmount(-split.getAmountOwed());
//            }
//        }
//    }
//
//    public void addExpense(String groupId, User payer, double totalAmount,
//                           List<User> participants, SplitStrategy splitStrategy,
//                           Map<User, Double> splitArgs) {
//
//        String expenseId = UUID.randomUUID().toString();
//
//        // 1. DELEGATE TO STRATEGY: Convert intent to exact numbers
//        List<ExpenseSplit> splits = splitStrategy.calculateSplits(
//                expenseId, payer, totalAmount, participants, splitArgs
//        );
//
//        // 2. CREATE ENTITY
//        Expense expense = new Expense(expenseId, groupId, payer.getId(), totalAmount, "Expense");
//
//        // 3. PERSIST (Atomic Transaction)
//        repository.saveExpense(expense, splits);
//        updateBalances(groupId, payer.getId(), splits);
//    }
//
//    // --- READ PATH (Uses Simplification Strategy) ---
//    public List<Transaction> getSettlementPlan(String groupId) {
//        // 1. FETCH RAW DATA
//        // In real DB: SELECT user1, user2, amount FROM balances WHERE group_id = ?
//        Collection<Balance> balances = repository.getAllBalancesForGroup(groupId);
//
//        // 2. CONVERT TO NET MAP (User -> Total Amount)
//        Map<String, Double> netMap = new HashMap<>();
//        for (Balance b : balances) {
//            // Logic to flatten User1->User2 rows into single +/- values
//            // (Omitted for brevity, standard aggregation)
//        }
//
//        // 3. DELEGATE TO STRATEGY: Optimize the graph
//        return simplificationStrategy.simplify(netMap);
//    }
//}

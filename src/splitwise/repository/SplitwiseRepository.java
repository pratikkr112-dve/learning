//package splitwise.repository;
//
//import splitwise.entities.*;
//import java.util.*;
//import java.util.concurrent.ConcurrentHashMap;
//import java.util.stream.Collectors;
//
//public class SplitwiseRepository {
//    // --- 1. Simulating Database Tables ---
//    private final Map<String, User> userTable = new ConcurrentHashMap<>();
//    private final Map<String, Group> groupTable = new ConcurrentHashMap<>();
//
//    // Ledger Tables
//    private final Map<String, Expense> expenseTable = new ConcurrentHashMap<>();
//    private final Map<String, List<ExpenseSplit>> splitTable = new ConcurrentHashMap<>();
//
//    // The "Transaction" History (Settlements)
//    private final Map<String, Settlement> settlementTable = new ConcurrentHashMap<>();
//
//    // The Cache (Materialized View)
//    // Key: groupId + ":" + sortedUserIds
//    private final Map<String, Balance> balanceTable = new ConcurrentHashMap<>();
//
//    // --- 2. Basic CRUD Operations ---
//    public void saveUser(User user) { userTable.put(user.getId(), user); }
//    public User getUser(String id) { return userTable.get(id); }
//
//    public void saveGroup(Group group) { groupTable.put(group.getId(), group); }
//    public Group getGroup(String id) { return groupTable.get(id); }
//
//    // --- 3. The Expense Transaction ---
//    // In a real DB, this is where you'd have @Transactional
//    public void saveExpense(Expense expense, List<ExpenseSplit> splits) {
//        expenseTable.put(expense.getId(), expense);
//        splitTable.put(expense.getId(), splits);
//    }
//
//    // --- 4. The Settlement Transaction (Storing actual payments) ---
//    public void saveSettlement(Settlement settlement) {
//        settlementTable.put(settlement.getId(), settlement);
//    }
//
//    // --- 5. Balance Management (The Logic you asked about) ---
//
//    // Simulates "SELECT * FROM balances WHERE ... FOR UPDATE"
//    public Balance getBalanceOrInit(String groupId, String userA, String userB) {
//        String key = buildBalanceKey(groupId, userA, userB);
//        // computeIfAbseant is atomic in ConcurrentHashMap, acting like a row lock
//        return balanceTable.computeIfAbsent(key, k -> new Balance(groupId, userA, userB));
//    }
//
//    // *** The Missing Method You Asked For ***
//    // Simulates "SELECT * FROM balances WHERE group_id = ?"
//    public List<Balance> getAllBalancesForGroup(String groupId) {
//        return balanceTable.values().stream()
//                .filter(balance -> balance.getGroupId().equals(groupId))
//                .collect(Collectors.toList());
//    }
//
//    // Helper to ensure A-B and B-A map to the same row key
//    private String buildBalanceKey(String groupId, String userA, String userB) {
//        if (userA.compareTo(userB) < 0) return groupId + ":" + userA + ":" + userB;
//        return groupId + ":" + userB + ":" + userA;
//    }
//}
package services;

import models.*;
import org.json.*;
import java.util.*;

public class GroupService {

    private JSONObject db;

    public GroupService() {
        db = StorageService.loadData();
        if (!db.has("groups")) {
            db.put("groups", new JSONArray());
        }
    }

    public void createGroup(String groupName, ArrayList<String> users) {
        JSONObject newGroup = new JSONObject();
        newGroup.put("groupName", groupName);

        JSONArray members = new JSONArray(users);
        newGroup.put("users", members);

        newGroup.put("expenses", new JSONArray());

        db.getJSONArray("groups").put(newGroup);
        StorageService.saveData(db);

        System.out.println("Group created successfully!");
    }

    public void addExpense(String groupName, String paidBy, double amount) {
        JSONArray groups = db.getJSONArray("groups");

        for (int i = 0; i < groups.length(); i++) {
            JSONObject grp = groups.getJSONObject(i);
            if (grp.getString("groupName").equalsIgnoreCase(groupName)) {

                JSONObject expense = new JSONObject();
                expense.put("paidBy", paidBy);
                expense.put("amount", amount);

                grp.getJSONArray("expenses").put(expense);

                StorageService.saveData(db);
                System.out.println("Expense added!");
                return;
            }
        }
    }

    public void showBalances(String groupName) {
        JSONArray groups = db.getJSONArray("groups");

        for (int i = 0; i < groups.length(); i++) {
            JSONObject grp = groups.getJSONObject(i);

            if (grp.getString("groupName").equalsIgnoreCase(groupName)) {

                JSONArray users = grp.getJSONArray("users");
                JSONArray expenses = grp.getJSONArray("expenses");

                double total = 0;
                for (int e = 0; e < expenses.length(); e++) {
                    total += expenses.getJSONObject(e).getDouble("amount");
                }

                double share = total / users.length();

                // Calculate how much each member paid
                HashMap<String, Double> paidMap = new HashMap<>();
                for (int u = 0; u < users.length(); u++) {
                    paidMap.put(users.getString(u), 0.0);
                }

                for (int e = 0; e < expenses.length(); e++) {
                    String paidBy = expenses.getJSONObject(e).getString("paidBy");
                    double amt = expenses.getJSONObject(e).getDouble("amount");
                    paidMap.put(paidBy, paidMap.get(paidBy) + amt);
                }

                // PRINT — PRETTY OUTPUT
                System.out.println("\n===== BALANCE SUMMARY =====");
                System.out.printf("Total Spent      : ₹%.2f\n", total);
                System.out.printf("Per Person Share : ₹%.2f\n", share);
                System.out.println("----------------------------------------");
                System.out.printf("%-12s %-10s\n", "Member", "Balance");
                System.out.println("----------------------------------------");

                for (String user : paidMap.keySet()) {

                    double balance = paidMap.get(user) - share;

                    if (balance > 0) {
                        System.out.printf("%-12s +₹%.2f\n", user, balance);
                    } else if (balance < 0) {
                        System.out.printf("%-12s -₹%.2f\n", user, -balance);
                    } else {
                        System.out.printf("%-12s ₹0.00\n", user);
                    }
                }

                return;
            }
        }

        System.out.println("Group not found!");
    }

    public void showSettlement(String groupName) {
        JSONArray groups = db.getJSONArray("groups");

        for (int i = 0; i < groups.length(); i++) {
            JSONObject grp = groups.getJSONObject(i);

            if (grp.getString("groupName").equalsIgnoreCase(groupName)) {

                JSONArray users = grp.getJSONArray("users");
                JSONArray expenses = grp.getJSONArray("expenses");

                double total = 0;
                for (int e = 0; e < expenses.length(); e++) {
                    total += expenses.getJSONObject(e).getDouble("amount");
                }

                double share = total / users.length();

                HashMap<String, Double> balanceMap = new HashMap<>();

                for (int u = 0; u < users.length(); u++) {
                    balanceMap.put(users.getString(u), 0.0);
                }

                for (int e = 0; e < expenses.length(); e++) {
                    String paidBy = expenses.getJSONObject(e).getString("paidBy");
                    double amt = expenses.getJSONObject(e).getDouble("amount");
                    balanceMap.put(paidBy, balanceMap.get(paidBy) + amt);
                }

                // Convert to final balances
                for (String u : balanceMap.keySet()) {
                    double bal = balanceMap.get(u) == null ? 0.0 : balanceMap.get(u);
                    balanceMap.put(u.trim().toLowerCase(), bal - share);
                }

                // Prepare settlement
                ArrayList<Map.Entry<String, Double>> positive = new ArrayList<>();
                ArrayList<Map.Entry<String, Double>> negative = new ArrayList<>();

                for (Map.Entry<String, Double> entry : balanceMap.entrySet()) {
                    if (entry.getValue() > 0) {
                        positive.add(entry);
                    } else if (entry.getValue() < 0) {
                        negative.add(entry);
                    }
                }

                int pos = 0, neg = 0;

                System.out.println("\n===== SETTLEMENT PLAN =====");
                while (pos < positive.size() && neg < negative.size()) {

                    Map.Entry<String, Double> creditor = positive.get(pos);
                    Map.Entry<String, Double> debtor = negative.get(neg);

                    double creditorVal = creditor.getValue() == null ? 0.0 : creditor.getValue();
                    double debtorVal = debtor.getValue() == null ? 0.0 : debtor.getValue();

                    double amount = Math.min(creditorVal, -debtorVal);

                    System.out.printf("%s → %s : ₹%.2f\n",
                            debtor.getKey(), creditor.getKey(), amount);

                    creditor.setValue(creditor.getValue() - amount);
                    debtor.setValue(debtor.getValue() + amount);

                    if (Math.abs(creditor.getValue()) < 0.01) {
                        pos++;
                    }
                    if (Math.abs(debtor.getValue()) < 0.01) {
                        neg++;
                    }
                }

                return;
            }
        }
    }

    public void listGroups() {
        JSONArray groups = db.getJSONArray("groups");

        System.out.println("\n===== AVAILABLE GROUPS =====");

        if (groups.length() == 0) {
            System.out.println("No groups created yet.");
            return;
        }

        for (int i = 0; i < groups.length(); i++) {
            System.out.println((i + 1) + ". " + groups.getJSONObject(i).getString("groupName"));
        }
    }

}

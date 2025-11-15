package models;

import java.util.ArrayList;

public class Group {
    private String groupName;
    private ArrayList<User> users;
    private ArrayList<Expense> expenses;

    public Group(String groupName) {
        this.groupName = groupName;
        this.users = new ArrayList<>();
        this.expenses = new ArrayList<>();
    }

    public String getGroupName() { return groupName; }
    public ArrayList<User> getUsers() { return users; }
    public ArrayList<Expense> getExpenses() { return expenses; }

    public void addUser(User u) { users.add(u); }
    public void addExpense(Expense e) { expenses.add(e); }

    public User getUser(String name) {
        for (User u : users)
            if (u.getName().equalsIgnoreCase(name))
                return u;
        return null;
    }
}


import java.util.*;
import services.GroupService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GroupService service = new GroupService();

        while (true) {
            System.out.println("\n===== SPLITWISE LITE =====");
            System.out.println("1. Create Group");
            System.out.println("2. Add Expense");
            System.out.println("3. Show Balances");
            System.out.println("4. Show Settlement Plan");
            System.out.println("5. List All Groups");
            System.out.println("6. Exit");
            System.out.print("Choose: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Group name: ");
                    String gname = sc.nextLine();

                    System.out.print("Enter members (comma separated): ");
                    String[] arr = sc.nextLine().split(",");

                    ArrayList<String> userList = new ArrayList<>();
                    for (String u : arr) {
                        userList.add(u.trim());
                    }

                    service.createGroup(gname, userList);
                    break;

                case 2:
                    System.out.print("Group: ");
                    String groupE = sc.nextLine();

                    System.out.print("Paid By: ");
                    String paidBy = sc.nextLine();

                    System.out.print("Amount: ");
                    double amt = sc.nextDouble();

                    service.addExpense(groupE, paidBy, amt);
                    break;

                case 3:
                    System.out.print("Group: ");
                    String groupB = sc.nextLine();
                    service.showBalances(groupB);
                    break;

                case 4:
                    System.out.print("Group: ");
                    String g4 = sc.nextLine();
                    service.showSettlement(g4);
                    break;

                case 5:
                    service.listGroups();
                    break;

                case 6:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

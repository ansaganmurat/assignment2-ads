import java.util.*;

public class Main {
    public static void main(String[] args) {
        MyLinkedList accounts = new MyLinkedList();
        MyAccQueue requests = new MyAccQueue();
        MyStack transHistory = new MyStack();
        MyQueue billQueue = new MyQueue();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Enter Bank (Operations)");
            System.out.println("2. Enter ATM (Quick Access)");
            System.out.println("3. Admin Area (Management)");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 0) break;

            switch (choice) {
                case 1:
                    System.out.println("\n--- Bank Menu ---");
                    System.out.println("1. Submit Opening Request\n2. Deposit\n3. Withdraw\n4. Add Bill");
                    int bankChoice = scanner.nextInt();
                    scanner.nextLine();
                    if (bankChoice == 1) {
                        System.out.print("ID: ");
                        String id = scanner.nextLine();
                        System.out.print("Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Initial Bal: ");
                        double bal = scanner.nextDouble();
                        requests.add(new BankAccount(id, name, bal));
                        System.out.println("Request sent to Queue.");
                    } else if (bankChoice == 2 || bankChoice == 3) {
                        System.out.print("Username: ");
                        String user = scanner.nextLine();
                        MyLinkedList.Node curr = accounts.getHead();
                        while (curr != null) {
                            if (curr.data.username.equalsIgnoreCase(user)) {
                                System.out.print("Amount: ");
                                double amt = scanner.nextDouble();
                                if (bankChoice == 2) {
                                    curr.data.deposit(amt);
                                    transHistory.push("Deposit " + (int) amt + " by " + user);
                                } else {
                                    curr.data.withdraw(amt);
                                    transHistory.push("Withdraw " + (int) amt + " by " + user);
                                }
                                System.out.println("Success! Balance: " + curr.data.balance);
                                break;
                            }
                            curr = curr.next;
                        }
                    }
                    else if (bankChoice == 4){
                        System.out.print("Bill name: ");
                        billQueue.add(scanner.nextLine());
                    }
                    break;

                case 2:
                    System.out.println("\n--- ATM Menu ---");
                    System.out.print("Enter username: ");
                    String atmUser = scanner.nextLine();
                    MyLinkedList.Node node = findAccount(accounts, atmUser);
                    if (node != null) {
                        System.out.println("1. Check Balance\n2. Withdraw");
                        int atmChoice = scanner.nextInt();
                        if (atmChoice == 1) System.out.println("Balance: " + node.data.balance);
                        else if (atmChoice == 2) {
                            System.out.print("Amount: ");
                            double amt = scanner.nextDouble();
                            node.data.withdraw(amt);
                            transHistory.push("ATM Withdraw: " + (int) amt + " by " + atmUser);
                        }
                    } else {
                        System.out.println("Account not found or not approved yet.");
                    }
                    break;
                case 3:
                    System.out.println("1. Process Acc\n2. View Bills \n3. History");
                    int adminChoice = scanner.nextInt();
                    if (adminChoice == 1 && !requests.isEmpty()) {
                        BankAccount a = requests.poll();
                        accounts.add(a);
                        System.out.println("Approved: " + a.username);
                    } else if (adminChoice == 2) {
                        System.out.println("Bills: " + billQueue);
                    } else if (adminChoice == 3) {
                        System.out.println("History: " + transHistory);
                    }
                    break;
            }
        }
    }
    private static MyLinkedList.Node findAccount(MyLinkedList list, String name) {
        MyLinkedList.Node curr = list.getHead();
        while (curr != null) {
            if (curr.data.username.equalsIgnoreCase(name)) return curr;
            curr = curr.next;
        }
        return null;
    }
}

import java.util.*;
import java.util.LinkedList;
import java.util.Stack;
import java.util.Queue;

public class Main {
    static class BankAccount {
        String accountNumber;
        String username;
        double balance;

        public BankAccount(String accountNumber, String username, double balance) {
            this.accountNumber = accountNumber;
            this.username = username;
            this.balance = balance;
        }

        @Override
        public String toString() {
            return username + " - Balance: " + balance;
        }
    }
    public static void main(String[] args) {
        LinkedList<BankAccount> accounts = new LinkedList<>();
        Stack<String> transHistory = new Stack<>();
        Queue<String> billQueue = new LinkedList<>();
        Queue<BankAccount> accountRequests = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);

        while (true){
            System.out.println("\n===Main Menu===");
            System.out.println("1. Enter Bank");
            System.out.println("2. Enter ATM");
            System.out.println("3. Admin Area");
            System.out.println("0. Exit");
            System.out.println("Choice: ");
            int choice = scanner.nextInt(); scanner.nextLine();
            if(choice == 0) break;

            switch (choice) {
                case 1:
                    System.out.println("\n---Bank Menu---");
                    System.out.println("1. Submit Opening Request\n2. Deposit\n3. Withdraw\n4. Back");
                    int bankChoice = scanner.nextInt();
                    scanner.nextLine();
                    if (bankChoice == 1) {
                        System.out.print("ID: ");
                        String id = scanner.nextLine();
                        System.out.print("Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Initial Bal: ");
                        double bal = scanner.nextDouble();
                        accountRequests.add(new BankAccount(id, name, bal));
                        System.out.println("Request sent to Queue.");
                    } else if (bankChoice == 2 || bankChoice == 3) {
                        System.out.print("Username: ");
                        String user = scanner.nextLine();
                        for (BankAccount acc : accounts) {
                            if (acc.username.equalsIgnoreCase(user)) {
                                System.out.print("Amount: ");
                                double amt = scanner.nextDouble();
                                if (bankChoice == 2) {
                                    acc.balance += amt;
                                    transHistory.push("Deposit " + (int) amt + " by " + user);
                                } else {
                                    acc.balance -= amt;
                                    transHistory.push("Withdraw " + (int) amt + " by " + user);
                                }
                                System.out.println("Success! New balance: " + (int) acc.balance);
                            }
                        }
                    }
                    break;

                case 2:
                    System.out.println("\n--- ATM Menu ---");
                    System.out.println("1. Balance Enquiry\n2. Withdraw\n3. Back");
                    int atmChoice = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Username: ");
                    String atmUser = scanner.nextLine();
                    for (BankAccount acc : accounts) {
                        if (acc.username.equalsIgnoreCase(atmUser)) {
                            if (atmChoice == 1) System.out.println("Balance: " + (int) acc.balance);
                            else if (atmChoice == 2) {
                                System.out.print("Amount: ");
                                double amt = scanner.nextDouble();
                                acc.balance -= amt;
                                transHistory.push("ATM Withdraw " + (int) amt + " by " + atmUser);
                                System.out.println("Done.");
                            }
                        }
                    }
                    break;

                case 3:
                    System.out.println("\n--- Admin Menu ---");
                    System.out.println("1. Process Account Queue\n2. View Bill Queue\n3. View History\n4. Back");
                    int adminChoice = scanner.nextInt();
                    scanner.nextLine();
                    if (adminChoice == 1) {
                        if (!accountRequests.isEmpty()) {
                            BankAccount req = accountRequests.poll();
                            accounts.add(req);
                            System.out.println("Processed: " + req.username);
                        } else System.out.println("Queue empty.");
                    } else if (adminChoice == 2) {
                        System.out.println("Bills: " + billQueue);
                    } else if (adminChoice == 3) {
                        System.out.println("Transaction History: " + transHistory);
                    }
                    break;

                case 0:
                    return;
            }
        }
    }
}

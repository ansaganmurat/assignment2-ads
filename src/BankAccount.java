public class BankAccount {
        String accountNumber;
        String username;
        double balance;

        public BankAccount(String accountNumber, String username, double balance) {
            this.accountNumber = accountNumber;
            this.username = username;
            this.balance = balance;
        }

        public void deposit(double amount) {
            this.balance += amount;
        }

        public void withdraw(double amount) {
            if (amount <= balance) {
                this.balance -= amount;
            } else {
                System.out.println("Error!");
            }
        }

        @Override
        public String toString() {
            return username + " Balance: " + balance;
        }
}

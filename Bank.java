class BankAccount {

    private double accountBalance;

    // No-argument constructor
    BankAccount() {
        accountBalance = 0;
    }

    // Method to add money
    public void addMoney(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero");
            return;
        }
        accountBalance += amount;
        System.out.println("Amount added: " + amount);
    }

    // Method to remove money
    public void removeMoney(double amount) {
        if (amount > accountBalance) {
            System.out.println("Not enough balance");
            return;
        }
        accountBalance -= amount;
        System.out.println("Amount withdrawn: " + amount);
    }

    // Method to display balance
    public void showBalance() {
        System.out.println("Available Balance: " + accountBalance);
    }

    public static void main(String[] args) {

        BankAccount acc = new BankAccount();

        acc.addMoney(3000);
        acc.addMoney(1500);
        acc.removeMoney(2000);
        acc.showBalance();
    }
}

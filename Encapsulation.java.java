class BankAccount {
    private int accountNumber;
    private double balance;
    public void setAccountNumber(int accNo) {
        accountNumber = accNo;
    }

    public void setBalance(double bal) {
        balance = bal;
    }
    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        BankAccount b = new BankAccount();

        b.setAccountNumber(12345);
        b.setBalance(5000.75);

        System.out.println("Account Number: " + b.getAccountNumber());
        System.out.println("Balance: " + b.getBalance());
    }
}
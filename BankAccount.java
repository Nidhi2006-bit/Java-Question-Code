public class BankAccount {
    int accountNumber;
    double balance;
    static String bankName = "SBI";

    BankAccount(int acc, double bal) {
        accountNumber = acc;
        balance = bal;
    }

    void deposit(double amount) {
        double newBalance = balance + amount; // local variable
        System.out.println("Deposited: " + amount + ", New Balance: " + newBalance);
    }

    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(12345, 5000);
        a1.deposit(2000);
    }
}

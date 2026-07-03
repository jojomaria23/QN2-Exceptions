public class PaymentAccount {

    private double balance;

    public PaymentAccount(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(
                "Cannot withdraw " + amount + ": balance is only " + balance);
        }
        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        PaymentAccount acc = new PaymentAccount(5000);
        try {
            acc.withdraw(8000);
        } catch (InsufficientFundsException e) {
            System.out.println("Transaction rejected: " + e.getMessage());
        }
        System.out.println("Balance remains: " + acc.getBalance());
    }
}

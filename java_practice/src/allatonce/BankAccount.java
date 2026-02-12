//✔ Encapsulation
//✔ Abstraction
//✔ Multithreading safety (synchronized)
//✔ Inheritance base

package allatonce;
abstract class BankAccount implements AccountOperations {
    private int accountNumber;
    protected double balance;

    public BankAccount(int accNo, double balance) {
        this.accountNumber = accNo;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public synchronized void deposit(double amount) {
        balance += amount;
    }

    public synchronized void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Not enough balance!");
        }
        balance -= amount;
    }

    abstract void calculateInterest();
}

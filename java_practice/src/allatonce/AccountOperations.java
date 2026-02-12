//✔ Abstraction
//✔ Contract for all account types

package allatonce;
interface AccountOperations {
    void deposit(double amount);
    void withdraw(double amount) throws InsufficientFundsException;
    double getBalance();
}

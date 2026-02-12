//✔ Inheritance
//✔ Method overriding
//✔ Polymorphism ready

package allatonce;
class SavingsAccount extends BankAccount {
    public SavingsAccount(int accNo, double balance) {
        super(accNo, balance);
    }

    void calculateInterest() {
        balance += balance * 0.04;
    }
}

class CurrentAccount extends BankAccount {
    public CurrentAccount(int accNo, double balance) {
        super(accNo, balance);
    }

    void calculateInterest() {
        // No interest
    }
}

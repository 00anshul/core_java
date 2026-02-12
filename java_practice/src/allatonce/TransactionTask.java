//✔ Runnable
//✔ Shared object synchronization
//✔ Realistic banking scenario

package allatonce;
class TransactionTask implements Runnable {
    private BankAccount account;
    private BankSystem bank;

    public TransactionTask(BankAccount acc, BankSystem bank) {
        this.account = acc;
        this.bank = bank;
    }

    public void run() {
        try {
            account.deposit(500);
            bank.recordTransaction(account.getAccountNumber(),
                    new Transaction("Deposit", 500));

            account.withdraw(200);
            bank.recordTransaction(account.getAccountNumber(),
                    new Transaction("Withdraw", 200));

        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }
    }
}

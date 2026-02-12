package multithreading;

public class _2user1 extends Thread {
    _2Bankaccount account;
    int amt;

    _2user1(_2Bankaccount account, int amt) {
        this.account = account;
        this.amt = amt;
    }

    @Override
    public void run() {
        account.withdraw(amt);
    }
}
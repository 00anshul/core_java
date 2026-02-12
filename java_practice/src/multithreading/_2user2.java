package multithreading;

public class _2user2 extends Thread {
    _2Bankaccount account;
    int amt;

    _2user2(_2Bankaccount account, int amt) {
        this.account = account;
        this.amt = amt;
    }

    @Override
    public void run() {
        account.withdraw(amt);
    }
}
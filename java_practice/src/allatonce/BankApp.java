package allatonce;
public class BankApp {
    public static void main(String[] args) throws Exception {
        BankSystem bank = new BankSystem();

        BankAccount acc1 = new SavingsAccount(101, 1000);
        BankAccount acc2 = new CurrentAccount(102, 2000);

        bank.addAccount(acc1);
        bank.addAccount(acc2);

        Thread t1 = new Thread(new TransactionTask(acc1, bank));
        Thread t2 = new Thread(new TransactionTask(acc1, bank));

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        acc1.calculateInterest();
        acc2.calculateInterest();

        bank.printReport();

        ReportSaver.saveToFile("Final balance of Acc 101: " + acc1.getBalance());
    }
}

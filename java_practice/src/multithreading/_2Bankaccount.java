package multithreading;

public class _2Bankaccount {
    int bal = 1000;

   void withdraw(int amt) {
        if (bal >= amt) {
            bal = bal - amt;
            System.out.println(Thread.currentThread().getName() + " withdrew " + amt);
        } else {
            System.out.println(Thread.currentThread().getName() + " insufficient balance");
        }
        System.out.println("Remaining balance: " + bal);
    }
}
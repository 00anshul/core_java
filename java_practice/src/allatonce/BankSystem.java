//✔ Collections (List, Map)
//✔ Streams
//✔ Aggregation logic

package allatonce;
import java.util.*;
import java.util.stream.*;

class BankSystem {
    private List<BankAccount> accounts = new ArrayList<>();
    private Map<Integer, List<Transaction>> transactionHistory = new HashMap<>();

    public void addAccount(BankAccount acc) {
        accounts.add(acc);
        transactionHistory.put(acc.getAccountNumber(), new ArrayList<>());
    }

    public BankAccount findAccount(int accNo) {
        return accounts.stream()
                .filter(a -> a.getAccountNumber() == accNo)
                .findFirst()
                .orElse(null);
    }

    public void recordTransaction(int accNo, Transaction t) {
        transactionHistory.get(accNo).add(t);
    }

    public void printReport() {
        accounts.forEach(a ->
            System.out.println("Acc: " + a.getAccountNumber() +
                               " Balance: " + a.getBalance()));
    }
}

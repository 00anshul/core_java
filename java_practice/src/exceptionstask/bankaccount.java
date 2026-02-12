package exceptionstask;
import java.util.*;

public class bankaccount  {
	static int balance = 10000;
	public static void checkbalance(int a) throws InsufficientBalanceException{
		if(a>balance) {
			throw new InsufficientBalanceException("you don't have enough balance");
		}
		else {
			System.out.println("Transaction complete");
		}
	}
	public static void main(String[] args) {
		
		Scanner sc = new Scanner (System.in);

		System.out.println("Enter the withdrawal amount: ");
		int withdrawal = sc.nextInt();
		try {
			checkbalance(withdrawal);
		} catch (InsufficientBalanceException e) {
        System.out.println(e.getMessage());
		}
	}
}

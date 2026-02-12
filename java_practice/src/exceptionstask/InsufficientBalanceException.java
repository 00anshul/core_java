package exceptionstask;

public class InsufficientBalanceException extends Throwable {
	public InsufficientBalanceException(String msg) {
		super(msg);
	}

}

package multithreading;

public class _1example implements Runnable {

@Override
public void run() {
	System.out.println("thread");
	System.out.println(Thread.currentThread());
}
}

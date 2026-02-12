package multithreading;

public class _1examplerunner {
public static void main(String[] args) throws InterruptedException {
	_1example e = new _1example();
    Thread t = new Thread(e);	
    
    _1example e1 = new _1example();
    Thread t1 = new Thread(e);
    
//    t.run();
    t.start();
    t.sleep(1000);
    t1.start();
    t.join();
   

}
}

package multithreading;

public class _2driver {
    public static void main(String[] args) {
        _2Bankaccount account = new _2Bankaccount();

        _2user1 u1 = new _2user1(account, 700);
        _2user2 u2 = new _2user2(account, 500);

        u1.setName("User1");
        u2.setName("User2");

        u1.start();
        u2.start();
    }
}
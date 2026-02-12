package methods;
public class palindrome {
    public static void main(String[] args) {
        int n=123321;
        check(n);
    }
    static void check(int a){
        int t;
        int rev=0;
        int b=a;
        while(a!=0){
        t=a%10;
        rev=rev*10+t;
        a=a/10;

        }
        if (rev==b){
        System.out.println("palindrome");
        }
        System.out.println("not a palindrome");

    }
}

package methods;
public class swap {
    public static void main(String[] args) {
        int a=10;int b=20;
        System.out.println("before swap\n"+"a = "+a+" b = "+b);
        swap(a,b);
    }
    static void swap(int a,int b){
        int t;
        t=a;
        a=b;
        b=t;
        System.out.println("after swap\n"+"a = "+a+" b = "+b);

    }
}

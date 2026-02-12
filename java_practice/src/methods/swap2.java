package methods;
public class swap2 {
    public static void main(String[] args) {
        int a=10;int b=20;
        System.out.println("before swap\n"+"a = "+a+" b = "+b);
        swap(a,b);
    }
    static void swap(int a,int b){
        a=a^b;
        b=a^b;
        a=a^b;
        System.out.println("after swap\n"+"a = "+a+" b = "+b);

    }
}

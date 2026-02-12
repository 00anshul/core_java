package methods;
public class factors {
    public static void main(String[] args) {
        int n=8;
         num(n);
    }
    static void num(int a){
        int sum=0;
        int pr=1;
        int c=0;
        int[] arr=new int[a];
    for(int i=1;i<a;i++){
     if(a%i==0){
        arr[c]=i;
        c++;
        sum=sum+i;
        pr=pr*i;

    } 
}
   if(sum==1&&pr==1){
        System.out.println("prime number");
    }else{
   System.out.print("Factors: ");
    for (int i = 0; i < c; i++) {
        System.out.print(arr[i] + " ");
    }
    System.out.println();

    System.out.println("Sum = " + sum + ", Product = " + pr);
    }
    }
}

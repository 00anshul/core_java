package OOPS;
public class methchain {
    private String color;
    private int price;
    methchain setcolor(String color){
        this.color = color;
        return this;
    }
    String getcolor(){
        return color;
    }
    methchain setprice(int price){
        this.price = price;
        return this;
    }
    int getprice(){
        return price;
    }
    public static void main(String[] args) {
        methchain m = new methchain().setcolor("red").setprice(300);
        System.out.println(m.getcolor()+", "+m.getprice());
        String s = new methchain().setcolor("green").getcolor();
        System.out.println(s);
    }

}

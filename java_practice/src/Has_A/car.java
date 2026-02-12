package Has_A;
public class car {
    String brand;
    int price;
    public void setbrand(String brand){
this.brand=brand;
    }
    public void setprice(int price){
        this.price=price;
    }
    String getbrand(){
return brand;
    }
    int getprice(){
return price;
    }
    engine e = new engine();
    public engine getengine(){
        return e;
    }

}

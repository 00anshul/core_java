package OOPS;

public class customer {
    int id;String name;String add;
    customer(int id){
        this.id=id;
    }
    customer(int id,String name){
        this(id);
        this.name=name;}

    customer(int id,String name,String add){
        this(id,name);
        this.add=add;
    }

}
class zepto extends Thread{
    String id; String pname; int price;
    zepto(String id, String pname, int price){
        this.id=id;
        this.pname=pname;
        this.price=price;
    }
    public void run(){
        System.out.println("Order confirmed with order is "+id+" from Zepto.");
        try{
            Thread.sleep(3000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("Order is packing from Zepto.");
        try{
            Thread.sleep(3000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("Order is delivered from Zepto.");
        try{
            Thread.sleep(3000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("Zepto Product details: "+"\nProduct Name: "+pname+"\nProduct Id: "+id+"\nPrice: "+price);
    }
}

class instamart extends Thread{
    String id; String name; int Quantity;
    instamart(String id, String name, int Quantity){
        this.id=id;
        this.name=name;
        this.Quantity=Quantity;
    }
    public void run(){
        System.out.println("Order confirmed with order is "+id+" from Instamart.");
        try{
            Thread.sleep(3000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("Order is packing from Instamart.");
        try{
            Thread.sleep(3000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("Order is delivered from Instamart.");
        try{
            Thread.sleep(3000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("Instamart Product details: "+"\nProduct Name: "+name+"\nProduct Id: "+id+"\nQuantity: "+Quantity);
    }
}

class bigbasket extends Thread{
    String id; String pname1; int price1; String Category;
    bigbasket(String id, String pname1, int price1, String Category){
        this.id=id;
        this.pname1=pname1;
        this.price1=price1;
        this.Category=Category;
    }
    public void run(){
        System.out.println("Order confirmed with order is "+id+" from Bigbasket.");
        try{
            Thread.sleep(3000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("Order is packing from Bigbasket.");
        try{
            Thread.sleep(3000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("Order is delivered from Bigbasket.");
        try{
            Thread.sleep(3000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("Bigbasket Product details: "+"\nProduct Name: "+pname1+"\nProduct Id: "+id+"\nPrice: "+price1+"\nCategory: "+Category);
    }
}

class game1 extends Thread{
    String gname;
    int noofplayers;
    String mode;
    game1(String gname, int noofplayers, String mode){
        this.gname=gname;
        this.noofplayers=noofplayers;
        this.mode=mode;
    }
    public void run(){
        System.out.println(gname);
        try{
            Thread.sleep(3000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("Game is loading....");
        try{
            Thread.sleep(7000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("Game Mode: "+mode+"\nNumber of Players: "+noofplayers);
    }
}

public class multithread3 {
    public static void main(String[] args) {
        zepto z = new zepto("123ABC23D", "Apple", 200);
        z.start();
        try{
            Thread.sleep(2000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        instamart i = new instamart("AB234CD12","Mango",2);
        i.start();
        try{
            Thread.sleep(2000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        bigbasket b = new bigbasket("12XYZ44PS","Carrot",50,"Vegetable");
        b.start();
        try{
            Thread.sleep(3000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        game1 g = new game1("Roadrash",1,"Offline");
        g.start();
    }
}
class car4{
    String color;
    String price;
    car4(String color, String price){
        this.color=color;
        this.price=price;
    }
    public void car44(){
        System.out.println("Color: "+color+"\nPrice: "+price);
    }
}

class BMW extends car4{
    BMW(String color, String price){
        super(color,price);
    }
    public void BMw(){
        System.out.println("Color: "+color+"\nPrice: "+price);
    }
}

class Audi extends car4{
    Audi(String color, String price){
        super(color,price);
    }
    public void Audicar(){
        System.out.println("Color: "+color+"\nPrice: "+price);
    }
}

public class hybrid {
    public static void main(String[] args) {
        BMW ob = new BMW("Blue", "4L");
        ob.BMw();
        Audi ob1 = new Audi("Black","8L");
        ob1.Audicar();
    }
}

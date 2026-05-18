interface fruits {
    void apple(String color, int price);
    void mango(String varietyname, int price);
    default void Apple(String tasteofapple){
        System.out.println("TASTE: "+tasteofapple);
    }
    static void Mango(String tatseofmango){
        System.out.println("TASTE: "+tatseofmango);
    }
}

class market implements fruits{
    @Override
    public void apple(String color, int price) {
        System.out.println("Color: "+color+"\nPrice: "+price);
    }

    @Override
    public void mango(String varietyname, int price) {
        System.out.println("Variety name: "+varietyname+"\nPrice: "+price);
    }
}
public class interf6 {
    public static void main(String[] args) {
        market ob = new market();
        ob.apple("Red",150);
        ob.Apple("Sweet");
        ob.mango("Kesar",200);
        fruits.Mango("Sweet");
    }
}
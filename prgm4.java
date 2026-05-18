abstract class Vehicle2{
    abstract void start();
}

class car5 extends Vehicle2{
    public void start(){
        System.out.println("Car");
    }
}

class motorcycle extends Vehicle2{
    public void start(){
        System.out.println("Motorcycle");
    }
}
public class prgm4 {
    public static void main(String[] args) {
        car5 ob = new car5();
        ob.start();
        motorcycle ob1 = new motorcycle();
        ob1.start();
    }
}

import java.util.Scanner;

class vehicle{
    String noofwheels;
    String fueltype;
    vehicle(String noofwheels, String fueltype){
        this.noofwheels=noofwheels;
        this.fueltype=fueltype;
    }
    public void veh(){
        System.out.println("No of Wheels: "+noofwheels+"\nFuel Type: "+fueltype);
    }
}

class Bike extends vehicle{
    String color;
    String regno;
    Bike(String noofwheels,String fueltype ,String color, String regno){
        super(noofwheels, fueltype);
        this.color=color;
        this.regno=regno;
    }
    public void b(){
        System.out.println("Color :"+color+"\nReg No: "+regno);
    }
}

class Rider extends Bike{
    String name;
    String price;
    Rider(String noofwheels, String fueltype, String color, String regno, String name, String price){
        super(noofwheels, fueltype, color, regno);
        this.name=name;
        this.price=price;
    }
    public void R(){
        System.out.println("Name: "+name+"\nPrice: "+price);
    }
}

public class multiex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of wheels: ");
        String noofwheels = sc.nextLine();
        System.out.println("Enter fuel type: ");
        String fueltype = sc.nextLine();
        System.out.println("Enter bike color: ");
        String color = sc.nextLine();
        System.out.println("Enter registration number: ");
        String regno = sc.nextLine();
        System.out.println("Enter rider name: ");
        String name = sc.nextLine();
        System.out.println("Enter price: ");
        String price = sc.nextLine();
        Rider ob = new Rider(noofwheels, fueltype, color, regno, name, price);
        System.out.println("\n Details");
        ob.veh();
        ob.b();
        ob.R();
    }
}

class cars{
    public void nexon(String color, String regno){
        System.out.println("Color: "+color+"\n"+"Regno: "+regno);
    }
    public void creta(String color, String fueltype){
        System.out.println("Color: "+color+"\n"+"Fuel Type: "+fueltype);
    }
}

public class method5{
    public static void main(String[] args){
        cars ob = new cars();
        System.out.println("Nexon Car Details: ");
        ob.nexon("Blue", "123abc");
        System.out.println("Creta Car Detials: ");
        ob.creta("Black","Petrol");
    }
}

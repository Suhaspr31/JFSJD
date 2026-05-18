class Bank1{
    public double interest(){
        System.out.println("The interest rate : ");
        return 9.5;
    }
}

class Veh extends Bank1{
    public double interest(){
        System.out.println("The interest rate of vehicle is : ");
        return 7.5;
    }
}

class Education extends Bank1{
    public double interest(){
        System.out.println("The interest rate of education is : ");
        return 5;
    }
}

public class override2 {
    public static void main(String[] args) {
        Veh ob = new Veh();
        double r = ob.interest();
        System.out.println(r);
        Education ob1 = new Education();
        double rr = ob1.interest();
        System.out.println(rr);
    }
}
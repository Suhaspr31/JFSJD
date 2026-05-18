class user extends Thread{
    String id; String name; String source; String destination; int price; int availablecap;
    user(String id, String name, String source, String destination, int price, int availablecap){
        this.id=id;
        this.name=name;
        this.source=source;
        this.destination=destination;
        this.price=price;
        this.availablecap=availablecap;
    }
    public void run(){
        System.out.println("Waiting for Cap");
        try{
            Thread.sleep(3000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        if(availablecap>0){
            System.out.println("Booked for "+name);
        }
        else{
            System.out.println("No Cap Available");
        }
    }
}

class cap extends Thread{
    String id; String name; String app;
    cap(String id, String name, String app){
        this.app=app;
        this.id=id;
        this.name=name;
    }
    public void run(){
        System.out.println("Waiting for user....");
        try{
            Thread.sleep(3000);
        }
        catch (Exception e){
            System.out.println(e);
        }
        if(app=="Uber"){
            System.out.println("Cab accepted for "+name);
        }
        else{
            System.out.println("Cab not accepted");
        }
    }
}

class cab extends Thread{
    String cabno;
    int noofseats;
    String ac;
    cab(String cabno, int noofseats, String ac){
        this.ac=ac;
        this.cabno=cabno;
        this.noofseats=noofseats;
    }
    public void run(){
        System.out.println("Cab Details: \nCab Number: "+cabno+"\nNumber of Seats: "+noofseats+"\nAC: "+ac);
    }
}
public class multithread5 {
    public static void main(String[] args) {
        user u = new user("ABC123DE","Suhas","NES","Hebbal",200,2);
        u.start();
        cap c = new cap("XYZ234NM","Seb","Uber");
        c.start();
        cab c1 = new cab("KA12UT2345",5,"AC");
        c1.start();
    }
}

class dog3{
    String name;
    String color;

    dog3(String name, String color) {
        this.color=color;
        this.name=name;
    }
    public void dogdetails(){
        System.out.println(name+" "+color);
    }
}

class babydog extends dog3{
    String breed;
    int age;
    babydog(String name, String color, String breed, int age){
        super(name, color);
        this.breed=breed;
        this.age=age;
    }
    public void babydogdetails(){
        System.out.println(name+" "+color+" "+breed+" "+age);
    }
}

public class inherit2 {
    public static void main(String[] args) {
        babydog ob = new babydog("Tommy", "Black", "Cross", 4);
        ob.dogdetails();
        ob.babydogdetails();

    }
}

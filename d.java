class demo {
    String name = "Ajay";
    public void person(){
        System.out.println("Hello "+name);
    }
}

public class d{
    public static void main(String[] args){
        demo ob = new demo();
        System.out.println("Name: "+ob.name);
        ob.person();
    }
}

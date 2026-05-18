class person{
    String name = "Ajay";
    int age = 18;
}

class dog{
    String name = "Tommy";
    String color = "White";
}

public class class1 {
    public static void main(String[] args){
        person ob = new person();
        System.out.println("Name: "+ ob.name+"\n"+"Age: "+ob.age);
        dog obj = new dog();
        System.out.println("Dog name: "+ obj.name+"\n"+"Dog color: "+ obj.color);
    }
}
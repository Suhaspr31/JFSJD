interface A4{
    default void peron(String name, int age){
        System.out.println("Name: "+name+"\nAge: "+age);
    }

    static void dog(String color){
        System.out.println("Color of the dog: "+color);
    }
}

class B7 implements A4{
    public void ddd(String name, int age){
        System.out.println("Name: "+name+"\nAge: "+age);
    }
}
public class interf2 {
    public static void main(String[] args) {
        B7 ob = new B7();
        ob.peron("SPR",22);
        A4.dog("white");
    }
}
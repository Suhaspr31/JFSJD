class Animal{
    String color;
    Animal(String color){
        this.color=color;
    }
    public void A(){
        System.out.println("Color: "+color);
    }
}

class Animal1 extends Animal{
    String name;
    int age;
    Animal1(String color, String name, int age){
        super(color);
        this.name=name;
        this.age=age;
    }
    public void A1(){
        System.out.println("Name: "+name+"\nAge: "+age);
    }
}

class Animal2 extends Animal1{
    String breed;
    Animal2(String color, String name, int age, String breed){
        super(color, name, age);
        this.breed=breed;
    }
    public void A2(){
        System.out.println("Breed: "+breed);
    }
}
public class multilevel2 {
    public static void main(String[] args) {
        Animal2 ob = new Animal2("Black", "Gorilla",5,"Pure");
        ob.A();ob.A1();ob.A2();
    }
}

class dog1{
    String name;
    String color;
    String breed;
    int age;
    dog1(String name, String color, String breed, int age){
            this.name=name;
            this.age=age;
            this.color=color;
            this.breed=breed;
    }
    public void dogdetails(){
        System.out.println("Name: "+name+"\nColor: "+color+"\nBreed: "+breed+"\nAge: "+age);
    }
}
public class construct3 {
    public static void main(String[] args){
        dog1 ob = new dog1("Danny","Brown","Purebreed",8);
        ob.dogdetails();
    }
}

class abed {
    String name;
    int age;
    abed(String name, int age){
        this.name=name;
        this.age=age;
    }
    public void java(){
        System.out.print("Name: "+name+ "\nAge: "+ age);
    }
}

public class construct2{
    public static void main(String[] args){
        abed ob = new abed("Ajay", 18);
        ob.java();
    }
}


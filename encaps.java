class abc4{
    private String name = "Ajay";
    private int age = 24;

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public void setName(String name){
        this.name=name;
    }

    public void setAge(int age){
        this.age=age;
    }
}
public class encaps{
    public static void main(String[] args) {
        abc4 ob = new abc4();
        System.out.println("Name: "+ob.getName()+"\nAge: "+ ob.getAge());
        ob.setName("Suhas");
        ob.setAge(22);
        System.out.println("Name: "+ob.getName()+"\nAge: "+ob.getAge());
    }
}

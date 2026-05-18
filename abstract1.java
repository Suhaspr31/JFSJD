abstract class name1{
    abstract void java();
    abstract void display();
    void js(){
        System.out.println("Hello js");
    }
}

class abhi extends name1{
    public void java(){
        System.out.println("hello java");
    }
    public void display(){
        System.out.println("hello ui");
    }
}
public class abstract1 {
    public static void main(String[] args) {
        abhi ob = new abhi();
        ob.java();
        ob.display();
        ob.js();
    }
}

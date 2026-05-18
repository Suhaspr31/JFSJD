class A{
    public void java(){
        System.out.println("Java Dev");
    }
}

class B extends A{
    public void react(){
        System.out.println("React Dev");
    }
}

public class inherit1 {
    public static void main(String[] args) {
        B ob = new B();
        ob.java();
        ob.react();
    }
}

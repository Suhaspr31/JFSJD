class parent{
    public void demo(){
        System.out.println("Parent class mobile");
    }
}
class child extends parent{
    public void demo(){
        System.out.println("Child class mobile");
    }
}

public class overridingpoly {
    public static void main(String[] args) {
        child c = new child();
        c.demo();
    }
}

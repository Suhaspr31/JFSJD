interface A11{
    void demo12();
    void java1();

}

class B6 implements A11{
    public void demo12(){
        System.out.println("hello demo");
    }
    public void java1(){
        System.out.println("hello java");
    }
}
public class interf1 {
    public static void main(String[] args) {
        A11 ob = new B6();
        ob.demo12();
        ob.java1();
    }
}

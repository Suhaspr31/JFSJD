class outer1{
    class inner1{
        void demo(){
            System.out.println("Inner Class");
        }
    }
    void disp(){
        inner1 i = new inner1();
        i.demo();
    }
}
public class inner2 {
    public static void main(String[] args) {
        outer o = new outer();
        o.disp();
    }
}

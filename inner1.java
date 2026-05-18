class outer{

    class inner{
        void demo(){
            System.out.println("Inner Class");
        }
    }
    public void disp() {
        inner i = new inner();
        i.demo();
    }
}
public class inner1 {
    public static void main(String[] args) {
        outer o = new outer();
        o.disp();
    }
}

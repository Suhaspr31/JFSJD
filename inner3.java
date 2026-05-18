class outer11{
    void demo(){
        class inner11{
            void demo11(){
                System.out.println("Method local inner class");
            }
        }
        inner11 obj = new inner11();
        obj.demo11();
    }
}
public class inner3 {
    public static void main(String[] args) {
        outer11 ob = new outer11();
        ob.demo();
    }
}

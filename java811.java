// LAMBDA Expressions
interface i{
    default void java(){
        System.out.println("Java 8");
    }
    static void python(){
        System.out.println("Python 10");
    }
   // void demo();
    void demo1(int i, int j);
}
//
//class c implements i{
////    void java1{
////        System.out.println("d");
////    }
//}

public class java811 {
    public static void main(String[] args) {
        //type 1
//        i obj = new i() {
//            public void demo() {
//                System.out.println("HE");
//            }
//        };
//        obj.demo();
        // type 2
//        i ob = ()-> System.out.println("Developer");
//        ob.demo();
        // type 3
        i obj1 =(int i, int j)->System.out.println("Developers: "+(i+j));
        obj1.demo1(5,6);
    }
}
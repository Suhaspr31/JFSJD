import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
//class A1e implements Consumer<Integer>
//{
//
//    @Override
//    public void accept(Integer i)
//    {
//        System.out.println(i);
//    }
//    public void add()
//    {
//
//    }
//}
public class java8p4 {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(3,2,7,4,11);
        //Functional Interface
        //1
//        A1e ob = new A1e();
//        l.forEach(ob);
        //2
//        Consumer<Integer> ob = new Consumer<Integer>() {
//            @Override
//            public void accept(Integer i) {
//                System.out.println(i);
//            }
//        };
//        l.forEach(ob);
        //3 JAVA 8
        l.forEach(i->System.out.println(i));

    }
}


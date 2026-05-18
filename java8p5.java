import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;
//
//class dem3 implements Predicate<Integer>{
//
//    @Override
//    public boolean test(Integer i) {
//        return i%2==0;
//    }
//}

public class java8p5 {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(1,6,5,8,2,4);
        Stream<Integer> s = l.stream();
        //1
//        Predicate<Integer> ob = new dem3();
//        //s.forEach(System.out::println); //s.forEach(System.out::println); can't able to perform
//            s.filter(ob)
//                    .forEach(System.out::println);
        //2
        Stream<Integer> s1= s.filter(i -> i%2==0);
        s1.forEach(System.out::println);
        //3
//        Predicate<Integer> ob = new Predicate<Integer>() {
//            @Override
//            public boolean test(Integer i) {
//                return i%2==0;
//            }
//        };
//               s.filter(ob)
//                .forEach(System.out::println);


    }
}
import java.util.Arrays;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.stream.Stream;

//class dem12 implements BinaryOperator<Integer>{
//
//    @Override
//    public Integer apply(Integer i, Integer i2) {
//        return i*i2;
//    }
//}

public class java8p51 {
    public static void main(String[] args) {
        //Filter
        List<Integer> l = Arrays.asList(1,6,5,8,2,4,7,6,3,4,5,2);
//        Stream<Integer> s1 = l.stream();
//        Stream<Integer> s2= s1.filter(i->i%2==0);
//        Stream<Integer> s3 = s2.map(i->i*2);
//        s3.forEach(System.out::println);
        //Reduce
//        BinaryOpearator b = new dem12();
//        int r = s3.reduce(0,b);
//        System.out.println(r);
        //reduced
//        int r = s3.reduce(0,(i,j)->i+j);
//        System.out.println(r);

        //reduced one
        int r = l.stream().filter(i->i%2==0).map(i->i*2).reduce(0,(i,j)->i+j);
        System.out.println(r);

    }
}
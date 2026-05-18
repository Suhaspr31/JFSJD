import java.util.Arrays;
import java.util.List;

public class java8p3 {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(3,2,7,4,11);
        //System.out.println(l);
        //1
//        for(int i = 0; i < 5; i++){
//            System.out.println(l.get(i));
//        }
        //2
//        for(int i:l){
//            System.out.println(i);
//        }
        //3
//        l.forEach(i ->System.out.println(i));
        //4
        l.forEach(System.out::println);
    }
}

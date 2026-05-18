import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class list1 {
    public static void main(String[] args) {
        List<Integer> l = new ArrayList<>();
        l.add(40);
        l.add(50);
        l.add(70);
        System.out.println(l);
        l.remove(2);
        System.out.println(l);
        System.out.println(l.size());
        System.out.println(l.get(1));
        l.set(1, 100);
        System.out.println(l);
        l.remove(0);
        System.out.println(l);
        l.remove(l.size() - 1);
        System.out.println(l);
        System.out.println(l.isEmpty());
        System.out.println(l.contains(100));
        System.out.println(l.indexOf(100));
        System.out.println(l.equals(100));
    }
}
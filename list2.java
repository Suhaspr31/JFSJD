import java.util.LinkedList;

public class list2 {
    public static void main(String[] args) {
        LinkedList<String> l1 = new LinkedList<>();
        l1.add("ABD");
        l1.add("VK");
        System.out.println(l1);
        l1.addFirst("Iyer");
        System.out.println(l1);
        l1.addLast("Dhoni");
        System.out.println(l1);
        //l1.clear();
        l1.contains("Iyer");
        System.out.println(l1);
        l1.get(1);
        System.out.println(l1);
        l1.indexOf("VK");
        System.out.println(l1);
        l1.remove(2);
        System.out.println(l1);
        l1.removeLast();
        System.out.println(l1);
    }
}

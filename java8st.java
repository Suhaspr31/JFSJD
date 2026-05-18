import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class java8st {
    public static void main(String[] args) {
        List<String> l = Arrays.asList("virat","abd","aron","gayle","steyen","ankrish");
        Stream<String> s = l.stream().filter(i-> i.startsWith("a")).filter(i->i.contains("d")).map(String::toUpperCase);
        s.forEach(System.out::println);
    }
}

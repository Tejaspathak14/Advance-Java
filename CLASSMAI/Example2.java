import java.util.*;

public class Example2 {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("java", "stream");

        list.stream()
                .map(s -> s.toUpperCase())
                .forEach(System.out::println);
    }
}
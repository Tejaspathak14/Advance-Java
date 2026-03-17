package classlearn;
import java.util.*;
public class Filtername {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("Tejas");
        list.add("Ashu");
        list.add("Aman");

        list.stream()
                .filter(n -> n.endsWith("n"))
                .forEach(System.out::println);
    }
}

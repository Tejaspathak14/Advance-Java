package classlearn;

import java.util.ArrayList;

public class FilterString {
    public static void main(String[]args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("Tejas");
        list.add("ego");
        list.add("surbhi");

        list.stream()
                .filter(n-> n.contains("e"))
                .forEach(System.out::println);
    }
}

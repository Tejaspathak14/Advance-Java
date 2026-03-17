package classlearn;

import java.util.ArrayList;

public class FilterSalary {
    public static void main(String[]args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(50000);
        list.add(45000);
        list.add(60000);

        list.stream()
                .filter(n-> n>50000)
                .forEach(System.out::println);
    }
}

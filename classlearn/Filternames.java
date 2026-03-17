package classlearn;

import java.util.ArrayList;

public class Filternames {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        list.stream()
                .filter(n -> n % 3 == 0 || n % 5 != 0)
                .forEach(System.out::println);
    }
}
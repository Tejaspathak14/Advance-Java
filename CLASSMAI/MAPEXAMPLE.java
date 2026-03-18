package CLASSMAI;

import java.util.List;
import java.util.Arrays;

public class MAPEXAMPLE {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4);

        list.stream()
                .map(n -> n * 2)
                .forEach(System.out::println);
    }
}
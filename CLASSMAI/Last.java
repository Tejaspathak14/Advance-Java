package CLASSMAI;

import java.util.Arrays;
import java.util.*;

public class Last {
    public static void main(String[]args) {
        List<String> list = Arrays.asList("java", "stream");


        list.stream()
                .map(s ->s.length())
                .forEach(System.out::println);
    }
}

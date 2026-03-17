package classlearn;

import java.util.ArrayList;

public class FilterPrimeNumber {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(25);
        list.add(15);
        list.add(20);
        list.add(7);

        list.stream()
                .filter(n -> isPrime(n))
                .forEach(System.out::println);
    }

    // Method to check prime number
    public static boolean isPrime(int n) {
        if (n <= 1) return false;

        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
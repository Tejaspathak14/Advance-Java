package classlearn;

import java.util.Scanner;

public class Switchlearn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter day name: ");
        String day = sc.nextLine().toLowerCase();

        String result = switch (day) {
            case "monday", "tuesday", "wednesday", "thursday", "friday"
                    -> "Weekday";
            case "saturday", "sunday"
                    -> "Weekend";
            default
                    -> "Invalid Day";
        };

        System.out.println("Day Type: " + result);
    }
}
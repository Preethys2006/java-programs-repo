package basics;

import java.util.*;

public class time {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter time (HH:MM): ");
        String s = sc.next();

        String[] t = s.split(":");

        if(t.length == 2 && t[0].length() == 2 &&
           t[1].length() == 2 &&
           t[0].matches("[0-9]+") &&
           t[1].matches("[0-9]+")) {

            int h = Integer.parseInt(t[0]);
            int m = Integer.parseInt(t[1]);

            if(h >= 0 && h <= 23 && m >= 0 && m <= 59) {
                System.out.println("Valid Time");
            }
            else {
                System.out.println("Invalid Time");
            }
        }
        else {
            System.out.println("Invalid Time");
        }
    }
}
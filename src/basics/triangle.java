package basics;

import java.util.*;

public class triangle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter 3 sides: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if(a+b>c && b+c>a && a+c>b) {
            System.out.println("Triangle is possible");
        }
        else {
            System.out.println("Triangle is not possible");
        }
    }
}
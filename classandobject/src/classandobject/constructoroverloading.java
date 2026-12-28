package classandobject;

import java.util.*;

public class constructoroverloading {

    static class student {

        int id;
        String name;
        int marks;

      
        student() {
            id = 0;
            name = "Unknown";
            marks = 0;
        }

        
        student(int i, String n) {
            id = i;
            name = n;
            marks = 0;
        }

        
        student(int i, String n, int m) {
            id = i;
            name = n;
            marks = m;
        }

        void display() {
            System.out.println("ID: " + id);
            System.out.println("Name: " + name);
            System.out.println("Marks: " + marks);
            System.out.println();
        }
    }

    public static void main(String[] args) {

        student s1 = new student();

        student s2 = new student(101, "Anu");

        student s3 = new student(102, "Ravi", 90);

        s1.display();
        s2.display();
        s3.display();
    }
}
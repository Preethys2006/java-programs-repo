package classandobject;

class StudentDetails {

    int rollno;
    String name;

    static String college = "kite";

    StudentDetails(int rollno, String name) {
        this.rollno = rollno;
        this.name = name;
    }

    void display() {
        System.out.println(rollno);
        System.out.println(name);
        System.out.println(college);
    }
}

public class staticmember {

    public static void main(String[] args) {

        StudentDetails s1 = new StudentDetails(10, "sri");
        StudentDetails s2 = new StudentDetails(11, "jam");

        s1.display();
        s2.display();
    }
}
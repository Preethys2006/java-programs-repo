package classandobject;

class student {

    private int age;

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}

public class getterandsetter {

    public static void main(String[] args) {

        student s = new student();

        s.setAge(24);

        System.out.println(s.getAge());
    }
}
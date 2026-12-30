package inheritance;

class animal3 {

    void eat() {
        System.out.println("Animal eats");
    }
}

class dog3 extends animal3 {

    void bark() {
        System.out.println("Dog barks");
    }
}

interface pet {

    void play();
}

class puppy2 extends dog3 implements pet {

    public void play() {
        System.out.println("Puppy plays");
    }

    void weep() {
        System.out.println("Puppy weeps");
    }
}

public class hybrid {

    public static void main(String[] args) {

        puppy2 p = new puppy2();

        p.eat();
        p.bark();
        p.play();
        p.weep();
    }
}
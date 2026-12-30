package inheritance;
class animal2{
	void eat() {
		System.out.println("This animal eats");
	}
}
class dog2 extends animal2{
	void bark() {
		System.out.println("Dog barks");
	}
}
class cat extends animal2{
	void meow() {
		System.out.println("cat can meow");
	}
}

public class hierarchical {

	public static void main(String[] args) {
	cat c=new cat();
	 c.eat();
     c.meow();

     dog2 d = new dog2();

     d.eat();
     d.bark();
		

	}

}

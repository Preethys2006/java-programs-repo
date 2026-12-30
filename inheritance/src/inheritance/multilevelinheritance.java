package inheritance;
class animal1{
	void eat() {
		System.out.println("Eating");
	}
}
class dog1 extends animal1{
	void bark() {
		System.out.println("Dog barks");
	}
}
class puppy extends dog1{
	void weep() {
		System.out.println("puppy weeps");
	}
}
public class multilevelinheritance {

	public static void main(String[] args) {
		puppy p=new puppy();
		p.eat();
		p.bark();
		p.weep();
		

	}

}

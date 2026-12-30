package inheritance;
class animal{  //parent or super class
	//variables
	//methods   
	void eat() {
		System.out.println("Animals can eat");
	}
	              
}
class dog extends animal {    //child or sub class
	//add variables
	//add methods
	void bark() {
		System.out.println("Dog is barking");
	}
}

public class singlinheritance {

	public static void main(String[] args) {
		dog d=new dog();
		d.bark();
		d.eat();
		

	}

}

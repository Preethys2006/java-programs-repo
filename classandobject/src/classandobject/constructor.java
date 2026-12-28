package classandobject;
import java.util.*;
public class constructor {
	static class basic{
		int id;
		String name;
		basic(){
		   id=101;
		   name="Sri";
		   System.out.println("Constructor called");
		}
		void display() {
			System.out.println(id);
			System.out.println(name);
		}
	}

	public static void main(String[] args) {
		basic b1=new basic();
		b1.display();

	}

}

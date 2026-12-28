package classandobject;
import java.util.*;
public class example {
  static class car{
	  String colour="green";
	  int speed=0;
	  void accelerate() {
		  speed=speed+20;
	  }
	  void brake() {
		  speed=0;
	  }
	  void display() {
		  System.out.println("colour:"+colour);
		  System.out.println("speed:"+speed);
		  }
        	 
         }
	public static void main(String[] args) {
		 car s1=new car();
		 //car s2=new car();
		 s1.display();
		 s1.accelerate();
		 s1.display();
		 s1.brake();
		 s1.display();
		 

	}

}

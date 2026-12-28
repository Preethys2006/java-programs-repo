package classandobject;
import java.util.*;
public class paramaterizedconstructor {
	static class student{
		int id;
		String name;
		student (int i,String n){
			id =i;
			name=n;
		}
		void display() {
			System.out.println("ID:"+id);
			System.out.println("NAME:"+name);
		}
	}

	public static void main(String[] args) {
		student s1=new student(45,"Arun");
		student s2=new student(34,"anu");
		student s3=new student(48,"abi");
		s1.display();
		s2.display();
		s3.display();
		

	}

}

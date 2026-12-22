package stringbuilder;
import java.util.regex.*;
import java.util.*;

public class validpassword {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the password:");
		String password=sc.nextLine();
		if(password.matches("(?=.*[A-z])(?=.*[a-z])(?=.*[0-9])(?=.*[A-z])(?=.*[~!@#$%^&*?.,/;']).{8,}")) {         //(?=.*[a-z]) atleast one loewercase alphbet
			System.out.println("Valid Password");
		} else {                                                                                                       //?=.*------>positive lookup
			System.out.println("InValid Password");
		}

	}

}


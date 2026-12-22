package stringbuilder;
import java.util.regex.*;
import java.util.*;

public class checkthe10digitphnum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enetr the mobile number:");
		String mobile=sc.nextLine();
		if(mobile.matches("[0-9]{10}")) {
			System.out.println("Valid Mobile Number");
		}else {
			System.out.println("InValid ");
		}
	}

}

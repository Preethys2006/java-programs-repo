package stringbuilder;
import java.util.*;

public class stringpalidrome {

	public static void main(String[] args) {
	String s="Malayalam";
	s=s.toLowerCase();
	String result="";
	
	for(int i=s.length()-1;i>=0;i--) {
		result=result+s.charAt(i);
		
		
}
	System.out.println(result);
	if(result.equals(s)) {
		System.out.println("Palindrome");
	}else {
		System.out.println("Not Palindrome");
	}

}
}



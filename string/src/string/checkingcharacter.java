package string;
import java.util.*;

public class checkingcharacter {

	public static void main(String[] args) {
		String s="Preethy";
		char ch='x';
		boolean found=false;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)==ch) {
				found = true;
				break;
			}
		}
		if(found) {
			System.out.println("Found");
		}else {
		System.out.println(" Not Found");

	}

}
}

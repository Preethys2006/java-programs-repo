package stringbuilder;
import java.util.*;

public class pangram {   // the quick brown fox jumps over the lazy dog
                             // above sentence contains all 26 alphabets
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the sentence");
		String s=sc.nextLine();
		s=s.toLowerCase();
		boolean pangram=true;
		for(char ch='a';ch<='z';ch++) {
			if(s.indexOf(ch)==-1) {
				pangram=false;
				break;
			}
		}
		if(pangram) {
			System.out.println("Pangram");
		}else {
			System.out.println("Not Pangram");
		}
		

	}

}

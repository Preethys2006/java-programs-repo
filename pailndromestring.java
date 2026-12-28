package String2;
import java.util.*;
public class pailndromestring {

	public static void main(String[] args) {
		String arr[] = {"madam", "apple", "level", "hello", "mom"};
		
		for(int i=0;i<arr.length;i++) {
			String rev="";
			
			for(int j=arr[i].length()-1;j>=0;j--) {
			rev=rev+arr[i].charAt(j);
					
		}
			if(arr[i].equals(rev)) {
				System.out.println(rev);
			}

	}

	}
}

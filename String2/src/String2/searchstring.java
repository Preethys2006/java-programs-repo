package String2;
import java.util.*;

public class searchstring {

	public static void main(String[] args) {
		String arr[] = {"apple", "banana", "orange", "apple", "madam","banana"};
		
		String s="banana";
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]==s) {
				System.out.println(i);
				
			}
			
		}
		

		
	}

}


	

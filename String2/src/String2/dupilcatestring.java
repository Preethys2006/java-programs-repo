package String2;
import java.util.*;

public class dupilcatestring {

	public static void main(String[] args) {
		String arr[] = {"apple", "banana", "orange", "apple", "madam","madam"};
		String s="";
		
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				
			
			if(arr[i]==arr[j]) {
				System.out.println(arr[i]+" ");
				
			}
			
		}
		

		
	}



}
}

package String2;
import java.util.*;

public class countpaticularchending {

	public static void main(String[] args) {
		String arr[] = {"apple", "banana", "orange", "apple", "madam"};
		int count=0;
		char c='e';
		for(int i=arr.length-1;i>=0;i--) {
			char ch=arr[i].charAt(arr[i].length()-1);
			if(ch==c) {
				count++;
			}
			
		}
		System.out.println(count);

		
	}

}

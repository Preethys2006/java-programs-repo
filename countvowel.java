package String2;
import java.util.*;

public class countvowel {

	public static void main(String[] args) {
		String arr[] = {"apple", "banana", "orange", "apple", "madam"};
		int count=0;
		for(int i=0;i<arr.length;i++) {
			char ch=arr[i].charAt(0);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
				count++;
			}
			
			
		}
		System.out.println(count);

	}

}

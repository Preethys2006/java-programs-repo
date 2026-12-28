package String2;
import java.util.*;
public class percentagescoredabove75 {

	public static void main(String[] args) {
		int arr[]= {88,65,99,71,44,21};
		int sum=0;
		
		
		int count=0;
		for(int i=0;i<arr.length;i++) {
		
			if(arr[i]>75) {
				count++;
				sum=sum+arr[i];
				int percentage=count*100/arr.length;
				
				
				
			}
			
		}
		int percentage=count*100/arr.length;
		System.out.println("Number of students scored Above 75 is:"+count);
		System.out.println(percentage+"%");
		
	}

}

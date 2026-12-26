package String2;
import java.util.*;
public class differencebetweenhighandlow {

	public static void main(String[] args) {
		int arr[]= {88,65,99,71,44,21};
		int max=arr[0];
		int min =arr[0];
		int diff=0;
		
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]>max) {
				max=arr[i];
		}
		    if(arr[i]<min) {
		    	min=arr[i];
			
		}
		    diff=max-min;
		   
		    

	}
		 System.out.println(diff);

		
}
}
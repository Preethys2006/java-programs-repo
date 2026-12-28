package String2;
import java.util.*;
public class secondhighestmark {

	public static void main(String[] args) {
		int arr[]= {88,65,99,71,44,21};
		int max=arr[0];
		int second=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
			if(arr[i]<max && arr[i]>second) {
				second=arr[i];
			}
		}
		System.out.println("Second highest:"+second);
	}

	}



	

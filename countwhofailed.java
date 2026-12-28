package String2;
import java.util.*;
public class countwhofailed {

	public static void main(String[] args) {
		int arr[]= {88,65,99,71,44,21,12};
		int count=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<35) {
				count++;
			}
		}
		System.out.println("Students scored below FAILED is:"+count);
	}

	


	}


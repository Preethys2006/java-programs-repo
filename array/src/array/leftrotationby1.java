package array;
import java.util.*;

public class leftrotationby1 {

	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5};
		int n=arr.length;
		int k=2;
		int first=arr[0];
		for (int r=1;r<=k;r++) {
			
			for(int i=0;i<n-1;i++) {
				arr[i]=arr[i+1];
			}
			
			
		}
		arr[n-1]=first;
		System.out.println(arr[n-1]+" ");

	}

}

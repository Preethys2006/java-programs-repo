package String2;
import java.util.*;
public class averagemark {

	public static void main(String[] args) {
	int arr[]= {88,65,99,71,44,21};
	int avg=0;
	int sum=0;
	for(int i=0;i<arr.length;i++) {
		sum=sum+arr[i];
		
		avg=sum/6;
		
		
	}
	System.out.println("average:"+avg);

	}

}

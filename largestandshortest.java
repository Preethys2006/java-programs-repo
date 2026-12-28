package String2;
import java.util.*;
public class largestandshortest {

	public static void main(String[] args) {
		String arr[] = {"apples", "banan", "orge", "app", "am"};
		String large=arr[0];
		String shortest=arr[0];
		for(int i=0; i<arr.length;i++) {
			if(large.length()<arr[i].length()) {
				large=arr[i];
				
				
			}
			if(shortest.length()>arr[i].length()) {
				shortest=arr[i];
			}
		}
		System.out.println(large);
		System.out.println(shortest);
	}

}

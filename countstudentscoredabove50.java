package String2;
import java.util.*;
public class countstudentscoredabove50 {

	public static void main(String[] args) {
		int arr[]= {88,65,99,71,44,21};
		int count=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>50) {
				count++;
			}
		}
		System.out.println("Students scored above 50 is:"+count);
	}

	}


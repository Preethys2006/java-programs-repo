package array;
import java.util.*;

public class adamnum {

	public static void main(String[] args) {
		int n=14;
		int temp=n;
		int rev=0;
		int rev2=0;
		
		while(temp>0) {
			
			int digit=temp%10;
			rev=rev*10+digit;
			temp=temp/10;
			
		}
		
			int squ=rev*rev;
			int org=n*n;
			while(org>0) {
				
				int digit=org%10;
				rev2=rev2*10+digit;
				org=org/10;

			}
			if(squ==rev2 ) {
				System.out.println("Adams number:"+n);
			}
			else {
				System.out.println("Not Adams number:"+n);
			}

		}
		
	}




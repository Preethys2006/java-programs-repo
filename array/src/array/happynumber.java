package array;
import java.util.*;

public class happynumber {

	public static void main(String[] args) {
		int temp=19;
		int n=temp;;
		int rev=0;
		int squ2=0;
		
		while(n>0) {
			
			int digit=n%10;
			rev=rev*10+digit;
			n=n/10;
			int squ=digit*digit;
		    squ2=squ2+squ;
		   
		    }
		 int squ1=squ2;
		 if(squ1==1) {
			 System.out.println("Happy number");
		 }
		 else {
			 System.out.println(" not Happy number");
		 }
		     
		

	}

}

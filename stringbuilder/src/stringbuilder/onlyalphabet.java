package stringbuilder;
import java.util.*;

public class onlyalphabet {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		s=s.toLowerCase();
		
		char arr[]=s.toCharArray();
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>='a'&& arr[i]<='z') {
				System.out.print(arr[i]);
				
			}
		}
		

	}

}

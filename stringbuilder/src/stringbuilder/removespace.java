package stringbuilder;
import java.util.*;

public class removespace {

	public static void main(String[] args) {
		String s="He llo";
		char arr[]=s.toCharArray();
		
		
		for(int i=0;i<s.length();i++) {
			for(int j=i+1;j<s.length();j++) {
				
			
			if(arr[i]==' ') {
			char temp=arr[i];
			arr[i]=arr[j];
			arr[j]=temp;
			
			
		}
				
				
			
		}
	}
		for(int i=0;i<arr.length;i++) {
		    if(arr[i]!=' ') {
		System.out.print(arr[i]);
	}
}
}
}



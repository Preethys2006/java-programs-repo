package string;
import java.util.Scanner;

public class convertconsonanttohash {
	public static void main(String[] aegs) {
		String s="Hello";
		
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
				if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
					System.out.print(ch);
				}else {
					System.out.print("#");
					
				}
				
			}
		}
		
	}




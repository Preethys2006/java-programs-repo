package program;
import java.util.*;

public class countdigit {

	public static void main(String[] args) {
		int a=123456;
		int count=0;
		while(a>0) {
			count++;
			a=a/10;
			
		}
		System.out.println(count);
		

	}

}

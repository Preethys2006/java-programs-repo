package methods;
import java.util.*;
public class parameterpassing {
	static void increment(int x) {           //step - 3  copy
		x--;                                 //step - 4   decrement    
		System.out.println(x);                //step - 5 print
		
	}

	public static void main(String[] args) {   //code start from main   
		
		int a=10,b=15;                   //step -1 
		increment(b);                     //step -2 call
		System.out.println(b);             //step - 6  print
 
	}

}

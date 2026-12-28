package String2;
import java.util.*;
public class frequencystring {

	public static void main(String[] args) {
		String arr[] = {"apple", "banana", "orange", "apple", "madam","madam"};
		
             
		for(int i = 0; i < arr.length; i++) {
		        	int count =0;
		        	boolean dupilcate=false;

		            for(int j = i + 1; j < arr.length; j++) {

		                if(arr[i].equals(arr[j])) {
		                    count++;
		                    
		                }
		                duplicate=true;
		                	
		                }
		               

		               
		               
		            }
		            System.out.println(arr[i]+" "+count);
		           
		        }
		       
		    }
		}
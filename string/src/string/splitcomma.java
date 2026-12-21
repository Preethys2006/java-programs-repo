package string;
import java.util.*;

public class splitcomma {

	public static void main(String[] args) {
		String s="Java,c,c++,python";
		String arr[]=s.split(",");                   //split - split -,  ,.,..... everything
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}

	}

}

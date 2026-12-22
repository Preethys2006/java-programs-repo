package stringbuilder;
import java.util.*;

public class stringbuffer {  //modify the OG object already created

	public static void main(String[] args) {
		StringBuffer sb=new StringBuffer("java");
		sb.append(" Programming");
		sb.insert(4, " Language");
		System.out.println(sb);
		

	}

}

package stringbuilder;
import java.util.regex.*;

public class alphabet {

	public static void main(String[] args) {
		String s="Hello123";
		Pattern p=Pattern.compile("[a-zA-Z]+");  //storing
		Matcher m=p.matcher(s);  //Searching
		if(m.find()) {
			System.out.print("Found:"+m.group());  //matching element will be printed
		}

	}



		

	}



package stringbuilder;
import java.util.regex.*;
import java.util.regex.Pattern;            //pattern,matcher - are class

public class regexexpression {

	public static void main(String[] args) {
		String s="Hello123";
		Pattern p=Pattern.compile("[\\w]+");  //storing
		Matcher m=p.matcher(s);  //Searching
		if(m.find()) {
			System.out.print("Found:"+m.group());  //matching element will be printed
		}

	}

}

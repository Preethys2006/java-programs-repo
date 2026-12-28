package classandobject;
import java.util.*;
public class objectidentifier {
	static class basic{
		int id;
		String name;
	}

	public static void main(String[] args) {
		basic b1=new basic();
		basic b2=new basic();
		b1.id=101;
		b1.name="Anu";
		b2.id=101;
		b2.name="Anu";
		System.out.println(b1==b2);
		

	}

}

package datetimeformat;
import java.time.*;
import java.time.format.*;

public class currentdatetimetogether {

	public static void main(String[] args) {
		LocalDateTime time=LocalDateTime.now();
		DateTimeFormatter s=DateTimeFormatter.ofPattern(" dd-MM-yyyy hh:mm:ss a");
		System.out.println(time.format(s));
		

	}

}

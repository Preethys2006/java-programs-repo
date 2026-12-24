package datetimeformat;
import java.time.*;
import java.time.format.*;

public class currenttime {

	public static void main(String[] args) {
		LocalTime time=LocalTime.now();
		DateTimeFormatter s=DateTimeFormatter.ofPattern("hh:mm:ss a");
		System.out.println(time.format(s));
		

	}

}

package datetimeformat;
import java.time.*;
import java.time.format.*;
public class currentdate {

	public static void main(String[] args) {
		LocalDate date=LocalDate.now();
		DateTimeFormatter s=DateTimeFormatter.ofPattern("dd*MM*yyyy");
		System.out.println(date.format(s));
		

	}

}

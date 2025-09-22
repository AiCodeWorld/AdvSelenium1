package Practice_Module1;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class date {
	public static void main(String[] args) {
		Date d = new Date();
		System.out.println(d);
		
		SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
		String formatdate = sim.format(d);
		System.out.println(formatdate);
		
		Calendar calender = sim.getCalendar();
		calender.add(calender.DAY_OF_MONTH, 30);
		String required = sim.format(calender.getTime());
		System.out.println(required);

	}
}

package genericUtility_Manualtestcases;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class JavaBasics {

	public static void main(String[] args) {
		Date dateObj=new Date();
		System.out.println(dateObj.toString());
		
		//For specific date use simpledateformat
	    SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd");
		String actdate = sim.format(dateObj);
		System.out.println(actdate);
		
		//Capturing date for next 30 days or prevoius 30 days
		Calendar cal=sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH,30);
		String dateRequiries = sim.format(cal.getTime());
		System.out.println(dateRequiries);
		
	}

}

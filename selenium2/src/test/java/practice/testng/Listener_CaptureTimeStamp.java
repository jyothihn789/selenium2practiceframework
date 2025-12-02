package practice.testng;

import java.time.LocalDate;

public class Listener_CaptureTimeStamp {

	public static void main(String[] args) {
	//String time = new Date(0).toString().replace(" ", "_").replace(":", " ");
	//System.out.println(time);
		
//		
		
		String time=LocalDate.now().toString().replace(" ", "_").replace(":", " ");
		System.out.println(time);
		
	

	}

}

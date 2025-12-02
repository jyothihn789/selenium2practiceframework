package config_anno_imple_realpro_contact;

import org.testng.annotations.Test;

import com.comcast.crm.objectrepositoryutility.ContactInfopage;
import com.comcast.crm.objectrepositoryutility.ContactPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import testng_com.crm.genericbaseUtility.BaseClass;

public class CreateContactWithSupportDateTest extends BaseClass {
	@Test
	public void createContactWithSupportDateTest() throws Throwable {
		// testscript data
		String lastName = eLib.getDataFromExcel("contact", 7, 2) + jLib.getRandomNumber();

		// navigate to contact module
		HomePage hp = new HomePage(driver);
		hp.getContactlnk().click();

		// click on create contact button
		ContactPage cp = new ContactPage(driver);
		cp.getContactBtn().click();

		String startDate = jLib.getSystemDateYYYYMMDD();
		String enddate = jLib.getrequiredDateYYYYMMDD(30);

		// Create last name
		ContactInfopage cip = new ContactInfopage(driver);
		cip.contactWithSupportDate(lastName, startDate, enddate);

		// Verify start date and end date info expected result
		String actStartDate = cp.getActStartdate().getText();
		if (actStartDate.equals(startDate)) {
			System.out.println(startDate + "information is verified ==PASS");
		} else
			System.out.println(startDate + "information is not verified==FAIL");

		String actEndDate = cp.getActEnddate().getText();
		if (actEndDate.equals(enddate)) {
			System.out.println(enddate + "information is verified ==PASS");
		} else
			System.out.println(enddate + "information is verified==FAIL");

	}

}

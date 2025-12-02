package config_anno_imple_realpro_contact;

import org.testng.annotations.Test;

import com.comcast.crm.objectrepositoryutility.ContactInfopage;
import com.comcast.crm.objectrepositoryutility.ContactPage;
import com.comcast.crm.objectrepositoryutility.CreatingNewContactPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import testng_com.comcast.crm.basetest.BaseClass;



public class CreateContacttest extends BaseClass {
	@Test
	public void createContacttest() throws Throwable {
		
		//read testscript data from excelfile//generate random number
		String lastName = eLib.getDataFromExcel("contact",1 ,2)+jLib.getRandomNumber();
		
		//navigate to contact module
		HomePage hp=new HomePage(driver);
		hp.getContactlnk().click();
		
		//click on create contact button
		ContactPage cp=new ContactPage(driver);
		cp.getContactBtn().click();
		
		//Create contact
		CreatingNewContactPage ccp=new CreatingNewContactPage(driver);
		ccp.crateContact(lastName);
		
		//Verify lastname info expected result
		ContactInfopage cip=new ContactInfopage(driver);
		String actLastName = cip.getLastName().getText();
		
		if(actLastName.equals(lastName)) {
			System.out.println(lastName + "information is verified ==PASS");
		}else
			System.out.println(lastName + "information is verified==FAIL");
		
	}

}

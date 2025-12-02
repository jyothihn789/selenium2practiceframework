package config_anno_imple_realProjectorg;

import org.testng.annotations.Test;

import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationsPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;

import testng_com.comcast.crm.basetest.BaseClass;

public class CreateOrganizationWithPhoneNumber extends BaseClass {

	@Test
	public void createOrganizationWithPhoneNumber() throws Throwable {

		// read testscript data from excelfile//generate the random number

		String orgname = eLib.getDataFromExcel("org", 7, 2) + jLib.getRandomNumber();
		String phoneNumber = eLib.getDataFromExcel("org", 7, 3);

		// navigate to organization module
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();

		// click on create organization button
		OrganizationsPage onp = new OrganizationsPage(driver);
		onp.getCreateNewOrgBtn().click();

		// Enter all the details
		CreatingNewOrganizationsPage cno = new CreatingNewOrganizationsPage(driver);
		cno.createOrg1(orgname, phoneNumber);

		// Verify Header phone number info expected result
		OrganizationInfoPage oip1 = new OrganizationInfoPage(driver);
		String actphoneNumber = oip1.getPhoneNumMsg().getText();
		if (actphoneNumber.contains(phoneNumber)) {
			System.out.println(phoneNumber + "is verified==PASS");
		} else {
			System.out.println(phoneNumber + "is verified==FAIL");

		}
	
	}
}

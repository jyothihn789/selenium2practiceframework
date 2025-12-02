package config_anno_imple_realpro_contact;

import org.testng.annotations.Test;

import com.comcast.crm.objectrepositoryutility.ContactInfopage;
import com.comcast.crm.objectrepositoryutility.ContactPage;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationsPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;

import testng_com.crm.genericbaseUtility.BaseClass;

public class CreateContactwithorgtest extends BaseClass {
	@Test
	public void createContactwithorgtest() throws Throwable {

		// testscript data
		String orgname = eLib.getDataFromExcel("contact", 7, 2) + jLib.getRandomNumber();
		String contactLastName = eLib.getDataFromExcel("contact", 7, 3) + jLib.getRandomNumber();

		// navigate to organization module
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();
		// click on create organization button
		OrganizationsPage op = new OrganizationsPage(driver);
		op.getCreateNewOrgBtn().click();
		// Enter all the details create new organization
		CreatingNewOrganizationsPage cno = new CreatingNewOrganizationsPage(driver);
		cno.createOrg(orgname);

		// Verify Header Orgname info expected result
		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		String headerInfo = oip.getHeaderText().getText();

		if (headerInfo.contains(orgname)) {
			System.out.println(orgname + "header verified==PASS");
		} else
			System.out.println(orgname + "header verified==FAIL");

		// Navigate to contact module
		hp.getContactlnk().click();

		// click on create contact button
		ContactPage cp = new ContactPage(driver);
		cp.getContactBtn().click();

		// Create last name
		ContactInfopage cip = new ContactInfopage(driver);
		cip.createContactWithOrg(contactLastName, orgname);

	}

}

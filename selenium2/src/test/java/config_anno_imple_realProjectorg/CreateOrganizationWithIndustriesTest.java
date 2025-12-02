package config_anno_imple_realProjectorg;

import org.testng.annotations.Test;

import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationsPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;

import testng_com.comcast.crm.basetest.BaseClass;

public class CreateOrganizationWithIndustriesTest extends BaseClass {
	@Test
	public void createOrganizationWithIndustriesTest() throws Throwable {

		// read testscript data from excelfile//generate the random number
		String orgname = eLib.getDataFromExcel("org", 4, 2) + jLib.getRandomNumber();
		String industry = eLib.getDataFromExcel("org", 4, 3);
		String type = eLib.getDataFromExcel("org", 4, 4);

		// navigate to organization module
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();

		// click on create organization button
		OrganizationsPage onp = new OrganizationsPage(driver);
		onp.getCreateNewOrgBtn().click();

		// Enter all the details create new organization
		CreatingNewOrganizationsPage cop = new CreatingNewOrganizationsPage(driver);
		cop.createOrgWithIndustries(orgname, industry, type);

		// Verify the industry and type information
		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		String actIndustries = oip.getIndustry().getText();
		String actType = oip.getType().getText();
		if (actIndustries.contains(industry)) {
			System.out.println(industry + "information is verified==PASS");
		} else
			System.out.println(industry + "information is not verified==FAIL");

		if (actType.contains(type)) {
			System.out.println(type + "information is verified==PASS");
		} else
			System.out.println(type + "information is not verified==FAIL");
	}

}

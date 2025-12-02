package com.comcast.crm.contacttest;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.comcast.crm.objectrepositoryutility.ContactInfopage;
import com.comcast.crm.objectrepositoryutility.ContactPage;
import com.comcast.crm.objectrepositoryutility.CreatingNewContactPage;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationsPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;

import testng_com.comcast.crm.basetest.BaseClass;
/**
 * @author jyothi
 */
@Listeners(com.comcast.crm.listenerutility.ListenerImplementationClass.class)


public class CreateContactTest extends BaseClass {
	@Test(groups = { "smokeTest", "regressionTest" })
	public void createContacttest() throws Throwable {

		/* read testscript data from excelfile//generate random number*/
		String lastName = eLib.getDataFromExcel("contact", 1, 2) + jLib.getRandomNumber();

		/* navigate to contact module */
		HomePage hp = new HomePage(driver);
		hp.getContactlnk().click();

		/* click on create contact button*/
		ContactPage cp = new ContactPage(driver);
		cp.getContactBtn().click();

		/* Create contact*/
		CreatingNewContactPage ccp = new CreatingNewContactPage(driver);
		ccp.crateContact(lastName);

		/*Verify lastname info expected result */
 		ContactInfopage cip = new ContactInfopage(driver);
		String actLastName = cip.getLastName().getText();
		

		/*if (actLastName.equals(lastName)) {
			System.out.println(lastName + "information is verified ==PASS");
		} else
			System.out.println(lastName + "information is verified==FAIL");
		*/
		 
		 SoftAssert soft=new SoftAssert();
		 soft.assertEquals(actLastName, lastName);
		 soft.assertAll();
	}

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
		boolean status = headerInfo.contains(orgname);
		Assert.assertEquals(status, true);
		/*if (headerInfo.contains(orgname)) {
			System.out.println(orgname + "header verified==PASS");
		} else
			System.out.println(orgname + "header verified==FAIL");
			*/

		// Navigate to contact module
		hp.getContactlnk().click();

		// click on create contact button
		ContactPage cp = new ContactPage(driver);
		cp.getContactBtn().click();

		// Create last name
		ContactInfopage cip = new ContactInfopage(driver);
		cip.createContactWithOrg(contactLastName, orgname);

	}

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
		Assert.assertEquals(actStartDate,startDate);
	/*	if (actStartDate.equals(startDate)) {
			System.out.println(startDate + "information is verified ==PASS");
		} else
			System.out.println(startDate + "information is not verified==FAIL");
		*/
		String actEndDate = cp.getActEnddate().getText();
		Assert.assertEquals(actEndDate, enddate);
		/*if (actEndDate.equals(enddate)) {
			System.out.println(enddate + "information is verified ==PASS");
		} else
			System.out.println(enddate + "information is verified==FAIL");
			*/
		driver.quit();

	}

}

package com.comcast.crm.orgtest;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationsPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;

import testng_com.comcast.crm.basetest.BaseClass;

@Listeners(com.comcast.crm.listenerutility.ListenerImplementationClass.class)
public class CreateOrganizationTest extends BaseClass {
	@Test(groups = "smokeTest")
	public void createOrganizationTest() throws Throwable {

		UtilityClassObject.getTest().log(Status.INFO, "read data from excel");
		String orgname = eLib.getDataFromExcel("org", 10, 2) + jLib.getRandomNumber();

		// navigate to organization module
		UtilityClassObject.getTest().log(Status.INFO, "navigate to org page");
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();

		// click on create organization button
		UtilityClassObject.getTest().log(Status.INFO, "navigate to create org page");
		OrganizationsPage onp = new OrganizationsPage(driver);
		onp.getCreateNewOrgBtn().click();

		// Enter all the details create new organization
		UtilityClassObject.getTest().log(Status.INFO, "crate a new org");
		CreatingNewOrganizationsPage cnop = new CreatingNewOrganizationsPage(driver);

		cnop.createOrg(orgname);
		UtilityClassObject.getTest().log(Status.INFO, orgname + "=======>create a new org");

		// Verify Header msg Expected result
		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		String actOrgName = oip.getHeaderMsg().getText();
		if (actOrgName.contains(orgname)) {
			System.out.println(orgname + "name is verified==PASS");
		} else {
			System.out.println(orgname + "name is not verified==FAIL");
		}

	}

	@Test(groups = "regressionTest")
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

	@Test(groups = "regressionTest")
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

package practice.pom.repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.objectrepositoryutility.ContactInfopage;
import com.comcast.crm.objectrepositoryutility.ContactPage;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationsPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;

public class CreateContactwithorgtest {

	public static void main(String[] args) throws Throwable {
		// Create Object
		FileUtility fLib = new FileUtility();
		ExcelUtility eLib = new ExcelUtility();
		JavaUtility jLib = new JavaUtility();

		// get the value based on key
		String BROWSER = fLib.getDataFromPropertiesFile("browser");
		String URL = fLib.getDataFromPropertiesFile("url");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");

		// read testscript data from excelfile
		String orgname = eLib.getDataFromExcel("contact", 7, 2) + jLib.getRandomNumber();
		String contactLastName = eLib.getDataFromExcel("contact", 7, 3) + jLib.getRandomNumber();

		WebDriver driver = null;
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		}
		if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}

		// login to app
		LoginPage lp = new LoginPage(driver);
		lp.loginToapp(URL, USERNAME, PASSWORD);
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

		/*
		 * driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		 * 
		 * 
		 * headerInfo =
		 * driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText(); if(
		 * headerInfo .equals(contactLastName)) { System.out.println( contactLastName+
		 * "header verified==PASS"); }else System.out.println(contactLastName+
		 * "header verified==FAIL");
		 * 
		 * String actOrgName =
		 * driver.findElement(By.id("mouseArea_Organization Name")).getText(); if(
		 * actOrgName .equals(orgname)) { System.out.println(orgname +
		 * "is verified==PASS"); }else System.out.println(orgname +
		 * "is verified==FAIL");
		 * 
		 */

		driver.quit();

	}

}

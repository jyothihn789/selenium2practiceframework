package practice.pom.repository;

import java.time.Duration;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.objectrepositoryutility.ContactInfopage;
import com.comcast.crm.objectrepositoryutility.ContactPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;

public class CreateContactWithSupportDateTest {

	public static void main(String[] args) throws Throwable {
		// create object
		FileUtility fLib = new FileUtility();
		ExcelUtility eLib = new ExcelUtility();
		JavaUtility jLib = new JavaUtility();

		String BROWSER = fLib.getDataFromPropertiesFile("browser");
		String URL = fLib.getDataFromPropertiesFile("url");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");

		String lastName = eLib.getDataFromExcel("contact", 7, 2) + jLib.getRandomNumber();

		// launch the browser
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
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		LoginPage lp = new LoginPage(driver);
		lp.loginToapp(URL, USERNAME, PASSWORD);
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

		// logout

		hp.logout();
		driver.quit();

	}

}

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
import com.comcast.crm.objectrepositoryutility.CreatingNewContactPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;

public class CreateContacttest {

	public static void main(String[] args) throws Throwable {
		//Create objects
		FileUtility fLib=new FileUtility();
		ExcelUtility eLib=new ExcelUtility();
		JavaUtility jLib=new JavaUtility();
		
		//read common data
		String BROWSER = fLib.getDataFromPropertiesFile("browser");
		String URL = fLib.getDataFromPropertiesFile("url");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");
		
	
		
		//read testscript data from excelfile//generate random number
		String lastName = eLib.getDataFromExcel("contact",1 ,2)+jLib.getRandomNumber();
		
		//Launch the browser
		WebDriver driver=null;
		if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
		}if(BROWSER.equals("firefox")) {
			driver=new FirefoxDriver();
		}if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}else {
				driver=new ChromeDriver();
		}
				
		//login to app
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		//driver.manage().window().maximize();
		LoginPage lp=new LoginPage(driver);
		lp.loginToapp(URL,USERNAME,PASSWORD);
		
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
		
		 //logout
		hp.logout();
		
		driver.quit();
		





	}

}

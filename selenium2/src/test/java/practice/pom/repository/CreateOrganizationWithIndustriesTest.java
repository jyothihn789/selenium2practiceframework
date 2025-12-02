package practice.pom.repository;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationsPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;

public class CreateOrganizationWithIndustriesTest {

	public static void main(String[] args) throws Throwable {
		FileUtility fLib=new FileUtility();
		ExcelUtility eLib=new ExcelUtility();
		JavaUtility jLib=new JavaUtility();
		
		String BROWSER =fLib.getDataFromPropertiesFile("browser");
		String URL = fLib.getDataFromPropertiesFile("url");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");
		
		//read testscript data from excelfile//generate the random number
		String orgname = eLib.getDataFromExcel("org",4,2)+jLib.getRandomNumber();
		String industry = eLib.getDataFromExcel("org",4,3);
		String type = eLib.getDataFromExcel("org",4,4);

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
				
		//launch the browser
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		driver.manage().window().maximize();
		//login to app
		LoginPage lp=new LoginPage(driver);
		lp.loginToapp(URL, USERNAME, PASSWORD);
		
		//navigate to organization module
		HomePage hp=new HomePage(driver);
		hp.getOrgLink().click();
		
		//click on create organization button
		 OrganizationsPage onp=new OrganizationsPage(driver);
		 onp.getCreateNewOrgBtn().click();
		 
		
		//Enter all the details create new organization
		CreatingNewOrganizationsPage cop=new CreatingNewOrganizationsPage(driver);
		cop.createOrgWithIndustries(orgname, industry, type);
		
		//Verify the industry and type information
		OrganizationInfoPage oip=new OrganizationInfoPage(driver);
		String actIndustries = oip.getIndustry().getText();
		String actType = oip.getType().getText();
		if(actIndustries.contains(industry)) {
			System.out.println(industry + "information is verified==PASS");
		}else
			System.out.println(industry+ "information is not verified==FAIL");
		
		
		if(actType.contains(type)) {
			System.out.println(type + "information is verified==PASS");
		}else
			System.out.println(type+ "information is not verified==FAIL");
		
		//logout
		hp.logout();
		
		driver.quit();
		


	}

}

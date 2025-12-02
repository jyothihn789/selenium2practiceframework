package genericUtility_Manualtestcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationsPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;

public class CreateOrganizationTest {

	public static void main(String[] args) throws Throwable  {
				FileUtility fLib=new FileUtility();
				ExcelUtility elib=new ExcelUtility();
				JavaUtility jLib=new JavaUtility();
				WebDriverUtility wLib=new WebDriverUtility();
				
				//get the value based on key
				String BROWSER = fLib.getDataFromPropertiesFile("browser");
				String URL = fLib.getDataFromPropertiesFile("url");
				String USERNAME = fLib.getDataFromPropertiesFile("username");
				String PASSWORD = fLib.getDataFromPropertiesFile("password");
				
				//generate the random number
				//Random random=new Random();
				//int randomInt = random.nextInt(1000);
				
				//read testscript data from excelfile
				
				String orgname=elib.getDataFromExcel("org",10,2)+jLib.getRandomNumber();
				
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
				driver.manage().window().maximize();
				
				LoginPage lp=new LoginPage(driver);
				 lp.loginToapp(URL,USERNAME,PASSWORD);
				 
				//navigate to organization module
				 HomePage hp=new HomePage(driver);
				 hp.getOrgLink().click();
				
				//click on create organization button
				 OrganizationsPage onp=new OrganizationsPage(driver);
				 onp.getCreateNewOrgBtn().click();
				 
				
				//Enter all the details create new organization
				 CreatingNewOrganizationsPage cnop=new CreatingNewOrganizationsPage(driver);
				 cnop.createOrg(orgname);
				
				//Verify Header msg Expected result
				 OrganizationInfoPage oip=new OrganizationInfoPage(driver);
				String actOrgName = oip.getHeaderMsg().getText();
				if(actOrgName.contains(orgname)) {
					System.out.println(orgname +"name is verified==PASS");
				}else {
					System.out.println(orgname +"name is not verified==FAIL");
				}
				 
				//go back to organization page
				 
				 hp.getOrgLink().click();
				//search for organization
				 onp.getSearchEdt().sendKeys(orgname);
				 wLib.select(onp.getSearchDD(), "Organization Name");
				 onp.getSearchbtn().click();
				 
				 
				//In dynamic web table select and delete org
				 driver.findElement(By.xpath("//a[text()='"+orgname+"']/../../td[8]/a[text()='del']")).click();

				 //logout
				
				//hp.logout();
				
				driver.quit();
				

	}

}

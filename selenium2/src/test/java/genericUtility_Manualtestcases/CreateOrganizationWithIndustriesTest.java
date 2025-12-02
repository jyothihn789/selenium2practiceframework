package genericUtility_Manualtestcases;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class CreateOrganizationWithIndustriesTest {

	public static void main(String[] args) throws Throwable {
		FileUtility fLib=new FileUtility();
		ExcelUtility eLib=new ExcelUtility();
		JavaUtility jLib=new JavaUtility();
		WebDriverUtility wLib=new WebDriverUtility();
		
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
				
		
		
		//login to app
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys(USERNAME);
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		//navigate to organization module
		driver.findElement(By.linkText("Organizations")).click();
		//click on create organization button
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		//Enter all the details create new organization
		driver.findElement(By.name("accountname")).sendKeys(orgname);
		
		Thread.sleep(3000);
		WebElement selweb = driver.findElement(By.name("industry"));
		wLib.selectByValue(selweb,industry);

		
		WebElement selweb1 = driver.findElement(By.name("accounttype"));
		wLib.selectByValue(selweb1, type);

		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		//Verify the industry and type information
		String actIndustries= driver.findElement(By.id("dtlview_Industry")).getText();
		if(actIndustries.contains(industry)) {
			System.out.println(industry + "information is verified==PASS");
		}else
			System.out.println(industry+ "information is not verified==FAIL");
		
		String actType = driver.findElement(By.id("dtlview_Type")).getText();
		if(actType.contains(type)) {
			System.out.println(type + "information is verified==PASS");
		}else
			System.out.println(type+ "information is not verified==FAIL");
		
		//logout
		
		driver.quit();
		


	}

}

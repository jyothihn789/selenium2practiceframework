package genericutility_manualtestcase_implementation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class CreateOpportunityWithOrganization {

	public static void main(String[] args) throws Throwable {
		
			FileUtility fLib=new FileUtility();
			ExcelUtility eLib=new ExcelUtility();
			WebDriverUtility wLib=new WebDriverUtility();
			
			String BROWSER = fLib.getDataFromPropertiesFile("browser");
			String URL = fLib.getDataFromPropertiesFile("url");
			String USERNAME = fLib.getDataFromPropertiesFile("username");
			String PASSWORD = fLib.getDataFromPropertiesFile("password");
			
			String oppname = eLib.getDataFromExcel("pro", 10,2);
			String searchname = eLib.getDataFromExcel("pro", 10,3);
		
			
		
			WebDriver driver=new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.manage().window().maximize();
			driver.get("http://49.249.28.218:8888/");
			driver.findElement(By.xpath("//input[@type='text']")).sendKeys(USERNAME);
			driver.findElement(By.xpath("//input[@type='password']")).sendKeys(PASSWORD);
			driver.findElement(By.id("submitButton")).click();
			driver.findElement(By.linkText("Opportunities")).click();
			driver.findElement(By.xpath("//img[@src=\"themes/softed/images/btnL3Add.gif\"]")).click();
			driver.findElement(By.name("potentialname")).sendKeys(oppname);
			
			driver.findElement(By.xpath("//img[@src='themes/softed/images/select.gif']")).click();
			
			Thread.sleep(2000);
			//Switch to child window
			wLib.switchToTabOnURL(driver, "Accounts&action");
			driver.findElement(By.name("search_text")).sendKeys(searchname);
			driver.findElement(By.name("search")).click();
			driver.findElement(By.linkText("Telegram_1137")).click();
			
			//Switch To parent window
			wLib.switchToTabOnURL(driver, "Potentials&action");
			driver.findElement(By.name("button")).click();
			
			String actoppname = driver.findElement(By.xpath("//span[@class=\"dvHeaderText\"]")).getText();
			
			if(actoppname.contains(oppname)) {
				System.out.println(oppname + "is verified==PASS");
			}else
				System.out.println(oppname + "is verified==FAIL");
			
			driver.quit();
			
			

	}

}

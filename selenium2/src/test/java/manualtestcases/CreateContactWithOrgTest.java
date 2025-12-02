package manualtestcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class CreateContactWithOrgTest {

	public static void main(String[] args) throws Throwable {
		//Create Object
				FileUtility fLib=new FileUtility();
				ExcelUtility eLib=new ExcelUtility();
				JavaUtility jLib=new JavaUtility();
				WebDriverUtility wLib=new WebDriverUtility();
				
				//get the value based on key
				
				String BROWSER = fLib.getDataFromPropertiesFile("browser");
				String URL =  fLib.getDataFromPropertiesFile("url");
				String USERNAME =  fLib.getDataFromPropertiesFile("username");
				String PASSWORD =  fLib.getDataFromPropertiesFile("password");
				
				//generate the random number
				
				
				//read testscript data from excelfile
				
				String orgname=eLib.getDataFromExcel("contact",7,2)+jLib.getRandomNumber();
				String contactLastName=eLib.getDataFromExcel("contact",7,3)+jLib.getRandomNumber();
				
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
				wLib.waitForPageToLoad(driver);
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
				driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				
				//Verify Header msg Expected result
				//Verify Header Orgname info expected result
				
				
				String headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
				if( headerInfo .equals(orgname)) {
					System.out.println(orgname + "header verified==PASS");
				}else
					System.out.println(orgname + "header verified==FAIL");
				
				//Navigate to contact module
				
				driver.findElement(By.linkText("Contacts")).click();
				//click on create contact button
				driver.findElement(By.xpath("//img[@title=\"Create Contact...\"]")).click();
						
				//Create last name
				driver.findElement(By.name("lastname")).sendKeys(contactLastName);
				driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();
				
				//Switch To Child window
				wLib.switchToTabOnURL(driver, "module=Accounts");
				driver.findElement(By.name("search_text")).sendKeys(orgname);
				driver.findElement(By.name("search")).click();
				driver.findElement(By.xpath("//a[text()='"+orgname+"']")).click();
				
				//Switch To parent window
				wLib.switchToTabOnURL(driver, "Contacts&action");

						
				driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				
				 headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
				if( headerInfo .equals(contactLastName)) {
					System.out.println( contactLastName+ "header verified==PASS");
				}else
					System.out.println(contactLastName+ "header verified==FAIL");
				
				String actOrgName = driver.findElement(By.id("mouseArea_Organization Name")).getText();
				if( actOrgName .equals(orgname)) {
					System.out.println(orgname + "is verified==PASS");
				}else
					System.out.println(orgname + "is verified==FAIL");
				
				
						
				
				driver.quit();
				


	}

}

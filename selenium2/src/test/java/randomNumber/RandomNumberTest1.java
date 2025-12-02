package randomNumber;

import java.io.FileInputStream;


import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class RandomNumberTest1 {
	@Test
	public void createOrgtest()throws Throwable{
		     
		     
		      //Read common data from property file
				//get the java represesntation object of physical file
				FileInputStream fis=new FileInputStream("C:\\Users\\Acer\\Desktop\\data\\commondata.properties");
				Properties p=new Properties();
				p.load(fis);
				p.getProperty("url");
				
				
		 		String URL=p.getProperty("url");
				String BROWSER=p.getProperty("browser");
				String USERNAME=p.getProperty("username");
				String PASSWORD=p.getProperty("password");
				
				//generate the random numbers
				Random random=new Random();
				int randomInt = random.nextInt(1000);
			
				
				//read testscript data from excelfile
				FileInputStream fis1=new FileInputStream("C:\\Users\\Acer\\Desktop\\data\\register.xlsx");
				Workbook wb = WorkbookFactory.create(fis1);
				Sheet sh = wb.getSheet("org");
				Row row = sh.getRow(1);
				String orgname1=row.getCell(2).toString()+randomInt;
				wb.close();
				
				WebDriver driver=null;
				if(BROWSER.equals("chrome")) {
					driver=new ChromeDriver();
				}else if(BROWSER.equals("firefox")) {
				 driver=new FirefoxDriver();
				}else if(BROWSER.equals("edge")) {
					driver=new EdgeDriver();
				}else {
					driver=new ChromeDriver();
				}
				
				
				//login to app
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
				driver.get(URL);
				driver.findElement(By.xpath("//input[@type='text']")).sendKeys(USERNAME);
				driver.findElement(By.xpath("//input[@type='password']")).sendKeys(PASSWORD);
				driver.findElement(By.id("submitButton")).click();
				//navigate to organization module
				driver.findElement(By.linkText("Organizations")).click();
				//click on create organization button
				driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
				//Enter all the details create new organization
				driver.findElement(By.name("accountname")).sendKeys(orgname1);
				
				driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				
			//	WebElement actorgname=driver.findElement(By.xpath("//span[@id='dtlview_Organization Name']"));
				
				
				//logout
			  Actions act=new Actions(driver);
			  act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG\']"))).perform();
			  Thread.sleep(2000);
			 driver.findElement(By.linkText("Sign Out")).click();
			 driver.quit();
				

	}

}

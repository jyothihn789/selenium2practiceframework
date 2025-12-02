package manualtestcases;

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

public class CreateOrganizationWithPhoneNumber {
	public static void main(String[] args) throws Throwable {
		//Read common data from property file
		//get the java represesntation object of physical file
		FileInputStream fis=new FileInputStream("./configAppData/commondata.properties");
		//using properties class load all the keys
		Properties pob=new Properties();
		pob.load(fis);
		//get the value based on key
		
		String BROWSER = pob.getProperty("browser");
		String URL = pob.getProperty("url");
		String USERNAME = pob.getProperty("username");
		String PASSWORD = pob.getProperty("password");
		
		//generate the random number
		Random random=new Random();
		int randomInt = random.nextInt(1000);
		
		//read testscript data from excelfile
		FileInputStream fis1=new FileInputStream("./testscriptdata/register.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh = wb.getSheet("org");
		Row row = sh.getRow(7);
		String orgname=row.getCell(2).toString()+randomInt;
		String phoneNumber=row.getCell(3).toString();
		wb.close();
		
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
		driver.findElement(By.id("phone")).sendKeys(phoneNumber);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		Thread.sleep(3000);
		
		//Verify Header phone number info expected result
		String actphoneNumber = driver.findElement(By.id("dtlview_Phone")).getText();
		if(actphoneNumber.contains(phoneNumber)) {
			System.out.println(phoneNumber + "is verified==PASS");
		}else
			System.out.println(phoneNumber + "is verified==FAIL");
		
		
		
		driver.quit();
		

	}

}

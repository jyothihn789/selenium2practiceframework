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
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class CreateOrganizationWithIndustriesTest {

	public static void main(String[] args) throws Throwable {
		//Read common data from property file
		//get the java represesntation object of physical file
		FileInputStream fis=new FileInputStream("./configAppData/commondata.properties");
		//using properties class load all the keys\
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
		Row row = sh.getRow(4);
		String orgname=row.getCell(2).toString() + randomInt;
		String industry=row.getCell(3).toString();
		String type=row.getCell(4).toString();
		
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
		Select sel=new Select(selweb);
		sel.selectByVisibleText(industry);
		
		WebElement selweb1 = driver.findElement(By.name("accounttype"));
		Select sel1=new Select(selweb1);
		sel1.selectByVisibleText(type);
		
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

package excel;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CreateOrgTestPractice {

	public static void main(String[] args) throws Exception {
		//Read common data from property file
				//get the java represesntation object of physical file
				FileInputStream fis=new FileInputStream("C:\\Users\\Acer\\Desktop\\data\\commondata.properties");
				//using properties class load all the keys
				Properties pob=new Properties();
				pob.load(fis);
				//get the value based on key
				
				String BROWSER = pob.getProperty("browser");
				String URL = pob.getProperty("url");
				String USERNAME = pob.getProperty("username");
				String PASSWORD = pob.getProperty("password");
				
				//read testscript data from excelfile
				FileInputStream fis1=new FileInputStream("C:\\Users\\Acer\\Desktop\\data\\register.xlsx");
				Workbook wb = WorkbookFactory.create(fis1);
				Sheet sh = wb.getSheet("org");
				Row row = sh.getRow(1);
				String orgname=row.getCell(2).toString();
				
				WebDriver driver=new ChromeDriver();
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
				driver.findElement(By.name("accountname")).sendKeys(orgname);
				driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				
				//logout
				Actions act=new Actions(driver);
				Thread.sleep(4000);
				act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
				driver.findElement(By.linkText("Sign Out")).click();
				driver.quit();
				

	}

}

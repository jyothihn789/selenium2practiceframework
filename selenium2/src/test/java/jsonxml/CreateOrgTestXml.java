package jsonxml;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class CreateOrgTestXml {
	@Test
	public void createOrgtest(XmlTest test) throws IOException, Throwable {
		//Read common data from xml file
	
	   
		String URL =test.getParameter("url");
	    String BROWSER = test.getParameter("browser");
		String USERNAME =  test.getParameter("username");
		String PASSWORD = test.getParameter("password");
		
		//generate the random numbers
		Random random=new Random();
		int randomInt = random.nextInt(1000);
	
		
		//read testscript data from excelfile
		FileInputStream fis=new FileInputStream("C:\\Users\\Acer\\Desktop\\data\\register.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("org");
		Row row = sh.getRow(1);
		String orgname=row.getCell(3).toString()+randomInt;
		
		WebDriver driver=new ChromeDriver();
		//login to app
		driver.manage().window().maximize();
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
		Thread.sleep(2000);
		Actions act=new Actions(driver);
		act.moveToElement(driver.findElement(RelativeLocator.with(By.xpath("//img[@src='themes/softed/images/info.PNG']")).toLeftOf(By.xpath("//img[@src=\"themes/softed/images/user.PNG\"]")))).click().perform();
		driver.findElement(By.linkText("Sign Out")).click();
		driver.quit();
		

}
}

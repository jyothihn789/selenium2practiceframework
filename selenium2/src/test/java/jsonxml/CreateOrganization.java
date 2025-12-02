package jsonxml;

import java.io.FileInputStream;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class CreateOrganization {

	@Test

		public void createOrgtest() throws IOException, Throwable {
			//Read common data from json file
		//step1:parse Json physical file into java object using json parse class
		JSONParser parser=new JSONParser();	
		Object obj = parser.parse(new FileReader("./configAppData/appCommonData.json.txt"));
		//step2:Convert java object into json object using downcasting
		  JSONObject map=(JSONObject)obj;
		   String URL = map.get("url").toString();
			String BROWSER =  map.get("browser").toString();
			String USERNAME =  map.get("username").toString();
			String PASSWORD =  map.get("password").toString();
			
			//enerate the random number
			Random random=new Random();
			 int randomInt = random.nextInt(1000);
			
			//read testscript data from excelfile
			FileInputStream fis1=new FileInputStream("C:\\Users\\Acer\\Desktop\\data\\register.xlsx");
			Workbook wb = WorkbookFactory.create(fis1);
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
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//input[@value=\"  Save  \"])[1]")).click();
			//logout
			Actions act=new Actions(driver);
			act.moveToElement(driver.findElement(By.xpath("//img[@src=\"themes/softed/images/user.PNG\"]"))).perform();
			driver.findElement(By.linkText("Sign Out")).click();
			driver.quit();
			
			

	}

}

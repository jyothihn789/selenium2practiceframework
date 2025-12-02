package manualtestcases;

import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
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

public class CreateContactWithSupportDateTest {
	public static void main(String[] args) throws Throwable {

		FileInputStream fis = new FileInputStream("./configAppData/commondata.properties");
		// using properties class load all the keys
		Properties pob = new Properties();
		pob.load(fis);
		// get the value based on key
		//

		String BROWSER = pob.getProperty("browser");
		String URL = pob.getProperty("url");
		String USERNAME = pob.getProperty("username");
		String PASSWORD = pob.getProperty("password");

		// generate the random number
		Random random = new Random();
		int randomInt = random.nextInt(1000);

		// read testscript data from excelfile
		FileInputStream fis1 = new FileInputStream("./testscriptdata/register.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh = wb.getSheet("contact");
		Row row = sh.getRow(7);
		String lastName = row.getCell(2).toString() + randomInt;

		WebDriver driver = null;
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		}
		if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}

		// login to app
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		driver.findElement(By.xpath("//input[@type='text']")).sendKeys(USERNAME);
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		// navigate to contact module
		driver.findElement(By.linkText("Contacts")).click();
		// click on create contact button
		driver.findElement(By.xpath("//img[@title=\"Create Contact...\"]")).click();

		Date dateObj = new Date();
		SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd");
		String startdate = sim.format(dateObj);
		// Capturing date for next 30 days or prevoius 30 days
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DAY_OF_MONTH, 30);
		String enddate = sim.format(cal.getTime());

		// Create last name
		driver.findElement(By.name("lastname")).sendKeys(lastName);

		driver.findElement(By.name("support_start_date")).clear();
		driver.findElement(By.name("support_start_date")).sendKeys(startdate);

		driver.findElement(By.name("support_end_date")).clear();
		driver.findElement(By.name("support_end_date")).sendKeys(enddate);

		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

		// Verify Header msg Expected result
		// Verify Header Orgname info expected result
		String actStartDate = driver.findElement(By.id("dtlview_Support Start Date")).getText();
		if (actStartDate.equals(startdate)) {
			System.out.println(startdate + "information is verified ==PASS");
		} else
			System.out.println(startdate + "information is verified==FAIL");

		String actEndDate = driver.findElement(By.id("dtlview_Support End Date")).getText();
		if (actEndDate.equals(enddate)) {
			System.out.println(enddate + "information is verified ==PASS");
		} else
			System.out.println(enddate + "information is verified==FAIL");

		driver.quit();

	}

}

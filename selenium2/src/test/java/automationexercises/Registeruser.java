package automationexercises;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Registeruser {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		//Navigate to url 'http://automationexercise.com'
		driver.get("http://automationexercise.com");
		// Click on 'Signup / Login' button
		driver.findElement(By.xpath("//a[@href=\"/login\"]")).click();
		// Enter name and email address
		driver.findElement(By.xpath("//input[@type=\"text\"]")).sendKeys("abcde");
		driver.findElement(By.xpath("(//input[@type=\"email\"])[2]")).sendKeys("san4jyo@gma il.com");
		// Click 'Signup' button
		driver.findElement(By.xpath("(//button[@type='submit'])[2]")).click();
		// Fill details: Title, Name, Email, Password, Date of birth
		driver.findElement(By.xpath("(//div[@class=\"radio-inline\"])[2]")).click();
		
		driver.findElement(By.id("password")).sendKeys("abc@123");
		
		WebElement daysDropdown = driver.findElement(By.id("days"));
		WebElement monthDropdown = driver.findElement(By.id("months"));
		WebElement yearsdropdown = driver.findElement(By.id("years"));
		
		Select selday=new Select(daysDropdown);
		selday.selectByVisibleText("29");
		Select selmonth=new Select(monthDropdown);
		selmonth.selectByVisibleText("July");
		Select selyears=new Select(yearsdropdown);
		selyears.selectByVisibleText("1994");
		
		// Select checkbox 'Receive special offers from our partners!'
		driver.findElement(By.id("newsletter")).click();
		driver.findElement(By.id("optin")).click();
		
		// Fill details: First name, Last name, Company, Address, Address2, Country, State, City, Zipcode, Mobile Number
		driver.findElement(By.id("first_name")).sendKeys("pallavi");
		driver.findElement(By.id("last_name")).sendKeys("MH");
		driver.findElement(By.id("company")).sendKeys("wipro");
		driver.findElement(By.id("address1")).sendKeys("rajajinagar");
		driver.findElement(By.id("address2")).sendKeys("marathalli");
		driver.findElement(By.id("state")).sendKeys("karnataka");
		driver.findElement(By.id("city")).sendKeys("bangalore");
		driver.findElement(By.id("zipcode")).sendKeys("577139");
		driver.findElement(By.id("mobile_number")).sendKeys("5771395741");
		
		//Click 'Create Account button
		driver.findElement(By.xpath("//button[text()='Create Account']")).click();
	
		// Click 'Continue' button
		driver.findElement(By.linkText("Continue")).click();
		Thread.sleep(2000);
		//Click 'Delete Account' button
		driver.findElement(By.linkText("(//a[@style='color:brown;'])[2]")).click(); 
		
		
		
		
		
		
		

	}

}

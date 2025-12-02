package automationexercises;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DemowebshopPractice {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		//click on register button
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.id("gender-female")).click();
		driver.findElement(By.id("FirstName")).sendKeys("jyothi");
		driver.findElement(By.id("LastName")).sendKeys("karanth");
		driver.findElement(By.name("Email")).sendKeys("grehgfdng@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("abc@123");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("abc@123");
		driver.findElement(By.id("register-button")).click();
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		//click on books
		driver.findElement(By.partialLinkText("Books")).click();
		driver.findElement(By.xpath("//a[text()='Computing and Internet']/../../div[@class='add-info']/div[@class='buttons']/input")).click();
		
		//Screenshot of message
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		WebElement msg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@class='content']")));
	    File src=msg.getScreenshotAs(OutputType.FILE);
		File dest=new File("./resources/msg.png");
		FileHandler.copy(src, dest);
		Thread.sleep(3000);
		
		//Screenshot of shopping cart page
		
		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src1 = ts.getScreenshotAs(OutputType.FILE);
		 File dest1 = new File("./resources/webpage.png");
		 FileHandler.copy(src1, dest1);		
		
	    

	}

}

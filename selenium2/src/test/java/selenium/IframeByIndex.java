package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IframeByIndex {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		//Switch to frame by index
		driver.get("file:///C:/Users/Acer/Desktop/iframe%20html.html");
		driver.switchTo().frame(0);
		driver.findElement(By.id("small-searchterms")).sendKeys("mobiles");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		Thread.sleep(3000);
		//Switch back to main page
		driver.switchTo().defaultContent();
		driver.findElement(By.linkText("Google")).click();

		

	}

}

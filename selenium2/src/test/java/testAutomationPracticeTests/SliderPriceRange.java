package testAutomationPracticeTests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SliderPriceRange {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		//navigate to application
		driver.get("https://testautomationpractice.blogspot.com/");
		//drag till slider
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,1800)");
		//Set the price range 92-200
		WebElement slider = driver.findElement(By.id("slider-range"));
		Actions act=new Actions(driver);
		act.dragAndDropBy(slider, 92,200).perform();
		Thread.sleep(2000);

	}

}

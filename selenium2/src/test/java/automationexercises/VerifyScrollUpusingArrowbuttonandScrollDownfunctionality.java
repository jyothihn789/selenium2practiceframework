package automationexercises;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyScrollUpusingArrowbuttonandScrollDownfunctionality
 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		//Navigate to url 'http://automationexercise.com'
		driver.get("http://automationexercise.com");
		//Scroll down page to bottom
		JavascriptExecutor js= (JavascriptExecutor)driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(2000);
        // Scroll up page to top
        js.executeScript("window.scrollTo(0,0)");

	}

}

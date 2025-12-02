package automationexercises;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DownloadInvoiceafterpurchaseorder {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		//Navigate to url 'http://automationexercise.com'
		driver.get("http://automationexercise.com");
		//Add products to cart
		
		
		

	}

}

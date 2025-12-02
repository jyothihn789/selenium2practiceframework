package testAutomationPracticeTests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UploadSinglefile {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		//login to application
		driver.get("https://testautomationpractice.blogspot.com/");
		//Scroll till drag and drop
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,1500)");
		//locate choose file box
		driver.findElement(By.id("singleFileInput")).sendKeys("C:\\Users\\Acer\\Downloads\\Resume.docx");
		//Click the upload button
	    driver.findElement(By.xpath("//button[text()='Upload Single File']")).click();
		System.out.println("File has been uploaded");
		driver.quit();

	}

}

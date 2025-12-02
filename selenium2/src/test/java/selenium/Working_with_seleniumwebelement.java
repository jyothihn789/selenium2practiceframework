package selenium;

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

public class Working_with_seleniumwebelement {

	public static void main(String[] args) throws IOException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
	    WebElement searchtxt = driver.findElement(By.id("small-searchterms"));
	    searchtxt.sendKeys("mobiles");
	    TakesScreenshot ts =(TakesScreenshot)driver;
	   File srcfile = searchtxt.getScreenshotAs(OutputType.FILE);
	  File destfile = new File("./Screenshot/webelement.png");
	  FileHandler.copy(srcfile, destfile);
	    
	  
	    
	    
	    
		
		
	
	}

}

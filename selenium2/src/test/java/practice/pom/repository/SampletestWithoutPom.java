package practice.pom.repository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SampletestWithoutPom {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://49.249.28.218:8888/");
		
		WebElement e1e1 = driver.findElement(By.name("user_name"));
		WebElement e1e2 = driver.findElement(By.name("user_password"));
		WebElement e1e3 = driver.findElement(By.id("submitButton"));
		
		e1e1.sendKeys("admin");
		e1e2.sendKeys("admin");
		
		driver.navigate().refresh();
		
		e1e1.sendKeys("admin");
		e1e2.sendKeys("admin");
		
		e1e3.click();
		
		

	}

}

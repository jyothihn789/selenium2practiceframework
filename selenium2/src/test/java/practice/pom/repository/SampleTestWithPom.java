package practice.pom.repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class SampleTestWithPom {

	@FindBy(name="user_name")
	WebElement e1e1;
	
	@FindBy(name="user_password")
	WebElement e1e2;
	
	@FindAll({@FindBy(id="sub"), @FindBy(xpath="//input[@type='submit']")})
	WebElement e1e3;
	
	//@FindBys({@FindBy(id="sub"), @FindBy(xpath="//input[@type='submit']")})
	//WebElement e1e3;
	
	@Test 
	public void sampleTest() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://49.249.28.218:8888/");
		
		SampleTestWithPom s=PageFactory.initElements(driver,SampleTestWithPom.class );
		
		s.e1e1.sendKeys("admin");
		s.e1e2.sendKeys("admin");
		
		driver.navigate().refresh();
		
		s.e1e1.sendKeys("admin");
		s.e1e2.sendKeys("admin");
		
		s.e1e3.click();
	

	}

}

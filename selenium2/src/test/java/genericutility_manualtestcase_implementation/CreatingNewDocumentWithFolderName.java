package genericutility_manualtestcase_implementation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class CreatingNewDocumentWithFolderName {

	public static void main(String[] args) throws Throwable {
		FileUtility fLib= new FileUtility();
		ExcelUtility eLib=new ExcelUtility();
		WebDriverUtility wLib=new WebDriverUtility();
		
		
		String BROWSER = fLib.getDataFromPropertiesFile("browser");
		String URL = fLib.getDataFromPropertiesFile("url");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");
		
	    String title = eLib.getDataFromExcel("pro",4,2);
	    
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("http://49.249.28.218:8888/");
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys(USERNAME);
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		driver.findElement(By.linkText("Documents")).click();
		driver.findElement(By.xpath("//img[@src=\"themes/softed/images/btnL3Add.gif\"]")).click();
		driver.findElement(By.name("notes_title")).sendKeys(title);
		
		WebElement ele= driver.findElement(By.name("folderid"));
		wLib.select(ele, "Tcase");
		
		//Select se=new Select(ele);
		//se.selectByVisibleText("Tcase");
		driver.findElement(By.xpath("(//input[@title=\"Save [Alt+S]\"])[1]")).click();
		
		String actTitle = driver.findElement(By.xpath("//span[@class=\"dvHeaderText\"]")).getText();
		
		if(actTitle.contains(title)) {
			System.out.println(title + "is verified==PASS");
		}else
			System.out.println(title + "is verified==FAIL");
		
		driver.quit();
		
		
	}

}

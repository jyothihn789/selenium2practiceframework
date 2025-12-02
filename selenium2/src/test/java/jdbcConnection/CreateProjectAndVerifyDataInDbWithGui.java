package jdbcConnection;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import com.mysql.cj.jdbc.Driver;

public class CreateProjectAndVerifyDataInDbWithGui {

	public static void main(String[] args) throws SQLException {
		//Create project in GUI using selenium code
		String projectName="Instagram_01";
		
		final Map<String, Object> chromePrefs= new HashMap<>();
		chromePrefs.put("credentials_enable_service", false);
		chromePrefs.put("profile.password_manager_enabled", false);
		chromePrefs.put("profile.password_manager_leak_detection", false);
		
		final ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.setExperimentalOption("prefs", chromePrefs);
		
		
		WebDriver driver=new ChromeDriver(chromeOptions);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("http://49.249.28.218:8091");
		
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.name("password")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign in']")).click();
		
		
		
		driver.findElement(By.linkText("Projects")).click();
		driver.findElement(By.xpath("//span[text()='Create Project']")).click();
		driver.findElement(By.name("projectName")).sendKeys(projectName);
		driver.findElement(By.name("createdBy")).sendKeys("deepak");
		
		Select sel=new Select(driver.findElement(By.xpath("//label[@class='col-form-label']/parent::div/select")));
		sel.selectByVisibleText("OnGoing");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		//Verify the project in Backend [DB] using JDBC
		
		boolean flag=false;
		 
		Driver driverref=new Driver();
		DriverManager.registerDriver(driverref);
		
		Connection conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm", "root","root");
		System.out.println("============Done============");
		
		Statement stat = conn.createStatement();
		
		ResultSet resultset = stat.executeQuery("select * from project");
		while (resultset.next()) {
			String actProjectName = resultset.getString(4);
			if( projectName.equals(actProjectName)) {
				flag=true;
				System.out.println( projectName+ "is available Db==PASS");
			}
		}
		if(flag==false)
		{
			System.out.println( projectName+"is not available Db==FAIL");
			
		}
		
		conn.close();

	}
		
		
		

	}



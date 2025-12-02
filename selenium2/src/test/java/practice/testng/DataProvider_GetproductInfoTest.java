package practice.testng;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.comcast.crm.generic.fileutility.ExcelUtility;

public class DataProvider_GetproductInfoTest {
	@Test(dataProvider="getData")
	public void getProductInfoTest(String brandName, String productName) throws InterruptedException{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://amazon.in/");
		
		//search product
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys(brandName,Keys.ENTER);
		
		
		Thread.sleep(3000);
		//capture product information
		String x="//span[text()='"+productName+"']/../../../../div[3]/div[1]/div/div[1]//a/span/span[2]/span[2]";
		String price = driver.findElement(By.xpath(x)).getText();
		System.out.println(price);
		
		driver.quit();
	}
		
		@DataProvider
		public Object[][] getData() throws Throwable {
			ExcelUtility eLib=new ExcelUtility();
			int rowCount = eLib.getRowCount("product");
			Object[][] ObjArr=new Object[rowCount][2];
			
			for(int i=0;i<rowCount; i++) {
				ObjArr[i][0]=eLib.getDataFromExcel("product", i+1, 0);
				ObjArr[i][1]=eLib.getDataFromExcel("product", i+1, 1);

				
			}
			
			/*ObjArr[0][0]="iPhone";
			ObjArr[0][1]="Apple iPhone 15 (128 GB) - Blue";
			
			
			ObjArr[1][0]="iPhone";
			ObjArr[1][1]="Apple iPhone 15 (128 GB) - Black";
			
			
			ObjArr[2][0]="iPhone";
			ObjArr[2][1]="Apple iPhone 14 (256 GB) - Starlight";
			*/
			
			return ObjArr;
		
		
		}	
		
		

	}





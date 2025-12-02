package practice.testng;

import java.lang.reflect.Method;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Assert_sampleTest {

	@Test
	public void homePageTest(Method mtd) {

		Reporter.log(mtd.getName() + "Test Start");
		//SoftAssert assertObj = new SoftAssert();
		//Reporter.log(null);
		Reporter.log("step-1",true);
		Reporter.log("step-2",true);
		// hard assert:-Assert.assertEquals("Home", "Home-Page");
		//To verify mandatory information use hard asserts
	//	Assert.assertEquals("Home", "Home-page");
		Reporter.log("step-3",true);
		// hard assert:-Assert.assertEquals("Home-CRM", "Home-CRM");
		//To verify non-mandatory information use soft assert
		//assertObj.assertEquals("Title", "Title");
		Reporter.log("step-4",true);
		//assertObj.assertAll();
		Reporter.log(mtd.getName() + "Test END");

	}

	@Test
	public void verifyLogoHomePageTest(Method mtd) {
		Reporter.log(mtd.getName() + "Test Start");
		//SoftAssert assertObj = new SoftAssert();

		Reporter.log("step=1",true);
		Reporter.log("step=2",true);
		// hard assert:-Assert.assertTrue(true);
		//assertObj.assertTrue(true);
		Reporter.log("step=3",true);
		Reporter.log("step=4",true);
	//	assertObj.assertAll();
		Reporter.log(mtd.getName() + "Test END");

	}
}



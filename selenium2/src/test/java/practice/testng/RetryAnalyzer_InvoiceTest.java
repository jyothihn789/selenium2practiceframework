package practice.testng;

import org.testng.annotations.Test;

import junit.framework.Assert;

public class RetryAnalyzer_InvoiceTest {
	@Test(retryAnalyzer= com.comcast.crm.listenerutility.RetryListenerImp.class)
	public void createInvoiceTest() {
		System.out.println("execute createInvoiceTest");
		
		
		Assert.assertEquals("", "Login");//(instesd of home given login)
		System.out.println("step-1");
		System.out.println("step-2");
		System.out.println("step-3");
		System.out.println("step-4");

	}
}

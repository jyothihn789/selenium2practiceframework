package practice.testng;


import org.testng.annotations.Listeners;

//import org.testng.annotations.Listeners;

import org.testng.annotations.Test;

import junit.framework.Assert;
import testng_com.crm.genericbaseUtility.BaseClass;

@Listeners(com.comcast.crm.listenerutility.ListenerImplementationClass.class)
public class Listener_InvoiceTest extends BaseClass {
	@Test
	public void createInvoiceTest() {
		System.out.println("execute createInvoiceTest");
		
		String actTitle = driver.getTitle();
		Assert.assertEquals(actTitle, "Login");//(instesd of home given login)
		System.out.println("step-1");
		System.out.println("step-2");
		System.out.println("step-3");
		System.out.println("step-4");
		
	}
	@Test
	public void createInvoiceWithContactTest() {
		System.out.println("createInvoiceWithContactTest");
		System.out.println("step-1");
		System.out.println("step-2");
		System.out.println("step-3");
		System.out.println("step-4");
		
	}

}

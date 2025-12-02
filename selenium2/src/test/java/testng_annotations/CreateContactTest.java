package testng_annotations;

import org.testng.annotations.Test;

import testng_com.crm.genericbaseUtility.BaseClassSample;

public class CreateContactTest extends BaseClassSample {
	
	
	@Test
	public void createContact(){
		System.out.println("execute createContact & verify");
	}
	
	@Test
	public void createContactWithDate(){
		System.out.println("createContactWithDate & verify");
	}
	
}

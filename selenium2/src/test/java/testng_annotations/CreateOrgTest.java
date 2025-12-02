package testng_annotations;

import org.testng.annotations.Test;

import testng_com.crm.genericbaseUtility.BaseClassSample;

public class CreateOrgTest extends BaseClassSample {
	
		
	@Test
	public void createOrgTest(){
		System.out.println("execute createOrgTest & verify");
	}
	
	@Test
	public void createOrgWithIndustries(){
		System.out.println("execute createOrgWithIndustries & verify");
	}

	
}

package config_anno_imple_realProjectorg;

import org.testng.annotations.Test;

import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationsPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;

import testng_com.comcast.crm.basetest.BaseClass;

public class CreateOrganizationTest1 extends BaseClass {
	
	@Test
	public void createOrganizationTest() throws Throwable  {
		
		String orgname=eLib.getDataFromExcel("org",10,2)+jLib.getRandomNumber();
		
		//navigate to organization module
		 HomePage hp=new HomePage(driver);
		 hp.getOrgLink().click();
		
		//click on create organization button
		 OrganizationsPage onp=new OrganizationsPage(driver);
		 onp.getCreateNewOrgBtn().click();
		 
		//Enter all the details create new organization
		 CreatingNewOrganizationsPage cnop=new CreatingNewOrganizationsPage(driver);
		 cnop.createOrg(orgname);
		
		//Verify Header msg Expected result
		 OrganizationInfoPage oip=new OrganizationInfoPage(driver);
		String actOrgName = oip.getHeaderMsg().getText();
		if(actOrgName.contains(orgname)) {
			System.out.println(orgname +"name is verified==PASS");
		}else {
			System.out.println(orgname +"name is not verified==FAIL");
		}
		
	}
	
}



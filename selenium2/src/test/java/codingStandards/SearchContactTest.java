package codingStandards;

/**
 * test class for contact module
 * @author jyothi
 */

import org.testng.annotations.Test;

import com.comcast.crm.objectrepositoryutility.LoginPage;

import testng_com.crm.genericbaseUtility.BaseClass;

public class SearchContactTest extends BaseClass {
	/**
	 * Scenario:login()==>navigateContact==>createContact()==>verify
	 */
	@Test
	public void searchContactTest() {
		LoginPage lp = new LoginPage(driver);
		lp.loginToapp("url", "username", "password");

	}

}

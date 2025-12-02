package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

/**
 * @author jyothi
 * Contains Login page elements and business lib like login()
 */

public class LoginPage extends WebDriverUtility{	//Rule-1 Create a separate java class
	//Rule-2 Object creation
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		 PageFactory.initElements(driver, this);

	}
	//Rule 3:Object initialization
	
	@FindBy(name="user_name")
	private WebElement usernameEdt;
	
	@FindBy(name="user_password")
	private WebElement passwordEdt;
	
	@FindBy(id="submitButton")
	private WebElement loginBtn;
				
	
	//rule 4:Object Encapsulation
	public WebElement getUsernameEdt() {
		return usernameEdt;
	}

	public WebElement getPasswordEdt() {
		return passwordEdt;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}
	
	/**
	 * login to application based on username,pasword and url arguments
	 * @param url
	 * @param username
	 * @param password
	 */
	//rule:5 provide Action
	public void loginToapp(String url,String username, String password) {
		waitForPageToLoad(driver);
		driver.get(url);
		driver.manage().window().maximize();
		
		usernameEdt.sendKeys(username);
		passwordEdt.sendKeys(password);
		loginBtn.click();
	}
	
	
	
	
	

}

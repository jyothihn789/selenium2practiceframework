package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPage {
	WebDriver driver;
	public ContactPage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements( driver,this);
		}
	@FindBy(xpath="//img[@alt='Create Contact...']")
	private WebElement contactBtn;
	
	@FindBy(id="dtlview_Support Start Date")
	private WebElement actStartdate;
	
	@FindBy(id="dtlview_Support End Date")
	private WebElement actEnddate;
	
	public WebElement getActStartdate() {
		return actStartdate;
	}

	public WebElement getActEnddate() {
		return actEnddate;
	}

	public WebElement getContactBtn() {
		return contactBtn;
	}

}

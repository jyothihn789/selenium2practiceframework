package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationInfoPage {
	WebDriver driver;
	public OrganizationInfoPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(className="dvHeaderText")
	private WebElement headerMsg;
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement saveBtn;
	
	@FindBy(id="phone")
	private WebElement phoneNum;
	
	@FindBy(id="dtlview_Phone")
	private WebElement phoneNumMsg;
	
	@FindBy(id="dtlview_Industry")
	private WebElement industry;
	
	@FindBy(id="dtlview_Type")
	private WebElement type;
	
	@FindBy(xpath="//span[@class='dvHeaderText']")
	private WebElement headerText;
	
	
	public WebElement getHeaderText() {
		return headerText;
	}


	public WebElement getIndustry() {
		return industry;
	}


	public WebElement getType() {
		return type;
	}


	public WebElement getPhoneNumMsg() {
		return phoneNumMsg;
	}


	public WebDriver getDriver() {
		return driver;
	}
	

	public WebElement getPhoneNum() {
		return phoneNum;
	}
	public WebElement getHeaderMsg() {
		return headerMsg;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}
	
	
}
	
	
	



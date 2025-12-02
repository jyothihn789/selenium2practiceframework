package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreatingNewOrganizationsPage {
	
	WebDriver driver;
	public CreatingNewOrganizationsPage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="accountname")
	private WebElement orgNameEdt;
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement saveBtn;
	
	@FindBy(name="industry")
	private WebElement industryDD;
	
	@FindBy(id="phone")
	private WebElement phoneType;
	
	@FindBy(name="accounttype")
	private WebElement acctype;

	public WebElement getOrgNameEdt() {
		return orgNameEdt;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}
	
	
	public WebElement getIndustryDD() {
		return industryDD;
	}

	public WebElement getPhoneType() {
		return phoneType;
	}
	
	public WebElement getAcctype() {
		return acctype;
	}
	

	public void createOrg(String orgname) {
		orgNameEdt.sendKeys(orgname);
		saveBtn.click();
	}
		
	public void createOrg(String orgname, String industry) {
			orgNameEdt.sendKeys(orgname);
			Select sel=new Select(industryDD);
			sel.deselectByVisibleText(industry);
			saveBtn.click();
	}
	
	public void createOrg1(String orgName,String phoneNumber) {
		orgNameEdt.sendKeys(orgName);
		phoneType.sendKeys(phoneNumber);
		saveBtn.click();
	}
	
	public void createOrgWithIndustries(String orgname,String industry,String type) {
		orgNameEdt.sendKeys(orgname);
		Select sel=new Select(industryDD);
		sel.selectByVisibleText(industry);
		Select sel1=new Select(acctype);
		sel1.selectByVisibleText(type);
		saveBtn.click();
		
	}

	
	
}

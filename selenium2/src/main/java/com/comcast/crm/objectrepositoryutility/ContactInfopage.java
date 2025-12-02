package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class ContactInfopage {
	WebDriver driver;
	WebDriverUtility wLib = new WebDriverUtility();

	public ContactInfopage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "dtlview_Last Name")
	private WebElement lastName;

	@FindBy(name = "lastname")
	private WebElement lastNam;

	@FindBy(name = "support_start_date")
	private WebElement startDate;

	@FindBy(name = "support_end_date")
	private WebElement endDate;

	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveBtn;

	@FindBy(xpath = "//input[@name='account_name']/following-sibling::img")
	private WebElement orgLookupIcon;

	@FindBy(name = "accountname")
	private WebElement orgNameEdt;

	public WebElement getOrgLookupIcon() {
		return orgLookupIcon;
	}

	public WebElement getOrgNameEdt() {
		return orgNameEdt;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getLastNam() {
		return lastNam;
	}

	public WebElement getStartDate() {
		return startDate;
	}

	public WebElement getEndDate() {
		return endDate;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public void contactWithSupportDate(String lastname, String startdate, String enddate) {
		lastNam.sendKeys(lastname);
		startDate.sendKeys(startdate);
		endDate.sendKeys(enddate);
		saveBtn.click();
	}

	public void createContactWithOrg(String contactLastName, String orgname) {
		lastNam.sendKeys(contactLastName);
		orgLookupIcon.click();

		// Switch To Child window
		wLib.switchToTabOnURL(driver, "module=Accounts");
		driver.findElement(By.name("search_text")).sendKeys(orgname);
		driver.findElement(By.name("search")).click();
		driver.findElement(By.xpath("//a[text()='" + orgname + "']")).click();

		// Switch To parent window
		wLib.switchToTabOnURL(driver, "Contacts&action");

		saveBtn.click();

	}

}

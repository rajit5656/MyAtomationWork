package com.web_pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.web_base.BaseClass;

public class BD002_LogoutPage extends BaseClass {

	public BD002_LogoutPage() {

		// this is a page factory --

		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath = "//h6[text()='Admin']")
	private WebElement ProfileIcon;

	
	@FindBy(xpath = "//div[text()='Yes']")
	private WebElement ClickYesbtn;
	
	//defined the method...
	 
	public void clickProIco() {
		
		click(ProfileIcon);
		
	}
	
	
	public void clickYesbtn() {
		click(ClickYesbtn);

	}
	
	

}

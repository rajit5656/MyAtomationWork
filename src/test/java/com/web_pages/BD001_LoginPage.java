package com.web_pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.web_base.BaseClass;

public class BD001_LoginPage extends BaseClass {
	// this is a constructor..
	public BD001_LoginPage() {

		// this is a page factory --

		PageFactory.initElements(driver, this);

	}
	// locators---

	@FindBy(xpath = "//input[@placeholder='Enter Username']")
	private WebElement uname;

	@FindBy(xpath = "//input[@placeholder='Enter Password']")
	private WebElement pass;

	@FindBy(xpath = "//span[text()='login']")
	private WebElement loginBtn;

	// define the method---

	public void SetUserName(String userName) {
		sendKeys(uname, userName);

	}

	public void SetPassword(String Password) {
		sendKeys(pass, Password);

	}

	public void Clickloginbtn() {

		click(loginBtn);

	}

}

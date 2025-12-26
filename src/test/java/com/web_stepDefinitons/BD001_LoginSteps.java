package com.web_stepDefinitons;

import com.web_base.BaseClass;
import com.web_pages.BD001_LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class BD001_LoginSteps extends BaseClass{
	
	BD001_LoginPage bd001_LoginPage;
	

	@Given("the user is on the login page")
	public void the_user_is_on_the_login_page() {
		bd001_LoginPage = new BD001_LoginPage();
	}
	@When("the user enter the username {string}")
	public void the_user_enter_the_username(String uname) {
		bd001_LoginPage.SetUserName(uname);
	}
	@When("the user enter te password {string}")
	public void the_user_enter_te_password(String pass) {
		bd001_LoginPage.SetPassword(pass);
	}
	@When("click on the loginbutton")
	public void click_on_the_loginbutton() {
	
		bd001_LoginPage.Clickloginbtn();
	}
	@When("the user login successfully")
	public void the_user_login_successfully() {
		System.out.println("Sucessfully");
		
	   
	}


	
	
}

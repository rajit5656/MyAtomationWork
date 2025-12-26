package com.web_stepDefinitons;

import com.web_base.BaseClass;

import com.web_pages.BD002_LogoutPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class BD002_LogoutSteps extends BaseClass  {
	
	BD002_LogoutPage  bd002_LogoutPage ;
	
	@Given("the user is on the Homepage")
	public void the_user_is_on_the_homepage() {
		bd002_LogoutPage = new BD002_LogoutPage();
	   
	}
	
	@When("Click on the Profile icon")
	public void click_on_the_profile_icon() {
		bd002_LogoutPage.clickProIco();
	}
	
	@When("Click on the Yes button")
	public void click_on_the_yes_button() {
		bd002_LogoutPage.clickYesbtn();
	}
	
	@When("the user logout successfully")
	public void the_user_logout_successfully() {
	   System.out.println("successfully logout");
	}

}

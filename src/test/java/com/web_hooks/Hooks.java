package com.web_hooks;

import com.web_base.BaseClass;

import io.cucumber.java.After;

import io.cucumber.java.Before;

public class Hooks extends BaseClass {
	@Before
	public void beforeStep() {

		launchBrowser();
		enterAppUrl("https://app.begindaily.in/mnv-login");
		implicitWait();

	}

	@After
	public void afterSteps() {

		closeWindow();

	}
}

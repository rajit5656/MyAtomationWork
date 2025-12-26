package com.web_base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseClass {

	public static WebDriver driver;
	public static WebDriverWait wait;

	// Launch Browser
	public void launchBrowser() {

		driver = new ChromeDriver();

		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}
 
	// Enter URL
	public void enterAppUrl(String url) {
		driver.get(url);
	}

	// Implicit Wait
	public void implicitWait() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
	}

	// Click
	public void click(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element));
		element.click();
	}

	// SendKeys
	public void sendKeys(WebElement element, String data) {
		wait.until(ExpectedConditions.visibilityOf(element));
		element.clear();
		element.sendKeys(data);
	}

	// Close Browser
	public void closeWindow() {
		if (driver != null) {
			driver.quit();
		}

	}
}
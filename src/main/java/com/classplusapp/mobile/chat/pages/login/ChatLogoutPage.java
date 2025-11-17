package com.classplusapp.mobile.chat.pages.login;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileElement;

public class ChatLogoutPage extends BaseMobileAutomationPage {

	@FindBy(xpath = "//android.widget.ImageButton[@content-desc = 'open']")
	private WebElement imgMenuBar;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Settings']")
	private WebElement lblSettings;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Sign Out']")
	private WebElement lblSignOut;

	@FindBy(xpath = "co.classplus.app.test:id/b_option_left")
	private WebElement btnCancel;

	@FindBy(xpath = "//android.widget.Button[@text = 'SIGN OUT']")
	private WebElement btnSignOut;

	public WebElement scrollToElement = null;

	private static final Logger logger = Logger.getLogger(ChatLogoutPage.class.getName());

	public ChatLogoutPage(AppiumDriver<WebElement> driver) {
		super(driver);
		logger.info("Starting of ChatLogoutPage method");
		
		PageFactory.initElements(driver, this);
		visualComparisionPage = new VisualComparisionPage(driver);
		
		logger.info("Starting of ChatLogoutPage method");
	}

	public void clickOnMenuBar() {
		logger.info("Starting of clickOnMenuBar method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.imgMenuBar.click();

		logger.info("Ending of clickOnMenuBar method");
	}

	public void clickOnSettingsButton(){
		logger.info("Starting of clickOnSettingsButton method");

		try {

			scrollToElement = driver.findElement(MobileBy.AndroidUIAutomator(
					"new UiScrollable(new UiSelector()).scrollIntoView(new UiSelector().text(\"Settings\"));\""));

		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSettings.click();
		
		logger.info("Ending of clickOnSettingsButton method");
	}

	public void clickOnSignOutLabel() {
		logger.info("Starting of clickOnSignOutButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSignOut.click();
		
		logger.info("Ending of clickOnSignOutButton method");
	}

	public void clickOnCancelButton() {
		logger.info("Starting of clickOnCancelButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnCancel.click();

		logger.info("Ending of clickOnCancelButton method");
	}

	public void clickOnSignOutButton() {
		logger.info("Starting of clickOnSignOutButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnSignOut.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSignOut.click();

		logger.info("Ending of clickOnSignOutButton method");

	}
	
	public void clickOnSignOut(){
		logger.info("Starting of clickOnSignOut method");

		this.clickOnMenuBar();
		this.clickOnSettingsButton();
		this.clickOnSignOutLabel();
		this.clickOnSignOutButton();
		
		logger.info("Ending of clickOnSignOut method");
	}
}

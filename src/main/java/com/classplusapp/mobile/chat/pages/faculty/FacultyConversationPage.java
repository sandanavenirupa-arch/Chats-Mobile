package com.classplusapp.mobile.chat.pages.faculty;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.mobile.chat.pages.login.ChatsPage;
import com.classplusapp.mobile.chat.pages.login.VisualComparisionPage;

import io.appium.java_client.AppiumDriver;

public class FacultyConversationPage extends ChatsPage {

	@FindBy(xpath = "//android.widget.TextView[@text = 'Gunjan Preprod']")
	private WebElement lblSpecificUserProfile;

	@FindBy(id = "co.classplus.app.test:id/iv_back")
	private WebElement btnBackIcon;

	@FindBy(id = "co.classplus.app.test:id/tv_done")
	private WebElement btnOkay;

	private static final Logger logger = Logger.getLogger(FacultyConversationPage.class.getName());

	public FacultyConversationPage(AppiumDriver<WebElement> driver) {
		super(driver);
		logger.info("Starting of FacultyConversationPage method");
		
		PageFactory.initElements(driver, this);
		visualComparisionPage = new VisualComparisionPage(driver);
		
		logger.info("Starting of FacultyConversationPage method");
	}

	public void clickOnSpecificTutorMessageCard() {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSpecificUserProfile.click();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}

	public void clickOnDeleteConversationStudentEnd() {
		logger.info("Starting of clickOnDeleteConversationStudentEnd method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnOkay.click();

		logger.info("Ending of clickOnDeleteConversationStudentEnd method");
	}

	public void clickOnBackIcon() {
		logger.info("Starting of clickOnBackIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnBackIcon.click();

		logger.info("Ending of clickOnBackIcon method");
	}
}

package com.classplusapp.mobile.chat.pages.faculty;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.mobile.chat.pages.login.ChatsPage;
import com.classplusapp.mobile.chat.pages.login.VisualComparisionPage;

import io.appium.java_client.AppiumDriver;

public class Faculty2ToFaculty1ConversationPage extends ChatsPage {

	@FindBy(id = "co.classplus.app.test:id/tv_done")
	private WebElement btnOkay;
	
	@FindBy(id = "co.classplus.app.test:id/iv_back")
	private WebElement btnBackIcon;
	
	@FindBy(xpath = "//android.widget.TextView[@text = 'Vijaya']")
	private WebElement lblSpecificUserProfile2;

	private static final Logger logger = Logger.getLogger(Faculty2ToFaculty1ConversationPage.class.getName());

	public Faculty2ToFaculty1ConversationPage(AppiumDriver<WebElement> driver) {
		super(driver);
		logger.info("Starting of Faculty2ToFaculty1ConversationPage method");
		
		PageFactory.initElements(driver, this);
		visualComparisionPage = new VisualComparisionPage(driver);
		
		logger.info("Starting of Faculty2ToFaculty1ConversationPage method");
	}
	
	public void clickOnSpecificFacultyMessageCard() {
		logger.info("Starting of clickOnSpecificFacultyMessageCard method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSpecificUserProfile2.click();

		logger.info("Ending of clickOnSpecificFacultyMessageCard method");
	}

	public void clickOnDeleteConfirmation() {
		logger.info("Starting of clickOnDeleteConversationFacultyEnd method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnOkay.click();

		logger.info("Ending of clickOnDeleteConversationFacultyEnd method");
	}

	public void clickOnBackIcon() {
		logger.info("Starting of clickOnBackIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnBackIcon.click();

		logger.info("Ending of clickOnBackIcon method");
	}
}

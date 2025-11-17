package com.classplusapp.mobile.chat.pages.student;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.mobile.chat.pages.login.ChatsPage;
import com.classplusapp.mobile.chat.pages.login.VisualComparisionPage;

import io.appium.java_client.AppiumDriver;

public class StudentInBatchChatGroupPage extends ChatsPage {

	@FindBy(xpath = "//android.widget.TextView[@text = 'Rupa Batch']")
	private WebElement lblSpecificBatchChatGroup;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Batch Information']")
	private WebElement lblBatchInformation;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Roopa']")
	private WebElement lblSpecificUserProfile;

	@FindBy(id = "co.classplus.app.test:id/iv_back")
	private WebElement btnBackIcon;

	@FindBy(id = "co.classplus.app.test:id/tv_option_1")
	private WebElement lblTurnOffOrOnReplies;

	private static final Logger logger = Logger.getLogger(StudentInBatchChatGroupPage.class.getName());

	public StudentInBatchChatGroupPage(AppiumDriver<WebElement> driver) {
		super(driver);
		logger.info("Starting of StudentInBatchChatGroupPage method");

		PageFactory.initElements(driver, this);
		visualComparisionPage = new VisualComparisionPage(driver);

		logger.info("Starting of StudentInBatchChatGroupPage method");
	}

	public void clickOnSpecificBatchChatGroup() {
		logger.info("Starting of clickOnSpecificBatchChatGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			logger.error(e.getMessage());
		}
		this.lblSpecificBatchChatGroup.click();

		logger.info("Ending of clickOnSpecificBatchChatGroup method");
	}

	public void clickOnBackIcon() {
		logger.info("Starting of clickOnBackIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnBackIcon.click();

		logger.info("Ending of clickAudioFile method");
	}

	public void clickOnBatchInformation() {
		logger.info("Staring of clickOnBatchInformation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblBatchInformation.click();

		logger.info("Ending of clickOnBatchInformation method");
	}

	public void clickOnIndividualTurnOffOnReplies() {
		logger.info("Starting of clickOnIndividualTurnOffOnReplies method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSpecificUserProfile.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblTurnOffOrOnReplies.click();

		logger.info("Ending of clickOnIndividualTurnOffOnReplies method");
	}
}

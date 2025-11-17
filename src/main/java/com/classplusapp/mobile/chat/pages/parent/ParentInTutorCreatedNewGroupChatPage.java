package com.classplusapp.mobile.chat.pages.parent;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.mobile.chat.pages.login.ChatsPage;
import com.classplusapp.mobile.chat.pages.login.VisualComparisionPage;

import io.appium.java_client.AppiumDriver;

public class ParentInTutorCreatedNewGroupChatPage extends ChatsPage {

	@FindBy(xpath = "//android.widget.TextView[@text = 'Gunjan Gupta']")
	private WebElement lblSpecificUserProfile;

	@FindBy(xpath = "//android.widget.TextView[@text = 'sciencegrp']")
	private WebElement lblNewGroupChatName;

	@FindBy(id = "co.classplus.app.test:id/iv_back")
	private WebElement btnBackIcon;

	@FindBy(id = "co.classplus.app.test:id/tv_done")
	private WebElement btnOkay;

	@FindBy(xpath = "//android.widget.TextView[@text = 'ScienceGrp']")
	private WebElement lblNewGroupChatNewName;

	private static final Logger logger = Logger.getLogger(ParentInTutorCreatedNewGroupChatPage.class.getName());

	public ParentInTutorCreatedNewGroupChatPage(AppiumDriver<WebElement> driver) {
		super(driver);
		logger.info("Starting of ParentInTutorCreatedNewGroupChatPage method");

		PageFactory.initElements(driver, this);
		visualComparisionPage = new VisualComparisionPage(driver);

		logger.info("Starting of ParentInTutorCreatedNewGroupChatPage method");
	}

	public void clickOnSpecificTutorMessageCard() {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		this.lblSpecificUserProfile.click();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}

	public void clickOnNewGroupChatCreatedByTutor() {
		logger.info("Starting of clickOnNewGroupChatCreatedByTutor method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.getElementIfVisible(driver, lblNewGroupChatName);
		this.lblNewGroupChatName.click();

		logger.info("Ending of clickOnNewGroupChatCreatedByTutor method");
	}

	public void clickOnNewGroupChatNameCreatedByTutor() {
		logger.info("Starting of clickOnNewGroupChatNameCreatedByTutor method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblNewGroupChatNewName.click();

		logger.info("Ending of clickOnNewGroupChatNameCreatedByTutor method");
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

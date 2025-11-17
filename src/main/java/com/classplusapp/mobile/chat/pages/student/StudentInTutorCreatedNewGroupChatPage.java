package com.classplusapp.mobile.chat.pages.student;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.mobile.chat.pages.login.ChatsPage;
import com.classplusapp.mobile.chat.pages.login.VisualComparisionPage;

import io.appium.java_client.AppiumDriver;

public class StudentInTutorCreatedNewGroupChatPage extends ChatsPage {

	@FindBy(xpath = "//android.widget.TextView[@text = 'sciencegrp']")
	private WebElement lblNewGroupChatName;

	@FindBy(xpath = "//android.widget.TextView[@text = 'ScienceGrp']")
	private WebElement lblNewGroupChatNewName;

	@FindBy(id = "co.classplus.app.test:id/iv_back")
	private WebElement btnBackIcon;

	@FindBy(id = "co.classplus.app.test:id/tv_done")
	private WebElement btnOkay;

	private static final Logger logger = Logger.getLogger(StudentInTutorCreatedNewGroupChatPage.class.getName());

	public StudentInTutorCreatedNewGroupChatPage(AppiumDriver<WebElement> driver) {
		super(driver);
		logger.info("Starting of clickOnNewGroupChatCreatedByTutor method");
		
		PageFactory.initElements(driver, this);
		visualComparisionPage = new VisualComparisionPage(driver);
		
		logger.info("Starting of clickOnNewGroupChatCreatedByTutor method");
	}

	public void clickOnNewGroupChatCreatedByTutor() {
		logger.info("Starting of clickOnNewGroupChatCreatedByTutor method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblNewGroupChatName.click();

		logger.info("Ending of clickOnNewGroupChatCreatedByTutor method");
	}

	public void clickOnNewGroupChatNameCreatedByTutor() {
		logger.info("Starting of clickOnNewGroupChatNameCreatedByTutor method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblNewGroupChatNewName.click();

		logger.info("Ending of clickOnNewGroupChatNameCreatedByTutor method");
	}

	public void clickOnBtnBack() {
		logger.info("Starting of clickOnBtnBack method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnBackIcon.click();

		logger.info("Ending of clickOnBtnBack method");
	}

	public void clickOnDeleteConversationStudentEnd() {
		logger.info("Starting of clickOnDeleteConversationStudentEnd method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnOkay.click();

		logger.info("Ending of clickOnDeleteConversationStudentEnd method");
	}
}

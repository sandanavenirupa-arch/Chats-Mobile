package com.classplusapp.mobile.chat.pages.student;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.mobile.chat.pages.login.ChatsPage;
import com.classplusapp.mobile.chat.pages.login.VisualComparisionPage;

import io.appium.java_client.AppiumDriver;

public class StudentNewGroupChatPage extends ChatsPage {

	@FindBy(id = "co.classplus.app.test:id/et_search")
	private WebElement lblSearchStudent;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Rajitha']")
	private WebElement chkAddParticipant;
	
	@FindBy(xpath = "//android.widget.TextView[@text = 'Raghava']")
	private WebElement chkAddParticipant2;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Mallesh']")
	private WebElement chkAddParticipant1;

	@FindBy(xpath = "//android.widget.TextView[@text = 'OrangeGrp']")
	private WebElement lblGroupChatName;

	@FindBy(id = "co.classplus.app.test:id/tv_option_1")
	private WebElement lblTurnOffOrOnReplies;

	@FindBy(id = "co.classplus.app.test:id/iv_back")
	private WebElement btnBackIcon;

	@FindBy(xpath = "//android.widget.ImageButton[@content-desc = 'Navigate up']")
	private WebElement btnBackIconInGroup;

	private static final Logger logger = Logger.getLogger(StudentNewGroupChatPage.class.getName());

	public StudentNewGroupChatPage(AppiumDriver<WebElement> driver) {
		super(driver);
		logger.info("Starting of clickOnaddParticipantCheckBox method");
		
		PageFactory.initElements(driver, this);
		visualComparisionPage = new VisualComparisionPage(driver);
		
		logger.info("Starting of clickOnaddParticipantCheckBox method");
	}

	public void clickOnAddParticipantCheckBox(String studentName1, String studentName2, String studentName3) {
		logger.info("Starting of clickOnaddParticipantCheckBox method");

		this.lblSearchStudent.clear();
		this.lblSearchStudent.sendKeys(studentName1);
		this.chkAddParticipant.click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		this.lblSearchStudent.clear();
		this.lblSearchStudent.sendKeys(studentName2);
		this.chkAddParticipant1.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		this.lblSearchStudent.clear();
		this.lblSearchStudent.sendKeys(studentName3);
		this.chkAddParticipant2.click();

		logger.info("Ending of clickOnaddParticipantCheckBox method");
	}
	
	public void clickOnAddParticipantCheckBox(String studentName1) {
		logger.info("Starting of clickOnaddParticipantCheckBox method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchStudent.clear();
		this.lblSearchStudent.sendKeys(studentName1);
		this.chkAddParticipant.click();

		logger.info("Ending of clickOnaddParticipantCheckBox method");
	}

	public void clickOnNewGroupChatCreatedByStudent() {
		logger.info("Starting of clickOnNewGroupChatCreatedByStudent method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.getElementIfVisible(driver, lblGroupChatName);
		this.lblGroupChatName.click();

		logger.info("Ending of clickOnNewGroupChatCreatedByStudent method");
	}

	public void clickOnBackIcon() {
		logger.info("Starting of clickOnBackIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnBackIcon.click();

		logger.info("Ending of clickOnBackIcon method");
	}

	public void clickOnBackIconInGroup() {
		logger.info("Starting of clickOnBackIconInGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnBackIconInGroup.click();

		logger.info("Ending of clickOnBackIconInGroup method");
	}

	public void clickOnParticipant() {
		logger.info("Starting of clickOnParticipant method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.getElementIfVisible(driver, chkAddParticipant);
		this.chkAddParticipant.click();

		logger.info("Ending of clickOnParticipant method");
	}
	
	public void clickOnIndividualTurnOffOnReplies() {
		logger.info("Starting of clickOnIndividualTurnOffOnReplies method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblTurnOffOrOnReplies.click();

		logger.info("Ending of clickOnIndividualTurnOffOnReplies method");
	}
}

package com.classplusapp.mobile.chat.pages.faculty;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.mobile.chat.pages.login.ChatsPage;
import com.classplusapp.mobile.chat.pages.login.VisualComparisionPage;

import io.appium.java_client.AppiumDriver;

public class FacultyNewGroupChatPage extends ChatsPage {

	@FindBy(id = "co.classplus.app.test:id/et_search")
	private WebElement lblSearchFaculty;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Raghuna']")
	private WebElement chkAddParticipant;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Kiran']")
	private WebElement chkAddParticipant1;

	@FindBy(xpath = "//android.widget.TextView[@text = 'facultyGrp']")
	private WebElement lblGroupChatName;

	@FindBy(xpath = "//android.widget.TextView[@text = 'FacultyGrp']")
	private WebElement lblNewGroupChatName;

	@FindBy(id = "co.classplus.app.test:id/tv_option_1")
	private WebElement lblTurnOffOrOnReplies;

	@FindBy(id = "co.classplus.app.test:id/tv_done")
	private WebElement btnConfirmationDeleteGroup;

	@FindBy(id = "co.classplus.app.test:id/iv_back")
	private WebElement btnBackIcon;

	@FindBy(xpath = "//android.widget.ImageButton[@content-desc = 'Navigate up']")
	private WebElement btnBackIconInGroup;

	@FindBy(id = "co.classplus.app.test:id/tv_done")
	private WebElement btnOkay;

	private static final Logger logger = Logger.getLogger(FacultyNewGroupChatPage.class.getName());

	public FacultyNewGroupChatPage(AppiumDriver<WebElement> driver) {
		super(driver);
		logger.info("Starting of FacultyNewGroupChatPage method");

		PageFactory.initElements(driver, this);
		visualComparisionPage = new VisualComparisionPage(driver);
		
		logger.info("Starting of FacultyNewGroupChatPage method");
	}

	public void clickOnAddParticipantCheckBox(String facultyName1, String facultyName2) {
		logger.info("Starting of clickOnaddParticipantCheckBox method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchFaculty.sendKeys(facultyName1);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.chkAddParticipant.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchFaculty.clear();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchFaculty.sendKeys(facultyName2);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.chkAddParticipant1.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchFaculty.clear();

		logger.info("Ending of clickOnaddParticipantCheckBox method");
	}

	public void clickOnNewGroupChatCreatedByFaculty() {
		logger.info("Starting of clickOnNewGroupChatCreatedByFaculty method");

		this.getElementIfVisible(driver, lblGroupChatName);
		this.lblGroupChatName.click();

		logger.info("Ending of clickOnNewGroupChatCreatedByFaculty method");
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

	public void clickOnIndividualTurnOffOnReplies() {
		logger.info("Starting of clickOnIndividualTurnOffOnReplies method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.chkAddParticipant.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblTurnOffOrOnReplies.click();

		logger.info("Ending of clickOnIndividualTurnOffOnReplies method");
	}

	public void clickOnDeleteConversation() {
		logger.info("Starting of clickOnDeleteConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnOkay.click();

		logger.info("Ending of clickOnDeleteConversation method");
	}
}

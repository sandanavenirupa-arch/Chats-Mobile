package com.classplusapp.mobile.chat.pages.tutor;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import com.classplusapp.mobile.chat.pages.login.ChatsPage;
import com.classplusapp.mobile.chat.pages.login.VisualComparisionPage;

import io.appium.java_client.AppiumDriver;

public class BatchChatGroupPage extends ChatsPage {

	@FindBy(id = "co.classplus.app.test:id/tv_search")
	private WebElement lblSearchByName;

	@FindBy(id = "co.classplus.app.test:id/et_search")
	private WebElement lblSearchParticipants;

	@FindBy(id = "co.classplus.app.test:id/search_src_text")
	private WebElement lblSpecificGroup;

	@FindBy(id = "co.classplus.app.test:id/search_close_btn")
	private WebElement btnClose;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Rupa Batch']")
	private WebElement lblSpecificBatchChatGroup;

	@FindBy(xpath = "//android.widget.EditText[@text = 'Write something here…']")
	private WebElement lblTextMsg;

	@FindBy(id = "co.classplus.app.test:id/layoutSendChatMessage")
	private WebElement btnSend;

	@FindBy(xpath = "//android.widget.TextView[@text = 'DONE']")
	private WebElement btnDone;

	@FindBy(id = "com.android.permissioncontroller:id/permission_allow_button")
	private WebElement btnStaggingClassplusAllow;

	@FindBy(id = "co.classplus.app.test:id/imageViewInfo")
	private WebElement mnuVerticalIcon;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Batch Information']")
	private WebElement lblBatchInformation;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Rupa']")
	private WebElement lblSpecificUserProfile;

	@FindBy(id = "co.classplus.app.test:id/tv_cancel")
	private WebElement btnCancel;

	@FindBy(id = "co.classplus.app.test:id/iv_back")
	private WebElement btnBackIcon;

	@FindBy(xpath = "//android.widget.ImageButton[@content-desc = 'Navigate up']")
	private WebElement btnBackIconInBatchInformation;

	@FindBy(id = "co.classplus.app.test:id/tv_option_1")
	private WebElement lblTurnOffOrOnReplies;

	private static final Logger logger = Logger.getLogger(BatchChatGroupPage.class.getName());

	public BatchChatGroupPage(AppiumDriver<WebElement> driver) {
		super(driver);
		logger.info("Starting of BatchChatGroupPage method");
		
		PageFactory.initElements(driver, this);
		visualComparisionPage = new VisualComparisionPage(driver);
		
		logger.info("Starting of BatchChatGroupPage method");
	}

/*	public void setBatchName(String searvhBatchName) {
		logger.info("Starting of clickOnSearchByName method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchByName.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSpecificGroup.sendKeys(searvhBatchName);
	}
	*/

	public void clickOnCloseBtn() {
		logger.info("Starting of clickOnCloseBtn method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSpecificGroup.clear();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnClose.click();

		logger.info("Ending of clickOnCloseBtn method");
	}

	public void clickOnBackIcon() {
		logger.info("Starting of clickOnBackIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnBackIcon.click();

		logger.info("Ending of clickOnBackIcon method");
	}

	public void clickOnSearchParticipant(String searchParticipant) {
		logger.info("Starting of clickOnSearchParticipant method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchParticipants.sendKeys(searchParticipant);

		logger.info("Ending of clickOnSearchParticipant method");
	}

	public void clickOnIndividualTurnOffOnReplies() {
		logger.info("Starting of clickOnIndividualTurnOffOnReplies method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSpecificUserProfile.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblTurnOffOrOnReplies.click();

		logger.info("Starting of clickOnIndividualTurnOffOnReplies method");
	}

	public void clickOnBackIconInBatch() {
		logger.info("Starting of clickOnBackIconInBatch method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnBackIconInBatchInformation.click();

		logger.info("Starting of clickOnBackIconInBatch method");
	}
}

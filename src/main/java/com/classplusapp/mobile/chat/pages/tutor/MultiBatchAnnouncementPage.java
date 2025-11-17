package com.classplusapp.mobile.chat.pages.tutor;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.mobile.chat.pages.login.ChatsPage;
import com.classplusapp.mobile.chat.pages.login.VisualComparisionPage;

import io.appium.java_client.AppiumDriver;

public class MultiBatchAnnouncementPage extends ChatsPage {


	
	/*
	 * static final String xpath="co.classplus.app.test";
	 * 
	 * @FindBy(id = xpath+":id/et_search") private WebElement lblSearchByName;
	 */
	
	@FindBy(xpath = "//android.widget.TextView[@text = 'Multi-Batch Announcement']")
	private WebElement lblMultiBatchAnnocument;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Make Announcement']")
	private WebElement lblMakeAnnocument;

	@FindBy(id = "co.classplus.app.test:id/iv_add_recipient")
	private WebElement imgAddRecipent;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Select Batches']")
	private WebElement lblSelectBatches;

	@FindBy(id = "co.classplus.app.test:id/et_search")
	private WebElement lblSearchByName;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Rupa Batch']")
	private WebElement lblSpecificBatchName;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Chat-Automation-Batch']")
	private WebElement lblSpecificAddBatchName;

	@FindBy(id = "co.classplus.app.test:id/cb_send_sms")
	private WebElement chkSendSMS;

	@FindBy(xpath = "//android.widget.Button")
	private WebElement btnDone;

	@FindBy(id = "co.classplus.app.test:id/et_message")
	private WebElement edtTxtMsg;

	@FindBy(id = "co.classplus.app.test:id/option_1")
	private WebElement btnSend;

	@FindBy(id = "co.classplus.app.test:id/snackbar_text")
	private WebElement snackBarTxt;
	
	@FindBy(xpath = "//android.widget.ImageButton[@content-desc = 'Navigate up']")
	private WebElement btnNavigateUp;
	
	public MultiBatchAnnouncementPage(AppiumDriver<WebElement> driver) {
		super(driver);
		logger.info("Starting of MultiBatchAnnouncementPage method");

		PageFactory.initElements(driver, this);
		visualComparisionPage = new VisualComparisionPage(driver);

		logger.info("Starting of MultiBatchAnnouncementPage method");
	}

	private static final Logger logger = Logger.getLogger(MultiBatchAnnouncementPage.class.getName());

	public void clickOnMultiBatchAnnocument() {
		logger.info("Starting of clickOnMultiBatchAnnocument method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblMultiBatchAnnocument.click();

		logger.info("Ending of clickOnMultiBatchAnnocument method");
	}
	
	public void clickOnAddRecipient() {
		logger.info("Starting of clickOnAddRecipient method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.imgAddRecipent.click();
		
		logger.info("Ending of clickOnAddRecipient method");
	}

	public void clickOnSelectBatches(String batchName, String batchName1) {
		logger.info("Starting of clickOnSelectBatches method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.imgAddRecipent.click();

		try {
		
			this.lblSearchByName.sendKeys(batchName);
			Thread.sleep(5000);

		} catch (Exception e) {
			logger.error(e.getMessage());
		}

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSpecificBatchName.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchByName.clear();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchByName.sendKeys(batchName1);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSpecificAddBatchName.click();

		logger.info("Ending of clickOnSelectBatches method");
	}

	public void clickOnSendSMS() {
		logger.info("Starting of clickOnSendSMS method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.chkSendSMS.click();

		logger.info("Ending of clickOnSendSMS method");
	}

	public void clickOnDoneButton() {
		logger.info("Starting of clickOnBtnDone method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnDone.click();

		logger.info("Ending of clickOnBtnDone method");
	}
	
	public void clickOnNavigateUpButton() {
		logger.info("Starting of clickOnNavigateUpButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnNavigateUp.click();

		logger.info("Ending of clickOnNavigateUpButton method");
	}
	
	// Assertions for MultiBatchAnnouncement

	public String getLblMultiBatchAnnocumentText() {
		logger.info("Starting of getLblMultiBatchAnnocument method");
		logger.info("Ending of getLblMultiBatchAnnocument method");

		return lblMultiBatchAnnocument.getText();
	}

	public String getLblMakeAnnocumentText() {
		logger.info("Starting of getLblMakeAnnocument method");

		this.getElementIfVisible(driver, lblMakeAnnocument);

		logger.info("Ending of getLblMakeAnnocument method");

		return lblMakeAnnocument.getText();
	}

	public String getLblSelectBatches() {
		logger.info("Starting of getLblSelectBatches method");
		logger.info("Ending of getLblSelectBatches method");

		return lblSelectBatches.getText();
	}

	// Negative scenario for SelectBatchesWithEmptySpace
/*	public void clickOnSearchElementWithBlankSpace(String invalidSearchQuery) {
		logger.info("Starting of clickOnSearchElementInSelectBatches method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchByName.sendKeys(invalidSearchQuery);

		logger.info("Ending of clickOnSearchElementInSelectBatches method");
	}*/

	// Negative scenarios for sending announcement with empty message
	public void makeAnnouncementWithEmptyMessage(String name) {
		logger.info("Starting of makeAnnouncementWithEmptyMessage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.edtTxtMsg.sendKeys(name);

		logger.info("Ending of makeAnnouncementWithEmptyMessage method");
	}
	
/*	public void clearQuery() {
		logger.info("Starting of clearQuery method");
		logger.info("Ending of clearQuery method");

		this.lblSearchByName.clear();
	}
	*/
	public void clearQueryInChat() {
		logger.info("Starting of clearQuery method");
		logger.info("Ending of clearQuery method");

		this.edtTxtMsg.clear();
	}

	public String getSnackBarTxt() {
		logger.info("Starting of getSnackBarTxt method");
		logger.info("Ending of getSnackBarTxt method");
		return snackBarTxt.getText();
	}

	// Negative scenarios for send button
	public void clickOnBtnSend() {
		logger.info("Starting of clickOnBtnSend method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnSend.click();

		logger.info("Ending of clickOnBtnSend method");
	}
}

package com.classplusapp.mobile.chat.pages.tutor;

import java.time.Duration;
import java.util.List;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.mobile.chat.pages.login.ChatsPage;
import com.classplusapp.mobile.chat.pages.login.VisualComparisionPage;

import io.appium.java_client.AppiumDriver;

public class StartBroadCastPage extends ChatsPage {

	/*
	 * @FindBys({
	 * 
	 * @FindBy(id = "co.classplus.app.test:id/tv_recipient_name") }) private
	 * List<WebElement> lblActiveUserName;
	 */

	@FindBys({ @FindBy(xpath = "//*[contains(@resource-id,'co.classplus.app.test:id/tv_recipient_name')]") })
	private List<WebElement> lblActiveUserName;

	/*
	 * @FindBys({ @FindBy(xpath = "//*[contains(@class,'android.widget.TextView')]")
	 * }) private List<WebElement> lblActiveUserName;
	 */

	@FindBy(id = "co.classplus.app.test:id/ivOnlineStatus")
	private WebElement imgGreenColorDot;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Start a BroadCast']")
	private WebElement lblStartBroadCast;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Select Recipients']")
	private WebElement lblSelectRecepientTitle;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Start a broadcast']")
	private WebElement lblStartBroadCastTitle;

	@FindBy(id = "co.classplus.app.test:id/view_all_batches")
	private WebElement lblViewAll;

	@FindBy(id = "co.classplus.app.test:id/et_search")
	private WebElement lblSearchByName;

	@FindBy(id = "co.classplus.app.test:id/search_button")
	private WebElement btnSearch;

	@FindBy(id = "co.classplus.app.test:id/search_src_text")

	private WebElement lblSearchForBatch;

	@FindBy(id = "co.classplus.app.test:id/filter_checkbox")
	private WebElement chkSpecificBatchName;

	@FindBy(id = "co.classplus.app.test:id/option_1")
	private WebElement lblSelectAll;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Mallesh']")
	private WebElement lblSpecificUserProfile;

	@FindBy(xpath = "//android.widget.TextView[@text = 'roopa']")
	private WebElement lblSpecificUserProfile2;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Raghuna']")
	private WebElement lblSpecificUserProfileFaculty1;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Sangeetha']")
	private WebElement lblSpecificUserProfile2Faculty;

	@FindBy(id = "co.classplus.app.test:id/iv_add_recipient")
	private WebElement lblAddRecipient;

	@FindBy(xpath = "//android.widget.Button[@text = 'Next']")
	private WebElement btnNext;

	@FindBy(id = "com.android.permissioncontroller:id/permission_allow_button")
	private WebElement btnStaggingClassplusAllow;

	@FindBy(xpath = "com.android.permissioncontroller:id/permission_allow_foreground_only_button")
	private WebElement btnwhileUsingThisApp;

	@FindBy(id = "co.classplus.app.test:id/editTextChatWindow")
	private WebElement edtsendTextMessage;

	@FindBy(id = "co.classplus.app.test:id/layoutSendChatMessage")
	private WebElement btnSend;

	@FindBy(xpath = "//android.widget.TextView[2]")
	private WebElement itsEmptyOutTxt;

	@FindBy(id = "co.classplus.app.test:id/snackbar_text")
	private WebElement snackBarTxt;

	private static final Logger logger = Logger.getLogger(StartBroadCastPage.class.getName());

	public StartBroadCastPage(AppiumDriver<WebElement> driver) {
		super(driver);
		logger.info("Starting of StartBroadCastPage method");

		PageFactory.initElements(driver, this);
		visualComparisionPage = new VisualComparisionPage(driver);

		logger.info("Starting of StartBroadCastPage method");
	}

	public void clickOnStartBroadCast() {
		logger.info("Starting of clickOnStartBroadCast method");

		driver.manage().timeouts().implicitlyWait(45, TimeUnit.SECONDS);
		lblStartBroadCast.click();

		logger.info("Ending of clickOnStartBroadCast method");
	}

	public void clickOnViewAllLabel() {
		logger.info("Starting of clickOnViewAllLabel method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		lblViewAll.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		logger.info("Ending of clickOnViewAllLabel method");
	}

	public void clickOnSearchForBatch(String batchname) {
		logger.info("Starting of clickOnSearchForBatch method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		btnSearch.click();
		try {

			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			lblSearchForBatch.sendKeys(batchname);
		} catch (Exception e) {

			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			lblSearchForBatch.sendKeys(batchname);
		}

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		logger.info("Ending of clickOnSearchForBatch method");
	}

	public void clickOnSelectBatch() {
		logger.info("Starting of clickOnSelectBatch method");

		// this.getElementIfVisible(driver, lblSearchForBatch);
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		chkSpecificBatchName.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		logger.info("Ending of clickOnSelectBatch method");
	}

	public void clickOnSelectAllLabel() {
		logger.info("Starting of clickOnSelectAllLabel method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		lblSelectAll.click();

		logger.info("Ending of clickOnSelectAllLabel method");
	}

	public void clickOnSelectRecipientsFacultyEnd(String selectRecepient) {
		logger.info("Starting of clickOnSelectRecipientsFacultyEnd method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchByName.sendKeys(selectRecepient);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSpecificUserProfile2Faculty.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchByName.clear();

		logger.info("Ending of clickOnSelectRecipientsFacultyEnd method");
	}

	public void clickOnAddRecipientsFacultyEnd() {
		logger.info("Starting of clickOnAddRecipientsFacultyEnd method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblAddRecipient.click();

		logger.info("Ending of clickOnAddRecipientsFacultyEnd method");
	}

	public boolean getNoGreenDot() {
		logger.info("Starting of getNoGreenDot method");
		logger.info("Ending of getNoGreenDot method");

		try {
			return imgGreenColorDot.isDisplayed();
		} catch (org.openqa.selenium.NoSuchElementException e) {
			return false;
		}
	}

	/*
	 * public void clickOnSelectRecipients(String selectRecepient) {
	 * logger.info("Starting of clickOnSelectRecipients method");
	 * 
	 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
	 * this.lblSearchByName.sendKeys(selectRecepient);
	 * 
	 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
	 * this.lblSpecificUserProfile2.click();
	 * 
	 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
	 * this.lblSearchByName.clear();
	 * 
	 * logger.info("Ending of clickOnSelectRecipients method"); }
	 * 
	 * public void clickOnAddRecipients(String addRecepient) {
	 * logger.info("Starting of clickOnAddRecipients method");
	 * 
	 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
	 * this.lblAddRecipient.click();
	 * 
	 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
	 * this.lblSearchByName.sendKeys(addRecepient);
	 * 
	 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
	 * this.lblSpecificUserProfile.click();
	 * 
	 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
	 * this.lblSearchByName.clear();
	 * 
	 * logger.info("Ending of clickOnAddRecipients method"); }
	 */

	public void setTextMessage(String message) {
		logger.info("Starting of setTextMessage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.edtsendTextMessage.sendKeys(message);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnSend.click();

		logger.info("Ending of setTextMessage method");
	}

	public void clickOnNextButton() {
		logger.info("Starting of clickOnNextButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnNext.click();

		logger.info("Ending of clickOnNextButton method");
	}

	// Negative scenario for SelectRecepient Page
	public void clickOnSearchElementInSelectRecepients(String searchQuery) {
		logger.info("Starting of clickOnSearchElementInSelectRecepients method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchByName.sendKeys(searchQuery);

		driver.manage().timeouts().implicitlyWait(60, TimeUnit.SECONDS);

		logger.info("Ending of clickOnSearchElementInSelectRecepients method");
	}

	// Negative scenarios clearQueryButton in SearchElement at SelectRecepient Page
	public void clickOnClearQuery() {
		logger.info("Starting of clickOntextMsg method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchByName.clear();

		logger.info("Ending of clickOntextMsg method");
	}

	public String getStartBroadCastTxt() {
		logger.info("Starting of getStartBroadCastTxt method");
		logger.info("Ending of getStartBroadCastTxt method");

		return lblStartBroadCast.getText();
	}

	public String getSelectRecepientTitleTxt() {
		logger.info("Starting of getSelectRecepientTitleTxt method");
		logger.info("Ending of getSelectRecepientTitleTxt method");

		return lblSelectRecepientTitle.getText();
	}

	public String getLblStartBroadCastTitleText() {
		logger.info("Starting of getLblStartBroadCastTitle method");
		logger.info("Ending of getLblStartBroadCastTitle method");

		return lblStartBroadCastTitle.getText();
	}

	public String getItsEmptyOutTxt() {
		logger.info("Starting of getItsEmptyOutTxt method");
		logger.info("Ending of getItsEmptyOutTxt method");
		
		return itsEmptyOutTxt.getText();
	}

	public String getSnackBarTxt() {
		logger.info("Starting of getSnackBarTxt method");
		logger.info("Ending of getSnackBarTxt method");
		return snackBarTxt.getText();
	}
}

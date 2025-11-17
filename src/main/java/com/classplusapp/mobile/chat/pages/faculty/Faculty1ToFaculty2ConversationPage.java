package com.classplusapp.mobile.chat.pages.faculty;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.mobile.chat.pages.login.ChatsPage;
import com.classplusapp.mobile.chat.pages.login.VisualComparisionPage;

import io.appium.java_client.AppiumDriver;

public class Faculty1ToFaculty2ConversationPage extends ChatsPage {

	@FindBy(id = "co.classplus.app.test:id/et_search")
	private WebElement lblSearchUser;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Raghuna']")
	private WebElement lblSpecificUserProfile1;

	@FindBy(id = "co.classplus.app.test:id/btn_accept")
	private WebElement btnEnablePermissionsAccept;

	@FindBy(id = "com.android.permissioncontroller:id/permission_allow_button")
	private WebElement btnStaggingClassplusAllow1;

	@FindBy(id = "com.android.permissioncontroller:id/permission_allow_foreground_only_button")
	private WebElement btnWhileUsingThisApp;

	@FindBy(id = "co.classplus.app.test:id/llHeader")
	private WebElement lblSearchHeader;

	@FindBy(xpath = "//android.widget.EditText")
	private WebElement txtSearchElement;

	@FindBy(id = "co.classplus.app.test:id/iv_back")
	private WebElement btnBack;
	
	@FindBy(id = ("co.classplus.app.test:id/textViewChatsTitle"))
	private WebElement lblHeaderName;

	private static final Logger logger = Logger.getLogger(Faculty1ToFaculty2ConversationPage.class.getName());

	public Faculty1ToFaculty2ConversationPage(AppiumDriver<WebElement> driver) {
		super(driver);
		logger.info("Starting of Faculty1ToFaculty2ConversationPage method");
		
		PageFactory.initElements(driver, this);
		visualComparisionPage = new VisualComparisionPage(driver);
		
		logger.info("Starting of Faculty1ToFaculty2ConversationPage method");
	}

	public void clickOnSearchForFaculty(String facultyName) {
		logger.info("Starting of clickOnSearchForFaculty method");

		this.getElementIfVisible(driver, lblSearchUser);
		this.lblSearchUser.sendKeys(facultyName);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSpecificUserProfile1.click();

		/*driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnEnablePermissionsAccept.click();*/

		/*driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnWhileUsingThisApp.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnStaggingClassplusAllow1.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSpecificUserProfile1.click();*/

		logger.info("Ending of clickOnSearchForFaculty method");
	}
	
	public boolean getProfileHeaderNameTxt() {
		logger.info("Starting of getProfileHeaderNameTxt method");
		logger.info("Ending of getProfileHeaderNameTxt method");

		return lblHeaderName.isSelected();
	}
	
	public void clickOnSearchUserInChatPage(String facultyName) {
		logger.info("Starting of clickOnSearchUserInChatPage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchHeader.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.txtSearchElement.sendKeys(facultyName);

		logger.info("Ending of clickOnSearchUserInChatPage method");
	}

	public void clickOnBackIcon() {
		logger.info("Starting of clickOnBackIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnBack.click();

		logger.info("Ending of clickOnBackIcon method");
	}

	public void clickOnSpecificFacultyMessageCard() {
		logger.info("Starting of clickOnSpecificFacultyMessageCard method");

		this.lblSpecificUserProfile1.click();

		logger.info("Ending of clickOnSpecificFacultyMessageCard method");
	}
}

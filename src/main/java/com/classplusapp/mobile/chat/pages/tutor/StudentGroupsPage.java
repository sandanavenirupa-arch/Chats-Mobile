package com.classplusapp.mobile.chat.pages.tutor;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.mobile.chat.pages.login.ChatsPage;
import com.classplusapp.mobile.chat.pages.login.VisualComparisionPage;

import io.appium.java_client.AppiumDriver;

public class StudentGroupsPage extends ChatsPage {

	@FindBy(id = "co.classplus.app.test:id/tvStudentGroups")
	private WebElement lblStudentGroups;

	@FindBy(id = "co.classplus.app.test:id/tv_search")
	private WebElement lblSearchElement;

	@FindBy(id = "co.classplus.app.test:id/search_src_text")
	private WebElement lblSearchSendKeys;

	@FindBy(xpath = "//android.widget.TextView[@text = 'OrangeGrp']")
	private WebElement lblStudentGrp;

	@FindBy(xpath = "//android.widget.TextView[@text = 'leaveGrp']")
	private WebElement lblLeaveStudentGrp;

	@FindBy(id = "co.classplus.app.test:id/tv_cancel")
	private WebElement btnCancel;

	@FindBy(id = "co.classplus.app.test:id/imageViewInfo")
	private WebElement mnuVerticalIcon;

	@FindBy(id = "co.classplus.app.test:id/tv_option_2")
	private WebElement lblMuteOrUnmuteConversation;

	@FindBy(id = "co.classplus.app.test:id/tv_option_3")
	private WebElement lblClearConversation;

	@FindBy(id = "co.classplus.app.test:id/tv_option_4")
	private WebElement btnLeaveGroup;

	@FindBy(id = "co.classplus.app.test:id/tv_done")
	private WebElement btnConfirmationLeaveGroup;
	
	@FindBy(xpath = "//android.widget.TextView[@text = 'No conversation yet!']")
	private WebElement lblNoConversationYet;

	@FindBy(id = "co.classplus.app.test:id/tv_option_5")
	private WebElement lblGroupInformation;

	@FindBy(id = "co.classplus.app.test:id/tv_option_6")
	private WebElement btnDeleteGroup;

	@FindBy(id = "co.classplus.app.test:id/tv_done")
	private WebElement btnConfirmationDeleteGroup;

	@FindBy(id = "co.classplus.app.test:id/tv_option_7")
	private WebElement lblReportConversation;

	@FindBy(xpath = "//android.view.ViewGroup[1]/android.widget.CheckBox")
	private WebElement chkReport;

	@FindBy(id = "co.classplus.app.test:id/btn_submit")
	private WebElement btnReportSubmit;

	@FindBy(id = "co.classplus.app.test:id/iv_back")
	private WebElement btnBackIcon;

	@FindBy(xpath = "//android.widget.ImageButton[@content-desc = 'Navigate up']")
	private WebElement btnBackIconInGroup;

	@FindBy(id = "co.classplus.app.test:id/search_close_btn")
	private WebElement btnclose;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Student Groups']")
	private WebElement studentGroupsTitle;
	
	private static final Logger logger = Logger.getLogger(StudentGroupsPage.class.getName());

	public StudentGroupsPage(AppiumDriver<WebElement> driver) {
		super(driver);
		logger.info("Starting of clickOnStudentGroups method");
		
		PageFactory.initElements(driver, this);
		visualComparisionPage = new VisualComparisionPage(driver);
		
		logger.info("Starting of clickOnStudentGroups method");
	}

	public void clickOnStudentGroups() {
		logger.info("Starting of clickOnStudentGroups method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblStudentGroups.click();

		logger.info("Ending of clickOnStudentGroups method");
	}
	
	public  boolean isDisplayedStudentGroupsIcon() {
		logger.info("Starting of isDisplayedStudentGroupsIcon method");
		logger.info("Ending of isDisplayedStudentGroupsIcon method");
		
		return lblStudentGroups.isDisplayed();
	}

	public void clickOnSearchForStudentGroup(String GroupName) {
		logger.info("Starting of clickOnSearchForStudentGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchElement.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchSendKeys.sendKeys(GroupName);
		
		logger.info("Ending of clickOnSearchForStudentGroup method");
	}

	public void clickOnCloseButton() {
		logger.info("Starting of clickOnCloseButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchSendKeys.clear();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnclose.click();

		logger.info("Ending of clickOnCloseButton method");
	}

	public void clickOnStudentGroup() {
		logger.info("Starting of clickOnStudentGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblStudentGrp.click();

		logger.info("Ending of clickOnStudentGroup method");
	}

	public void clickOnStudentGroupForLeaveGroup() {
		logger.info("Starting of clickOnStudentGroupForLeaveGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			logger.error(e.getMessage());
		}

		this.lblLeaveStudentGrp.click();

		logger.info("Ending of clickOnStudentGroupForLeaveGroup method");
	}

	public void clickOnLeaveGroup() {
		logger.info("Starting of clickOnLeaveGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnLeaveGroup.click();

		logger.info("Ending of clickOnLeaveGroup method");
	}
	
	public void clickOnConfirmationLeaveGroupButton() {
		logger.info("Starting of clickOnConfirmationLeaveGroupButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnConfirmationLeaveGroup.click();

		logger.info("Ending of clickOnConfirmationLeaveGroupButton method");
	}
	
	

	public String getLeaveGroupTxt() {
		logger.info("Starting of getLeaveGroupTxt method");
		logger.info("Ending of getLeaveGroupTxt method");
		
		return btnLeaveGroup.getText();
	}


	public String getNoConversationTxt() {
		logger.info("Starting of getNoConversationTxt method");
		logger.info("Ending of getNoConversationTxt method");
		
		return lblNoConversationYet.getText();
	}

	public void clickOnCancelButton() {
		logger.info("Starting of clickOnCancelButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.mnuVerticalIcon.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnCancel.click();

		logger.info("Ending of clickOnCancelButton method");
	}

	public void clickOnBackIcon() {
		logger.info("Starting of clickOnBackIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnBackIcon.click();

		logger.info("Ending of clickOnBackIcon method");
	}

	public String getStudentGroupsTitleText() {
		logger.info("Starting of getStudentGroupsTitle method");
		logger.info("Ending of getStudentGroupsTitle method");

		return studentGroupsTitle.getText();
	}
}

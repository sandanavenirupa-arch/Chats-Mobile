package com.classplusapp.mobile.chat.pages.student;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.mobile.chat.pages.login.ChatsPage;
import com.classplusapp.mobile.chat.pages.login.VisualComparisionPage;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;

public class StudentConversationPage extends ChatsPage {

	@FindBy(id = "co.classplus.app.test:id/tv_search")
	private WebElement txtSearchElement;

	@FindBy(id = "co.classplus.app.test:id/textViewInternetBanner")
	private WebElement lblInfo;
	
	@FindBy(xpath = "//android.widget.TextView[@text = 'Gunjan']")
	private WebElement lblSpecificUserProfile;

	@FindBy(id = "co.classplus.app.test:id/iv_back")
	private WebElement btnBackIcon;

	@FindBy(id = "co.classplus.app.test:id/tv_done")
	private WebElement btnOkay;

	@FindBy(xpath = "//android.widget.TextView[@text = 'OrangeGrp']")
	private WebElement lblStudentGrp;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Batches']")
	private WebElement lblBatchesIcon;

	@FindBy(id = "co.classplus.app.test:id/search_src_text")
	private WebElement etSearchInBatches;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Rupa Batch']")
	private WebElement lblSpecificBatch;

	@FindBy(xpath = "//android.widget.TextView[@text = 'ASSIGNMENTS']")
	private WebElement lblAssignment;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Test one']")
	private WebElement lblAssignmentCard;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Talk to me instantly']")
	private WebElement lblTalkToTutor;
	
	@FindBy(xpath = "//android.widget.TextView[@text = 'Store']")
	private WebElement btnStore;
	
	@FindBy(xpath = "//android.widget.TextView[@text = 'Overview']")
	private WebElement lblOverview;
	
	@FindBy(xpath = "//android.widget.TextView[@text = 'Sampling 91 / course']")
	private WebElement btnCourseSelect;

	@FindBy(xpath = "//android.widget.ImageButton[@content-desc = 'Navigate up']")
	private WebElement btnNavigateUp;
	
	@FindBy(id = "co.classplus.app.test:id/tvDisappearingGroupTitle")
	private WebElement lblStoryTag;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Java Full Course | Java Tutorial for Beginners | Java Online Training | Edureka']")
	private WebElement lblStory;
	
	@FindBy(id = "co.classplus.app.test:id/tvDisappearingGroupExpiresAtText")
	private WebElement tvDisappearingGroupExpiresAtText;
	


	@FindBy(id = "co.classplus.app.test:id/iv_play")
	private WebElement btnPlayVideo;
	
	@FindBy(id = "co.classplus.app.test:id/play_pause_button")
	private WebElement btnPauseVideo;
	
	private static final Logger logger = Logger.getLogger(StudentConversationPage.class.getName());

	public StudentConversationPage(AppiumDriver<WebElement> driver) {
		super(driver);
		logger.info("Starting of clickOnSpecificTutorMessageCard method");
		
		PageFactory.initElements(driver, this);
		visualComparisionPage = new VisualComparisionPage(driver);
		
		logger.info("Starting of clickOnSpecificTutorMessageCard method");
	}

	public void clickOnSpecificTutorMessageCard() {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		//this.getElementIfVisible(driver, lblSpecificUserProfile);
		this.lblSpecificUserProfile.click();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}

	public void clickOnBatchesTab() {
		logger.info("Starting of clickOnBatchesTab method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblBatchesIcon.click();

		logger.info("Ending of clickOnBatchesTab method");
	}

	public void setBatchName(String searchBatchName) {
		logger.info("Starting of clickOnSearchForBatch method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.txtSearchElement.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.etSearchInBatches.sendKeys(searchBatchName);

		logger.info("Ending of clickOnSearchForBatch method");
	}

	public void clickOnSpecificBatch() {
		logger.info("Starting of clickOnSpecificBatch method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(3000);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		this.lblSpecificBatch.click();

		logger.info("Ending of clickOnSpecificBatch method");
	}

	public void clickOnAssignmentTab() {
		logger.info("Starting of clickOnAssignmentTab method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblAssignment.click();

		logger.info("Ending of clickOnAssignmentTab method");
	}

	public void clickOnAssignment() {
		logger.info("Starting of clickOnAssignment method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(3000);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		this.lblAssignmentCard.click();

		logger.info("Ending of clickOnAssignment method");
	}

	public void clickOnStore() {
		logger.info("Starting of clickOnStore method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnStore.click();

		logger.info("Ending of clickOnStore method");
	}
	
	public void clickOnTalkToTutor() {
		logger.info("Starting of clickOnTalkToTutor method");

		scrollToElement();
		this.lblTalkToTutor.click();

		logger.info("Ending of clickOnTalkToTutor method");
	}
	
	public String getLabelOverViewInStoreTxt() {
		logger.info("Starting of getLabelOverViewInStoreTxt method");
		logger.info("Ending of getLabelOverViewInStoreTxt method");
		
		return lblOverview.getText();
	}
	
	public String getStoryTagTxt() {
		logger.info("Starting of getStoryTagTxt method");
		logger.info("Ending of getStoryTagTxt method");
		
		return lblStoryTag.getText();
	}
	
	public boolean getDisapperingInfoTxt() {
		logger.info("Starting of getDisapperingInfoTxt method");
		logger.info("Ending of getDisapperingInfoTxt method");
		
		return tvDisappearingGroupExpiresAtText.isDisplayed();
	}
	
	public void scrollToElement() {
		try {
			scrollToElement = driver.findElement(MobileBy.AndroidUIAutomator(
					"new UiScrollable(new UiSelector()).scrollIntoView(new UiSelector().text(\"Talk to me instantly\"));\""));

		} catch (Exception e) {
			logger.error(e.getMessage());
		}

	}
	
	public void clickOnCourse() {
		logger.info("starting of clickOnCourse method ");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnCourseSelect.click();

		logger.info("ending of clickOnCourse method");
	}

	public void clickOnStory() {
		logger.info("Starting of clickOnStory method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblStory.click();

		logger.info("Ending of clickOnStory method");
	}
	
	public boolean isDisplayedStoryInChats() {
		logger.info("Starting of isDisplayedStoryInChats method");

		try {
			lblStory.isDisplayed();
		}catch(NoSuchElementException e) {
			return false;
		}
		return false;
	}
	
	public void clickOnPlayVideo() {
		logger.info("Starting of clickOnPlayVideo method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnPlayVideo.click();

		logger.info("Ending of clickOnPlayVideo method");
	}

	public void clickOnPauseVideo() {
		logger.info("Starting of clickOnPauseVideo method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnPauseVideo.click();

		logger.info("Ending of clickOnPauseVideo method");
	}
	
	

	public void clickOnDeleteConfirmationButtom() {
		logger.info("Starting of clickOnDeleteConfirmationButtom method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnOkay.click();

		logger.info("Ending of clickOnDeleteConfirmationButtom method");
	}

	public void clickOnBtnBack() {
		logger.info("Starting of clickOnBtnBack method");

		try {
			Thread.sleep(3000);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		this.btnBackIcon.click();

		logger.info("Ending of clickOnBtnBack method");

	}

	// student group card
	public void clickOnStudentGroup() {
		logger.info("Starting of clickOnStudentGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblStudentGrp.click();

		logger.info("Ending of clickOnStudentGroup method");
	}

	public void backToHome() {
		logger.info("Starting of backToHome method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnBackIcon.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnNavigateUp.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnBackIcon.click();

		logger.info("Ending of backToHome method");
	}
	
	
	
	/*public String getLblInfoText() {
		logger.info("Starting of getLblInfo method");
		logger.info("Ending of getLblInfo method");

		return lblInfo.getText();
	}*/
}

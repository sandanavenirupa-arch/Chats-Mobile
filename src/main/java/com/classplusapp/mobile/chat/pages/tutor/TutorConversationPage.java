package com.classplusapp.mobile.chat.pages.tutor;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.mobile.chat.pages.login.ChatsPage;
import com.classplusapp.mobile.chat.pages.login.VisualComparisionPage;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.TapOptions;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;

public class TutorConversationPage extends ChatsPage {

	@FindBy(xpath = "//android.widget.Button[@text = 'APPLY']")
	private WebElement btnApply;

	@FindBy(id = "co.classplus.app.test:id/layout_search_container")
	private WebElement lblSearchContainer;

	@FindBy(id = "co.classplus.app.test:id/tv_search")
	private WebElement lblSearchHeader;

	@FindBy(xpath = "//android.widget.EditText")
	private WebElement edtSearchElement;

	@FindBy(id = "co.classplus.app.test:id/search_src_text")
	private WebElement edtSearchText;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Rupa']")
	private WebElement lblStudentUserProfile;

	@FindBy(xpath = "//android.widget.TextView[@text = 'parent']")
	private WebElement lblParentUserProfile;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Vijaya']")
	private WebElement lblFacultyUserProfile;

	@FindBy(id = "co.classplus.app.test:id/btn_accept")
	private WebElement btnEnablePermissionsAccept;

	@FindBy(id = "com.android.permissioncontroller:id/permission_allow_foreground_only_button")
	private WebElement btnWhileUsingThisApp;

	@FindBy(id = "com.android.permissioncontroller:id/permission_allow_button")
	private WebElement btnStaggingClassplusAllow;
	
	@FindBys({
		@FindBy(xpath = "//android.widget.LinearLayout/android.widget.LinearLayout[1]/android.widget.LinearLayout[1]/android.widget.TextView[2]") })
	private List<WebElement> lblDateOrTimeTxt;

	@FindBy(id = "co.classplus.app.test:id/layoutAttachment")
	private WebElement imgAttachFile;

	@FindBy(xpath = "//android.widget.TextView[@text = 'CANCEL']")
	private WebElement btnCancel;

	@FindBy(id = "co.classplus.app.test:id/iv_back")
	private WebElement btnBack;

	@FindBy(xpath = "//android.widget.ImageButton[@content-desc = 'Navigate up']")
	private WebElement btnNavigateUp;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Batches']")
	private WebElement lblBatches;
	
	@FindBy(xpath = "//android.widget.TextView[@text = 'Rupa Batch']")
	private WebElement lblBatche;

	@FindBy(xpath = "//android.widget.TextView[@text = 'OVERVIEW']")
	private WebElement lblOverview;

	@FindBy(xpath = "//android.widget.TextView[@text = 'VIDEOS']")
	private WebElement lblVideos;

	@FindBy(id = "co.classplus.app.test:id/tv_search")
	private WebElement txtSearchElement;

	@FindBy(id = "co.classplus.app.test:id/search_src_text")
	private WebElement etSearchInBatches;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Rupa Batch']")
	private WebElement lblSpecificBatch;

	@FindBy(xpath = "//android.widget.TextView[@text = 'STUDENTS']")
	private WebElement lblStudentsTab;

	@FindBy(id = "co.classplus.app.test:id/iv_chat")
	private WebElement imgChat;

	@FindBy(xpath = "//android.widget.Button[@text = 'Add']")
	private WebElement btnAdd;

	@FindBy(id = "co.classplus.app.test:id/tv_option_2")
	private WebElement lblNewVideo;

	@FindBy(id = "co.classplus.app.test:id/et_enter_link")
	private WebElement lblPasteLink;

	@FindBy(id = "co.classplus.app.test:id/b_done")
	private WebElement btnCheckLink;

	@FindBy(id = "co.classplus.app.test:id/b_done")
	private WebElement btnAddVideo;

	@FindBy(xpath = "//android.widget.TextView[@text = 'INFO']")
	private WebElement lblInfo;

	@FindBy(id = "co.classplus.app.test:id/iv_chat")
	private WebElement lblChat;

	@FindBy(id = "co.classplus.app.test:id/tvUnreadConversationTitle")
	private WebElement lblUnseenHeader;

	@FindBy(id = "//androidx.recyclerview.widget.RecyclerView/android.widget.LinearLayout/android.widget.TextView[@text = 'Rupa']")
	private WebElement lblWaitingStudent;
	
	@FindBy(id = "//android.widget.TextView[@text = 'Java Full Course | Java Tutorial for Beginners | J']")
	private WebElement lblStoryTxt; 
	
	@FindBy(xpath = "(//android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.LinearLayout[1]/android.widget.LinearLayout[1]//android.widget.ImageView)[1]")
	private WebElement imgThreeDottedMenuInVideosTab;
	
	@FindBy(xpath= "//android.widget.TextView[@text = 'Delete']")
	private WebElement lblDeleteVideoTxt;
	
	@FindBy(id = "co.classplus.app.test:id/tv_done")
	private WebElement lblConfirmationDeleteTxt;

	
	
	private static final Logger logger = Logger.getLogger(TutorConversationPage.class.getName());

	public TutorConversationPage(AppiumDriver<WebElement> driver) {
		super(driver);
		logger.info("Starting of TutorConversationPage method");

		PageFactory.initElements(driver, this);

		logger.info("Starting of TutorConversationPage method");
	}

	public void clickOnChatsIcon() {
		logger.info("Starting of clickOnChatsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblChat.click();

		logger.info("Ending of clickOnChatsIcon method");
	}
	
	public void clickOnMenuVerticalIconInVideosTab() {
		logger.info("Starting of clickOnMenuVerticalIconInVideosTab method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.imgThreeDottedMenuInVideosTab.click();

		logger.info("Ending of clickOnMenuVerticalIconInVideosTab method");
	}
	
	public void clickOnDeleteVideo() {
		logger.info("Starting of clickOnDeleteVideo method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblDeleteVideoTxt.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblConfirmationDeleteTxt.click();

		logger.info("Ending of clickOnDeleteVideo method");
	}


	public void clickOnWaitingStudent() {
		logger.info("Starting of clickOnWaitingStudent method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblWaitingStudent.click();

		logger.info("Ending of clickOnWaitingStudent method");
	}

	public boolean getUnseenHeaderTxt() {
		logger.info("Starting of getUnseenHeaderTxt method");
		logger.info("Ending of getUnseenHeaderTxt method");

		return lblUnseenHeader.isDisplayed();
	}

	public String getWaitingStudentTxt() {
		logger.info("Starting of getWaitingStudentTxt method");
		logger.info("Ending of getWaitingStudentTxt method");

		return lblWaitingStudent.getText();
	}

	public void clickOnSpecificFacultyMessageCard() {
		logger.info("Starting of clickOnSpecificFacultyMessageCard method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(5000);
			this.lblFacultyUserProfile.click();

		} catch (InterruptedException e) {
			logger.error(e.getMessage());
		}
		logger.info("Ending of clickOnSpecificFacultyMessageCard method");
	}

	public void clickOnStudentsTab() {
		logger.info("Starting of clickOnStudentsTab method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblStudentsTab.click();

		logger.info("Ending of clickOnStudentsTab method");
	}

	public void clickOnStudentProfile() {
		logger.info("Starting of clickOnStudentProfile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblStudentUserProfile.click();

		logger.info("Ending of clickOnStudentProfile method");
	}

	public void clickOnChatIconInProfile() {
		logger.info("Starting of clickOnChatIconInProfile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.imgChat.click();

		logger.info("Ending of clickOnChatIconInProfile method");
	}

	public void clickOnSpecificParentMessageCard() {
		logger.info("Starting of clickOnSpecificParentMessageCard method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(5000);
			this.lblParentUserProfile.click();

		} catch (InterruptedException e) {
			logger.error(e.getMessage());
		}

		logger.info("Ending of clickOnSpecificParentMessageCard method");
	}

	public void setSearchForStudent(String studentName) {
		logger.info("Starting of setSearchForStudent method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.edtSearchElement.sendKeys(studentName);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblStudentUserProfile.click();

	/*	driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnEnablePermissionsAccept.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnWhileUsingThisApp.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnStaggingClassplusAllow.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblStudentUserProfile.click();*/

		logger.info("Ending of setSearchForStudent method");
	}

	public void clickOnSearchElementwithInvalidQuery(String invalidQuery) {
		logger.info("Starting of clickOnSearchElementwithInvalidQuery method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.edtSearchElement.sendKeys(invalidQuery);

		logger.info("Starting of clickOnSearchElementwithInvalidQuery method");
	}

	public void setSearchForParent(String parentName) {
		logger.info("Starting of setSearchForParent method");

		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			logger.error(e.getMessage());
		}

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.edtSearchElement.sendKeys(parentName);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblParentUserProfile.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnEnablePermissionsAccept.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnWhileUsingThisApp.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnStaggingClassplusAllow.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblParentUserProfile.click();

		logger.info("Ending of setSearchForParent method");
	}
	
	public void clickOnFacultyRecepient() {
		logger.info("Starting of clickOnParentRecepient method");
		
		this.lblFacultyUserProfile.click();
		
		logger.info("Starting of clickOnParentRecepient method");
	}

	public void setSearchForFaculty(String facultyName) {
		logger.info("Starting of setSearchForFaculty method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.edtSearchElement.sendKeys(facultyName);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblFacultyUserProfile.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnEnablePermissionsAccept.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnWhileUsingThisApp.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnStaggingClassplusAllow.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblFacultyUserProfile.click();

		logger.info("Ending of setSearchForFaculty method");
	}
	
	public List getDescendingOrder() {
		logger.info("Starting of getDescendingOrder method");

		List<String> listOfLHSDayStatus = new ArrayList<String>();
		List<String> strListTimeam = new ArrayList<String>();
		List<String> strListTimepm = new ArrayList<String>();
		List<String> strListYesterday = new ArrayList<String>();
		List<String> strListDate = new ArrayList<String>();
		// Condition for Different set of status of day chats
		for (int i = 1; i < lblDateOrTimeTxt.size(); i++) {
			if(!(lblDateOrTimeTxt.get(i).getText().isEmpty())) {
				if (lblDateOrTimeTxt.get(i).getText().endsWith("am"))
					strListTimeam.add(lblDateOrTimeTxt.get(i).getText());
				else if (lblDateOrTimeTxt.get(i).getText().endsWith("pm"))
					strListTimepm.add(lblDateOrTimeTxt.get(i).getText());
				else if (lblDateOrTimeTxt.get(i).getText().endsWith("day"))
					strListYesterday.add(lblDateOrTimeTxt.get(i).getText());
				else {
					strListDate.add(lblDateOrTimeTxt.get(i).getText().replace("/", "-"));
				}
			}
			
		}
		// date formate which is in string
		LocalDate[] date = new LocalDate[strListDate.size()];
		Date[] dat = new Date[strListDate.size()];
		for (int i = 0; i < strListDate.size(); i++) {
			try {
				date[i] = LocalDate.parse(strListDate.get(i));
				dat[i] = Date.from(date[i].atStartOfDay(ZoneId.systemDefault()).toInstant());

			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		// Descending order using sorting
		Collections.sort(strListTimeam, Collections.reverseOrder());
		Collections.sort(strListTimepm, Collections.reverseOrder());
		Collections.sort(strListYesterday);
		Arrays.sort(date, Collections.reverseOrder());
		// Adding to the list foor asserting the value
		for (String str : strListTimeam) {
			listOfLHSDayStatus.add(str);
		}
		for (String str : strListTimepm) {
			listOfLHSDayStatus.add(str);
		}
		for (String str : strListYesterday) {
			listOfLHSDayStatus.add(str);
		}
		for (Date str : dat) {
			SimpleDateFormat dateTimeFormatter = new SimpleDateFormat("YYYY/MM/dd");
			dateTimeFormatter.format(str);
			listOfLHSDayStatus.add(dateTimeFormatter.format(str));
		}
		logger.info("Ending of getDescendingOrder method");

		return listOfLHSDayStatus;

	}

	public List getDescendingOrderDayStatusOfLHSTxt() {
		logger.info("Starting of getDescendingOrderDayStatusOfLHS method");

		List<String> listOfLHSDayStatus = new ArrayList<String>();
		for (int i = 1; i < lblDateOrTimeTxt.size(); i++) {
			if(!(lblDateOrTimeTxt.get(i).getText()).isEmpty())
			listOfLHSDayStatus.add(lblDateOrTimeTxt.get(i).getText());
		System.out.println("empty field " +lblDateOrTimeTxt.get(i).getText().isEmpty());
	
		}

		logger.info("Ending of getDescendingOrderDayStatusOfLHS method");

		return listOfLHSDayStatus;
	}


	public void clickOnSearchUserInChatPage(String existingUser) {
		logger.info("Starting of clickOnSearchUserInChatPage method");

		try {
			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			this.lblSearchHeader.click();

		} catch (Exception e) {
			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			this.clickOnWebElement(lblSearchHeader);
		}

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.edtSearchText.sendKeys(existingUser);

		logger.info("Ending of clickOnSearchUserInChatPage method");
	}

	public void clickOnCancelButton() {
		logger.info("Starting of clickOnCancelButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.imgAttachFile.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnCancel.click();

		logger.info("Ending of clickOnCancelButton method");
	}

	public void clickOnSpecificStudentMessageCard() {
		logger.info("Starting of clickOnSpecificStudentMessageCard method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(5000);
			this.lblStudentUserProfile.click();

		} catch (InterruptedException e) {
			logger.error(e.getMessage());
		}

		logger.info("Ending of clickOnSpecificStudentMessageCard method");
	}

	public void backToHome() {
		logger.info("Starting of backToHome method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnBack.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnNavigateUp.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnBack.click();

		logger.info("Ending of backToHome method");
	}

	public void clickOnVideosTab() {
		logger.info("Starting of clickOnVideosTab method");

		Dimension size = driver.manage().window().getSize();
		int startX = (int) (size.width * 0.9);
		int endX = (int) (size.width * 0.2);
		int startY = size.height / 2;
		int endY = startY;
		for (int i = 0; i < 6; i++) {
			TouchAction t = new TouchAction(driver);
			t.press(PointOption.point(startX, startY)).waitAction(WaitOptions.waitOptions(Duration.ofMillis(1000)))
					.moveTo(PointOption.point(endX, endY)).release().perform();
		}

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnAdd.click();

		logger.info("Ending of clickOnVideosTab method");
	}

	public void clickOnNewVideo() {
		logger.info("Starting of clickOnNewVideo method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblNewVideo.click();

		logger.info("Ending of clickOnNewVideo method");
	}

	public void clickOnAddVideo() {
		logger.info("Starting of clickOnAddVideo method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblPasteLink.click();

		this.lblPasteLink.sendKeys("https://youtu.be/hBh_CC5y8-s");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnCheckLink.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnAddVideo.click();

		logger.info("Ending of clickOnAddVideo method");
	}

	public String getLblBatches() {
		logger.info("Starting of getLblBatches method");
		logger.info("Ending of getLblBatches method");

		return lblBatches.getText();
	}
	
	public String getBatcheName() {
		logger.info("Starting of getBatcheName method");
		logger.info("Ending of getBatcheName method");

		return lblBatche.getText();
	}

	public String getLblOverview() {
		logger.info("Starting of getLblOverview method");
		logger.info("Ending of getLblOverview method");

		return lblOverview.getText();
	}

	public String getLblVideos() {
		logger.info("Starting of getLblVideos method");
		logger.info("Ending of getLblVideos method");

		return lblVideos.getText();
	}

	public String getInfoTxt() {
		logger.info("Starting of getInfoTxt method");
		logger.info("Ending of getInfoTxt method");

		return lblInfo.getText();
	}
	
	public String getStoryTxt() {
		logger.info("Starting of getStoryTxt method");
		logger.info("Ending of getStoryTxt method");

		return lblStoryTxt.getText();
	}
}

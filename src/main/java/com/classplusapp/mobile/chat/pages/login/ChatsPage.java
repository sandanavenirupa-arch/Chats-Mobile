package com.classplusapp.mobile.chat.pages.login;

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

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;

public class ChatsPage extends BaseMobileAutomationPage {

	@FindBy(xpath = "//android.widget.TextView[@text = 'Classplus']")
	private WebElement lblHomeTitle;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Chats']")
	private WebElement lblChats;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Batches']")
	private WebElement lblBatchesIcon;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Batch Information']")
	private WebElement lblBatchInformation;

	@FindBy(id = "co.classplus.app.test:id/llHeader")
	private WebElement lblSearchHeader;

	@FindBy(xpath = "//android.widget.EditText")
	private WebElement txtSearchElement;

	@FindBy(id = "co.classplus.app.test:id/fabChat")
	private WebElement btnMoreOptionsFAB;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Start a Conversation']")
	private WebElement lblStartConversation;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Select Recipient']")
	private WebElement lblSelectRecepient;

	@FindBy(id = "co.classplus.app.test:id/filter_image")
	private WebElement lblFilters;

	@FindBy(xpath = "//android.widget.LinearLayout[1]/androidx.recyclerview.widget.RecyclerView[1]/android.widget.LinearLayout[1]/android.widget.CheckBox")
	private WebElement chkSelectStudentRecipient;

	@FindBy(xpath = "//android.widget.LinearLayout[1]/androidx.recyclerview.widget.RecyclerView[1]/android.widget.LinearLayout[2]/android.widget.CheckBox")
	private WebElement chkSelectParentRecipient;

	@FindBy(xpath = "//android.widget.LinearLayout[1]/androidx.recyclerview.widget.RecyclerView[1]/android.widget.LinearLayout[3]/android.widget.CheckBox")
	private WebElement chkSelectFacultyRecipient;

	@FindBy(id = ("co.classplus.app.test:id/clear_filters"))
	private WebElement lblClearFilters;

	@FindBy(xpath = ("//android.widget.Button[@text = 'APPLY']"))
	private WebElement btnApply;

	@FindBy(id = ("co.classplus.app.test:id/textViewChatsTitle"))
	private WebElement txtChatsTitle;

	@FindBy(xpath = ("//android.widget.TextView[@text = 'Test Data For Sending Text']"))
	private WebElement txtSentMessage;

	@FindBy(xpath = ("(//android.widget.LinearLayout[1]/android.widget.TextView)[last()]"))
	private WebElement lastMessageSentTxt;

	@FindBy(xpath = ("(//android.widget.RelativeLayout/android.widget.RelativeLayout[1]/android.widget.LinearLayout[1]/android.widget.LinearLayout[1]/android.widget.LinearLayout/android.widget.TextView)[last()]"))
	private WebElement lastMessageSentTimeStampTxt;

	@FindBy(xpath = ("(//android.widget.RelativeLayout/android.widget.LinearLayout[1]/android.widget.LinearLayout[1]/android.widget.LinearLayout[1]/android.widget.LinearLayout[2]/android.widget.TextView)[last()]\r\n"
			+ ""))
	private WebElement lastMessageRecievedTimeStampTxt;

	@FindBy(xpath = ("(//android.widget.LinearLayout/android.widget.LinearLayout[1]/android.widget.LinearLayout/android.widget.TextView[2])[1]"))
	private WebElement lastMessageSentLHSTimeStampTxt;

	@FindBy(xpath = ("//android.widget.TextView[@text = 'Testing Mute Operation']"))
	private WebElement txtMuteConversaton;

	@FindBy(xpath = ("//android.widget.TextView[@text = 'Testing UnMute Operation']"))
	private WebElement txtUnMuteConversaton;

	@FindBy(xpath = ("//android.widget.TextView[@text = 'Testing Turn On Replies']"))
	private WebElement txtTurnOnReplies;

	@FindBy(xpath = ("//android.widget.TextView[@text = 'sample.pdf']"))
	private WebElement txtUploadedDoc;

	@FindBy(id = ("co.classplus.app.test:id/fabDoodleRight"))
	private WebElement txtUploadedImg;

	@FindBy(xpath = ("//android.view.ViewGroup/android.widget.TextView"))
	private WebElement lblSelectedImages;

	@FindBy(xpath = "//android.widget.TextView[@text = 'It’s empty out here']")
	private WebElement itsEmptyOutTxt;

	@FindBy(xpath = "//android.widget.TextView[@text = 'No Participant to show']")
	private WebElement lblNoParticipantToShowTxt;

	@FindBy(xpath = "//android.widget.EditText[@text = 'Write something here…']")
	private WebElement lblTxtMsg;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Edit Profile']")
	private WebElement lblEditProfile;

	@FindBy(id = "co.classplus.app.test:id/ediProfilePicture")
	private WebElement btnEditProfilePicture;

	@FindBy(id = "co.classplus.app.test:id/tv_title")
	private WebElement lblUploadPhoto;

	@FindBy(xpath = "//android.widget.EditText[@text = 'Type your message here…']")
	private WebElement lblTxtMsgInAnnouncement;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Send']")
	private WebElement btnSendInAnnouncement;

	@FindBy(id = "co.classplus.app.test:id/layoutSendChatMessage")
	private WebElement btnSend;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Add Attachment']")
	private WebElement lblAttachFile;

	@FindBy(id = "co.classplus.app.test:id/layoutAttachment")
	private WebElement imgAttachFile;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Document']")
	private WebElement lblDocument;

	@FindBy(xpath = "//android.widget.TextView[@text = 'sample.pdf']")
	private WebElement lblTxtFile;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Image']")
	private WebElement lblImage;

	@FindBy(xpath = "//androidx.recyclerview.widget.RecyclerView/android.widget.RelativeLayout[1]/android.widget.TextView")
	private WebElement lblDateAndDay;

	@FindBy(xpath = "//android.widget.RelativeLayout[2]/android.widget.ImageView")
	private WebElement lblSelectMedia;

	@FindBy(xpath = "//android.widget.RelativeLayout[1]/android.widget.ImageView")
	private WebElement imgSelectImageFromMedia;

	@FindBys({ @FindBy(xpath = "//android.widget.RelativeLayout/android.widget.ImageView") })
	private List<WebElement> listOfImagesFromMedia;

	@FindBy(xpath = "//android.widget.TextView[@text = 'CANCEL']")
	private WebElement btnCancel;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Voice Memo']")
	private WebElement lblVoiceMemo;

	@FindBy(id = "co.classplus.app.test:id/btn_accept")
	private WebElement btnEnablePermissionsAccept;

	@FindBy(id = "com.android.permissioncontroller:id/permission_allow_foreground_only_button")
	private WebElement btnWhileUsingThisApp;

	@FindBy(id = "com.android.permissioncontroller:id/permission_allow_button")
	private WebElement btnStaggingClassplusAllow;

	@FindBy(xpath = "//android.widget.LinearLayout[2]/android.widget.ImageView")
	private WebElement btnAudioRecord;

	@FindBy(xpath = "//android.widget.Button[@text = 'TAP AND HOLD TO RECORD']")
	private WebElement btnRecord;

	@FindBy(id = "co.classplus.app.test:id/imageView_download_left")
	private WebElement imgDownloadDocFile;

	@FindBy(id = "co.classplus.app.test:id/imageView_download_left")
	private WebElement imgDownloadImgFile;

	@FindBy(id = "co.classplus.app.test:id/imageView_download_left")
	private WebElement imgDownloadAudioFile;

	@FindBy(xpath = "(//android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.LinearLayout/android.widget.RelativeLayout/android.view.ViewGroup/androidx.recyclerview.widget.RecyclerView/android.widget.RelativeLayout/android.widget.LinearLayout/android.widget.LinearLayout/android.widget.LinearLayout/android.widget.RelativeLayout/android.widget.FrameLayout/android.widget.ImageView)[last()]")
	private WebElement imgViewDocFile;

	@FindBy(id = "co.classplus.app.test:id/imageView_message_left")
	private WebElement imgViewImgFile;

	@FindBy(id = "co.classplus.app.test:id/imageView_message_left")
	private WebElement imgViewAudioFile;

	@FindBy(id = "com.search.music.mp3.musicplayer:id/play_close")
	private WebElement btnClose;

	@FindBy(id = "co.classplus.app.test:id/closeButton")
	private WebElement btnCloseAddPopUp;

	@FindBy(xpath = "//android.widget.Button[@text = 'DONE']") // changed one android.widget.TextView[@text = 'DONE']
	private WebElement lblDone;

	@FindBy(xpath = "//android.widget.TextView[@text = 'DONE']")
	private WebElement lblDoneInUploadingImage;

	@FindBy(id = "co.classplus.app.test:id/fabDoneDoodle")
	private WebElement btnFabDoneDoddle;

	@FindBy(id = "co.classplus.app.test:id/fabSend")
	private WebElement btnFabSend;

	@FindBy(xpath = "//android.widget.ImageButton")
	private WebElement btnFabDoodleRight;

	@FindBy(id = "co.classplus.app.test:id/ivCrop")
	private WebElement imgCrop;

	@FindBy(id = "co.classplus.app.test:id/crop_image_menu_crop")
	private WebElement mnuCrop;

	@FindBy(id = "co.classplus.app.test:id/ivText")
	private WebElement lbTTxtOnImage;

	@FindBy(xpath = "//android.widget.EditText")
	private WebElement etTxtOnImage;

	@FindBy(xpath = "//android.widget.LinearLayout[3]/android.widget.ImageView")
	private WebElement imgColorOfText;

	@FindBy(xpath = "//android.widget.ImageView[4]")
	private WebElement imgDrawMarker;

	@FindBy(xpath = "//android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.RelativeLayout[1]/android.widget.LinearLayout[1]/android.widget.RelativeLayout[1]/android.widget.RelativeLayout[1]/android.widget.LinearLayout[1]/android.widget.ImageView[1]")
	private WebElement btnNavigateFromDoc;

	@FindBy(id = "com.yozo.vivo.office:id/icon_back_im")
	private WebElement btnNavigateFromDocToChatPage;

	@FindBy(xpath = "//android.view.ViewGroup/android.widget.ImageButton")
	private WebElement btnNavigateBack;

	@FindBy(id = "co.classplus.app.test:id/imageViewInfo")
	private WebElement mnuVerticalIcon;

	@FindBy(id = "co.classplus.app.test:id/tv_option_1")
	private WebElement lblTurnOffOrOnReplies;

	@FindBy(id = "co.classplus.app.test:id/textViewInternetBanner")
	private WebElement lblInfo;

	@FindBy(id = "co.classplus.app.test:id/tv_option_2")
	private WebElement lblMuteOrUnmuteConversation;

	@FindBy(id = "co.classplus.app.test:id/tv_participants_group")
	private WebElement lblParticipantCount;

	@FindBy(id = "co.classplus.app.test:id/tv_header")
	private WebElement lblSelectedCount;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Batches']")
	private WebElement lblBatches;

	@FindBy(id = "co.classplus.app.test:id/tv_search")
	private WebElement txtSearchElementInBatches;

	@FindBy(id = "co.classplus.app.test:id/search_src_text")
	private WebElement etSearchInBatches;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Rupa Batch']")
	private WebElement lblSpecificBatch;

	@FindBy(xpath = "//androidx.recyclerview.widget.RecyclerView/android.widget.LinearLayout[2]/android.widget.TextView")
	private WebElement lblAnnouncentSentDate;

	@FindBy(xpath = "//android.widget.LinearLayout[3]/android.widget.RelativeLayout[1]/android.widget.LinearLayout/android.widget.TextView")
	private WebElement lblAnnouncementSentText;

	@FindBys({
			@FindBy(xpath = "//android.widget.LinearLayout/android.widget.LinearLayout[1]/android.widget.RelativeLayout") })
	private List<WebElement> lblListOfParticipantst;

	@FindBy(id = "co.classplus.app.test:id/textViewChatsTitle")
	private WebElement lblChatTitle;

	/*
	 * @FindBy(xpath = "//android.widget.TextView[@text = 'Mute conversation']")
	 * private WebElement lblMuteConversation;
	 * 
	 * @FindBy(xpath = "//android.widget.TextView[@text = 'Unmute conversation']")
	 * private WebElement lblUnmuteConversation;
	 */

	@FindBy(xpath = "//android.widget.TextView[@text = 'Clear conversation']")
	private WebElement lblClearConversation;

	@FindBy(id = "co.classplus.app.test:id/tv_no_messages")
	private WebElement lblMessagesYet;

	@FindBy(id = "co.classplus.app.test:id/touch_outside")
	private WebElement lblTouchOutSide;

	@FindBy(id = "co.classplus.app.test:id/tv_option_4")
	private WebElement lblDeleteConversation;

	@FindBy(id = "co.classplus.app.test:id/tv_done")
	private WebElement btnDone;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Report conversation']")
	private WebElement lblReportConversation;

	@FindBy(xpath = "//android.view.ViewGroup[1]/android.widget.CheckBox")
	private WebElement chkReport;

	@FindBy(id = "co.classplus.app.test:id/btn_submit")
	private WebElement btnSubmit;

	@FindBy(xpath = "//android.widget.ImageButton[@content-desc = 'Navigate up']")
	private WebElement btnNavigateUp;

	@FindBy(xpath = "//android.widget.TextView[@text = 'hey']")
	private WebElement lblMessage;

	@FindBy(id = "co.classplus.app.test:id/tv_option_1")
	private WebElement lblDeleteMessage;

	@FindBy(id = "co.classplus.app.test:id/tv_option_2")
	private WebElement lblCopyMessage;

	@FindBy(id = "co.classplus.app.test:id/ivOnlineStatus")
	private WebElement imgGreenColorDot;

	@FindBy(xpath = "//androidx.recyclerview.widget.RecyclerView/android.widget.RelativeLayout/android.widget.RelativeLayout")
	private WebElement lblPaste;

	@FindBy(xpath = "//android.widget.EditText")
	private WebElement edtTxtChatWindow;

	@FindBy(id = "co.classplus.app.test:id/search_close_btn")
	private WebElement btnClearQuery;

	@FindBy(id = "co.classplus.app.test:id/iv_back")
	private WebElement btnBack;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Start a BroadCast']")
	private WebElement lblStartBroadCast;

	@FindBy(xpath = ("//android.widget.Button[@text = 'Next']"))
	private WebElement btnNext;

	@FindBy(id = ("co.classplus.app.test:id/editTextChatWindow"))
	private WebElement etSendTextMessage;

	@FindBy(xpath = "//android.widget.TextView[@text = 'New group chat']")
	private WebElement lblNewGroupChat;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Add Participants']")
	private WebElement lblAddParticipant;

	@FindBy(xpath = "//android.widget.EditText[@text = 'Enter group name (required)']")
	private WebElement etGroupName;

	@FindBy(id = "co.classplus.app.test:id/btn_done")
	private WebElement lblCreateGroup;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Group Information']")
	private WebElement lblGroupInformation;

	@FindBy(xpath = "//android.widget.TextView[@text = 'GROUP NAME']")
	private WebElement lblGroupName;

	@FindBy(xpath = "//android.widget.TextView[@text = 'PARTICIPANTS()']")
	private WebElement lblParticipants;

	@FindBy(xpath = "//android.widget.ImageButton[@content-desc = 'Navigate up']")
	private WebElement btnbackIconInGroup;

	@FindBy(id = "co.classplus.app.test:id/tv_edit")
	private WebElement btnEdit;

	@FindBy(id = "co.classplus.app.test:id/et_grp_name")
	private WebElement lblEnterGroupName;

	@FindBy(id = "co.classplus.app.test:id/tv_edit")
	private WebElement btnSave;

	@FindBys({
			@FindBy(xpath = "//android.widget.LinearLayout/android.widget.LinearLayout[1]/android.widget.LinearLayout[1]/android.widget.TextView[2]") })
	private List<WebElement> lblDateOrTimeTxt;

	@FindBy(id = "co.classplus.app.test:id/et_search")
	private WebElement lblSearchStudent;

	@FindBy(id = "co.classplus.app.test:id/tv_option_6")
	private WebElement btnDeleteGroup;

	@FindBy(id = "co.classplus.app.test:id/tv_done")
	private WebElement btnConfirmationDeleteGroup;

	@FindBy(id = "co.classplus.app.test:id/tv_done")
	private WebElement btnOkay;

	@FindBy(xpath = "//android.widget.Toast[1]")
	private WebElement txtToastMessage;

	@FindBy(id = "co.classplus.app.test:id/et_search")
	private WebElement lblSearchByName;

	@FindBy(id = "co.classplus.app.test:id/tvMessages")
	private WebElement lblMessages;

	@FindBy(id = "co.classplus.app.test:id/search_src_text")
	private WebElement lblSpecificGroup;

	@FindBy(xpath = "//android.widget.TextView[@text = 'Rupa Batch']")
	private WebElement lblSpecificBatchChatGroup;

	@FindBy(id = "co.classplus.app.test:id/filter_image")
	private WebElement imgFilters;

	@FindBy(xpath = "//android.widget.FrameLayout[contains(@content-desc,'Chats')]")
	private WebElement statusOfChat;

	@FindBys({
			@FindBy(xpath = "//android.widget.LinearLayout/android.widget.LinearLayout[1]/android.widget.LinearLayout/android.widget.TextView[2]") })
	static private List<WebElement> lblDate;

	@FindBy(xpath = "(//android.widget.RelativeLayout/android.widget.TextView)[last()]")
	private WebElement lblDay;

	@FindBy(xpath = "(//androidx.recyclerview.widget.RecyclerView/android.widget.RelativeLayout/android.widget.TextView)[1]")
	private WebElement lblChatHistoryDate;

	public WebElement scrollToElement = null;

	public ChatsPage(AppiumDriver<WebElement> driver) {
		super(driver);
		logger.info("Starting of BaseChatCommonElementPage method");

		PageFactory.initElements(driver, this);
		visualComparisionPage = new VisualComparisionPage(driver);

		logger.info("Starting of BaseChatCommonElementPage method");
	}

	public void scrollIntoView(WebElement element) {
		logger.info("Starting of scrollIntoView method");

		JavascriptExecutor jsExec = (JavascriptExecutor) driver;
		jsExec.executeScript("arguments[0].scrollIntoView(true);", element);

		logger.info("Ending of scrollIntoView method");
	}

	public void clickOnNavigateUp() {
		logger.info("Starting of clickOnCloseButton method");

		this.btnNavigateUp.click();
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		logger.info("Ending of clickOnCloseButton method");
	}

	public void clickOnCloseButton() {
		logger.info("Starting of clickOnCloseButton method");

		//driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		//this.getElementIfClickable(driver, btnCloseAddPopUp);
		this.btnCloseAddPopUp.click();

		logger.info("Ending of clickOnCloseButton method");
	}

	public void clickOnChatsTab() {
		logger.info("Starting of clickOnChatsTab method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblChats.click();

		logger.info("Ending of clickOnChatsTab method");
	}

	public void clickOnChatTitle() {
		logger.info("Starting of clickOnChatTitle method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblChatTitle.click();

		logger.info("Starting of clickOnChatTitle method");
	}

	public String getChatsTitleTxt() {
		logger.info("Starting of getChatsTitleTxt method");
		logger.info("Starting of getChatsTitleTxt method");

		return lblChatTitle.getText();
	}

	public String getActiveStatusWithGreenColor() {
		logger.info("Starting of getActiveStatusWithGreenColor method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		String activeStatus = this.statusOfChat.getAttribute("content-desc");

		logger.info("Ending of getActiveStatusWithGreenColor method" + activeStatus);
		return activeStatus;
	}

	public void clickOnBatchesTab() {
		logger.info("Starting of clickOnBatchesTab method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblBatchesIcon.click();

		logger.info("Ending of clickOnBatchesTab method");
	}

	public void clickOnMoreOptionsFAB() {
		logger.info("Starting of clickOnMoreOptionsFAB method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnMoreOptionsFAB.click();

		logger.info("Ending of clickOnMoreOptionsFAB method");
	}

	public void clickOnBatchInformation() {
		logger.info("Staring of clickOnBatchInformation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblBatchInformation.click();

		logger.info("Ending of clickOnBatchInformation method");
	}

	public void clickOnCancelButton() {
		logger.info("Starting of clickOnCancelButton method");

		this.btnCancel.click();

		logger.info("Ending of clickOnCancelButton method");
	}

	public boolean isDisplayedMessagesTxt() {
		logger.info("Starting of isDisplayedMessagesTxt method");
		logger.info("Ending of isDisplayedMessagesTxt method");

		return lblMessages.isDisplayed();
	}

	public boolean isDisplayedMoreOptionsInChatsPage() {
		logger.info("Starting of isDisplayedMoreOptionsInChatsPage method");
		logger.info("Ending of isDisplayedMoreOptionsInChatsPage method");

		return btnMoreOptionsFAB.isDisplayed();
	}

	public void clickOnStartConversation() {
		logger.info("Starting of clickOnStartConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblStartConversation.click();

		logger.info("Ending of clickOnStartConversation method");
	}

	public String getClearConversationTxt() {
		return lblClearConversation.getText();
	}

	public boolean isDisplayedNoMessagesYet() {
		logger.info("Starting of isDisplayedNoMessagesYet method");
		logger.info("Ending of isDisplayedNoMessagesYet method");

		return lblMessagesYet.isDisplayed();
	}

	public String getMuteOrUnmuteConversationTxt() {
		logger.info("Starting of getMuteOrUnmuteConversationTxt method");
		logger.info("Ending of getMuteOrUnmuteConversationTxt method");

		return lblMuteOrUnmuteConversation.getText();
	}

	public String getTurnOffRepliesTxt() {
		logger.info("Starting of getTurnOffRepliesTxt method");
		logger.info("Ending of getTurnOffRepliesTxt method");

		return lblTurnOffOrOnReplies.getText();
	}

	public String getGroupInformationTxt() {
		logger.info("Starting of getGroupInformationTxt method");
		logger.info("Ending of getGroupInformationTxt method");

		return lblGroupInformation.getText();
	}

	public boolean isDisplayedGroupInformations() {
		logger.info("Starting of isDisplayedGroupInformations method");
		logger.info("Ending of isDisplayedGroupInformations method");

		return lblGroupInformation.isDisplayed();
	}

	public String getReportConversationTxt() {
		logger.info("Starting of getReportConversationTxt method");
		logger.info("Ending of getReportConversationTxt method");

		return lblReportConversation.getText();
	}

	public void clickOnOutSide() {
		logger.info("Starting of clickOnOutSide method");
		logger.info("Ending of clickOnOutSide method");

		this.lblTouchOutSide.click();
	}

	public void clickOnFiltersIcon() {
		logger.info("Starting of clickOnFiltersIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblFilters.click();

		logger.info("Ending of clickOnFiltersIcon method");
	}

	public void setWriteSomethingHere(String message) {
		logger.info("Starting of setWriteSomethingHere method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblTxtMsg.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblTxtMsg.sendKeys(message);

		logger.info("Ending of setWriteSomethingHere method");
	}

	public void clickOnEditProfile() {
		logger.info("Starting of clickOnEditProfile method");

		try {

			scrollToElement = driver.findElement(MobileBy.AndroidUIAutomator(
					"new UiScrollable(new UiSelector()).scrollIntoView(new UiSelector().text(\"Edit Profile\"));\""));

		} catch (Exception e) {
			logger.error(e.getMessage());
		}

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblEditProfile.click();

		logger.info("Ending of clickOnEditProfile method");
	}

	public void clickOnEditProfilePicture() {
		logger.info("Starting of clickOnEditProfilePicture method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnEditProfilePicture.click();

		logger.info("Ending of clickOnEditProfilePicture method");
	}

	public void clickOnUploadPhoto() {
		logger.info("Starting of clickOnUploadPhoto method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblUploadPhoto.click();

		logger.info("Ending of clickOnUploadPhoto method");
	}

	public void setEmoticons(String text) {
		String script = "arguments[0].value=' " + text + "';";
		((JavascriptExecutor) driver).executeScript(script, lblTxtMsg);
		lblTxtMsg.sendKeys(Keys.ENTER);
	}

	public void clickOnSendButton() {
		logger.info("Starting of clickOnSendButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnSend.click();

		logger.info("Ending of clickOnSendButton method");
	}

	public String getLastMessageSentTxt() {
		logger.info("Starting of getLastMessageSentTxt method");
		logger.info("Starting of getLastMessageSentTxt method");

		return lastMessageSentTxt.getText();
	}

	public String getLastMessageSentTimeStampTxt() {
		logger.info("Starting of getLastMessageSentTimeStampTxt method");
		logger.info("Starting of getLastMessageSentTimeStampTxt method");

		return lastMessageSentTimeStampTxt.getText();
	}

	public String getLastMessageRecievedTimeStampTxt() {
		logger.info("Starting of getLastMessageRecievedTimeStampTxt method");
		logger.info("Starting of getLastMessageRecievedTimeStampTxt method");

		return lastMessageRecievedTimeStampTxt.getText();
	}

	public String getLastMessageSentLHSTimeStampTxt() {
		logger.info("Starting of getLastMessageSentLHSTimeStampTxt method");
		logger.info("Starting of getLastMessageSentLHSTimeStampTxt method");

		return lastMessageSentLHSTimeStampTxt.getText();
	}

	public String currentSystemTime() {
		logger.info("Starting of currentSystemTime method");

		Date time = new Date();

		SimpleDateFormat formatTime = new SimpleDateFormat("hh:mm aa");
		String systemTime = formatTime.format(time);

		logger.info("Ending of currentSystemTime method");

		return systemTime;
	}

	public String getCurrentSystemDate() {
		logger.info("Starting of getCurrentSystemDate method");

		Date date = new Date();
		SimpleDateFormat formatTime = new SimpleDateFormat("yyyy/MM/dd");
		String systemDate = formatTime.format(date);

		logger.info("Ending of getCurrentSystemDate method");

		return systemDate;
	}

	public void clickOnNextButton() {
		logger.info("Starting of clickOnNextButton method");

		driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
		this.btnNext.click();

		logger.info("Ending of clickOnNextButton method");
	}

	// upload implementation
	public void clickOnAttachment() {
		logger.info("Starting of clickOnAttachment method");

		driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
		this.imgAttachFile.click();

		logger.info("Ending of clickOnAttachment method");
	}

	public void clickOnDocument() {
		logger.info("Starting of clickOnDocument method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblDocument.click();

		logger.info("Ending of clickOnDocument method");
	}

	public void setDocument() {
		logger.info("Starting of setDocument method");

		try {
			verticalScroll();
			Thread.sleep(2000);
			this.lblTxtFile.click();
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Ending of setDocument method");
	}

	public void clickOnImage() {
		logger.info("Starting of clickOnImage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblImage.click();

		logger.info("Ending of clickOnImage method");
	}

	public String getLongChatDay() throws InterruptedException {
		logger.info("Starting of getLongChatDay method");

		//driver.navigate().back();

		String longChatDay = null;
		while (true) {
			this.verticalScroll();
			longChatDay = lblDateAndDay.getText();
			if (lblDateAndDay.isDisplayed()) {
				break;
			}
		}

		logger.info("Ending of getLongChatDay method");
		return longChatDay;
	}

	public void clickOnNavigateBack() {
		driver.navigate().back();
	}

	public boolean isDisplayedLongChatDay() throws InterruptedException {
		logger.info("Starting of isDisplayedLongChatDay method");
		logger.info("Ending of isDisplayedLongChatDay method");

		try {
			while (true) {
				this.verticalScroll();
				if (lblDateAndDay.isDisplayed()) {
					return true;
				}
			}
		} catch (Exception e) {
			return false;
		}
	}

	public int getParticipantCountTxt() {
		logger.info("Starting of getParticipantCount method");

		int participantsInfo = this.getCountText(lblParticipantCount);

		logger.info("Ending of getParticipantCount method");

		return participantsInfo;
	}

	public String getSelectedCountTxt() {
		logger.info("Starting of getSelectedCountTxt method");

		String selectedCount = this.getCountText(lblSelectedCount).toString();

		logger.info("Ending of getSelectedCountTxt method");

		return selectedCount;
	}

	public int getListOfParticipantsCountTxt() {
		logger.info("Starting of getListOfParticipantsCount method");
		logger.info("Ending of getListOfParticipantsCount method");

		return this.lblListOfParticipantst.size();
	}

	public void setImage() {
		logger.info("Starting of setImage method");

		this.lblSelectMedia.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.getElementIfVisible(driver, imgSelectImageFromMedia);
		this.imgSelectImageFromMedia.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblDoneInUploadingImage.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.getElementIfVisible(driver, btnFabSend);
		this.btnFabSend.click();

		logger.info("Ending of setImage method");
	}

	public void selectMultipleImages() {
		logger.info("Starting of selectMultipleImages method");

		for (int i = 0; i < 20; i++) {
			System.err.println(listOfImagesFromMedia.size());
			this.listOfImagesFromMedia.get(i).click();
			if (i == 17) {
				try {
					verticalScroll();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}

		logger.info("Ending of selectMultipleImages method");
	}

	public void clickOnMedia() {
		logger.info("Starting of clickOnMedia method");

		this.lblSelectMedia.click();

		logger.info("Ending of clickOnMedia method");

	}

	public void clickOnSelectImageFromMedia() {
		logger.info("Starting of clickOnSelectImageFromMedia method");

		this.imgSelectImageFromMedia.click();

		logger.info("Ending of clickOnSelectImageFromMedia method");
	}

	public void clickOnDoneButtonInUploadImage() {
		logger.info("Starting of clickOnDoneButtonInUploadImage method");

		this.lblDoneInUploadingImage.click();

		logger.info("Ending of clickOnDoneButtonInUploadImage method");

	}

	public void clickOnFloatingActionButton() {
		logger.info("Starting of clickOnFloatingActionButton method");

		this.btnFabSend.click();

		logger.info("Ending of clickOnFloatingActionButton method");

	}

	public void selectPhoto() {
		logger.info("Starting of selectPhoto method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.imgSelectImageFromMedia.click();

		logger.info("Ending of selectPhoto method");

	}

	public void clickOnEnablePermissionsAcceptButton() {
		logger.info("Starting of clickOnEnablePermissionsAcceptButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnEnablePermissionsAccept.click();

		logger.info("Ending of clickOnEnablePermissionsAcceptButton method");
	}

	public void clickOnWhileUsingThisAppButton() {
		logger.info("Starting of clickOnWhileUsingThisAppButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnWhileUsingThisApp.click();

		logger.info("Ending of clickOnWhileUsingThisAppButton method");
	}

	public void clickOnStaggingClassplusAllowButton() {
		logger.info("Starting of clickOnStaggingClassplusAllowButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnStaggingClassplusAllow.click();

		logger.info("Ending of clickOnStaggingClassplusAllowButton method");
	}

	public void clickOnAudioRecordButton() {
		logger.info("Starting of clickOnAudioRecordButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnAudioRecord.click();

		logger.info("Ending of clickOnAudioRecordButton method");
	}

	public void clickOnTapAndHoldButton() {
		logger.info("Starting of clickOnTapAndHoldButton method");

		By btnRecord = By.xpath("//android.widget.Button[@text = 'TAP AND HOLD TO RECORD']");
		this.getLongPressAction(btnRecord);

		logger.info("Ending of clickOnTapAndHoldButton method");
	}

	public void clickOnTapAndHoldForShortRecording() {
		logger.info("Starting of clickOnTapAndHoldButton method");

		By btnRecord = By.xpath("//android.widget.Button[@text = 'TAP AND HOLD TO RECORD']");
		this.btnRecord.click();

		logger.info("Ending of clickOnTapAndHoldButton method");
	}

	public void clickOnAddAttachmentDocument() {
		logger.info("Starting of clickOnAddAttachmentDocument method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblAttachFile.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblDocument.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnEnablePermissionsAccept.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnStaggingClassplusAllow.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblTxtFile.click();

		logger.info("Ending of clickOnAddAttachmentDocument method");
	}

	public void clickOnAddAttachmentImage() {
		logger.info("Starting of clickOnAddAttachmentImage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblAttachFile.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblImage.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnEnablePermissionsAccept.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnWhileUsingThisApp.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSelectMedia.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.imgSelectImageFromMedia.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblDoneInUploadingImage.click();

		logger.info("Ending of clickOnAddAttachmentImage method");
	}

	public void chkSelectStudentRecipient() {
		logger.info("Starting of chkSelectStudentRecipient method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		//this.getElementIfClickable(driver, chkSelectStudentRecipient);
		this.chkSelectStudentRecipient.click();

		logger.info("Ending of chkSelectStudentRecipient method");
	}

	public String isSelectedStudentCheckBox() {
		logger.info("Starting of isSelectedStudentCheckBox method");
		logger.info("Ending of isSelectedStudentCheckBox method");

		return chkSelectStudentRecipient.getAttribute("checked");
	}

	public void clickOnClearFilters() {
		logger.info("Starting of clickOnClearFilters method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblClearFilters.click();

		logger.info("Ending of clickOnClearFilters method");
	}

	public void chkSelectFacultyRecipient() {
		logger.info("Starting of chkSelectFacultyRecipient method");

		driver.manage().timeouts().implicitlyWait(45, TimeUnit.SECONDS);
		//this.getElementIfClickable(driver, chkSelectStudentRecipient);
		this.chkSelectFacultyRecipient.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		logger.info("Ending of chkSelectFacultyRecipient method");
	}

	public void chkSelectParentRecipient() {
		logger.info("Starting of chkSelectParentRecipient method");

		driver.manage().timeouts().implicitlyWait(45, TimeUnit.SECONDS);
		//this.getElementIfClickable(driver, chkSelectStudentRecipient);
		this.chkSelectParentRecipient.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		logger.info("Ending of chkSelectParentRecipient method");
	}

	public void clickOnApplyButton() {
		logger.info("Starting of clickOnApplyButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		btnApply.click();

		logger.info("Ending of clickOnApplyButton method");
	}

	public void clickOnDoneButton() {
		logger.info("Starting of clickOnDoneButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblDone.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		logger.info("Ending of clickOnDoneButton method");
	}

	public void clickOnAttachVoiceMemo() {
		logger.info("Starting of clickOnAttachVoiceMemo method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblAttachFile.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblVoiceMemo.click();

		By btnRecord = By.xpath("//android.widget.Button[@text = 'TAP AND HOLD TO RECORD']");
		this.getLongPressAction(btnRecord);

		logger.info("Ending of clickOnAttachVoiceMemo method");
	}

	public void clickOnAudioForShortRecording() {
		logger.info("Starting of clickOnAttachVoiceMemo method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblAttachFile.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblVoiceMemo.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnEnablePermissionsAccept.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnWhileUsingThisApp.click();

		By btnRecord = By.xpath("//android.widget.Button[@text = 'TAP AND HOLD TO RECORD']");
		driver.findElement(btnRecord).click();

		logger.info("Ending of clickOnAttachVoiceMemo method");
	}

	public void clickOnSendAnnouncement(String message) {
		logger.info("Starting of clickOnSendTextMessage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblTxtMsgInAnnouncement.sendKeys(message);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnSendInAnnouncement.click();

		logger.info("Ending of clickOnSendTextMessage method");

	}

	public void sendBroadCastDocument() {
		logger.info("Starting of sendBroadCastMessage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.imgAttachFile.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblDocument.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnEnablePermissionsAccept.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnStaggingClassplusAllow.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.imgAttachFile.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblDocument.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblTxtFile.click();

		logger.info("Ending of sendBroadCastMessage method");
	}

	public void clickOnDoddolingButton() {
		logger.info("Starting of clickOnDoddulingButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnFabDoodleRight.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.getElementIfVisible(driver, imgCrop);
		this.imgCrop.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(By.id("co.classplus.app.test:id/ImageView_image")).getScreenshotAs(OutputType.FILE);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.mnuCrop.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lbTTxtOnImage.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.etTxtOnImage.sendKeys("Welcome");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.imgColorOfText.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblDone.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.imgDrawMarker.click();

		TouchAction obj = new TouchAction(driver);
		obj.press(PointOption.point(551, 1238)).moveTo(PointOption.point(700, 2400)).release().perform();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblDone.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnFabSend.click();

		logger.info("Ending of clickOnDoddulingButton method");
	}

	public void clickOnMenuVerticalIcon() {
		logger.info("Starting of clickOnMenuVerticalIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.mnuVerticalIcon.click();

		logger.info("Ending of clickOnMenuVerticalIcon method");
	}

	public boolean isDisplayedMenuVerticalIcon() {
		logger.info("Starting of isDisplayedMenuVerticalIcon method");
		logger.info("Ending of isDisplayedMenuVerticalIcon method");

		return mnuVerticalIcon.isDisplayed();
	}

	public void clickOnMuteOrUnMuteConversation() {
		logger.info("Starting of clickOnMuteOrUnMuteConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblMuteOrUnmuteConversation.click();

		logger.info("Ending of clickOnMuteOrUnMuteConversation method");
	}

	public String getLblMuteOrUnmuteConversation() {
		return lblMuteOrUnmuteConversation.getText();
	}

	public String getTurnOffOrOnRepliesTxt() {
		return lblTurnOffOrOnReplies.getText();
	}

	public void clickOnBatchesIcon() {
		logger.info("Starting of clickOnBatchesIcon method");

		this.lblBatches.click();

		logger.info("Ending of clickOnBatchesIcon method");
	}

	public void setBatchName(String searchBatchName) {
		logger.info("Starting of setBatchName method");

		this.txtSearchElementInBatches.click();
		this.etSearchInBatches.sendKeys(searchBatchName);

		logger.info("Ending of setBatchName method");
	}

	public void clickOnSpecificBatch() {
		logger.info("Starting of clickOnSpecificBatch method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSpecificBatch.click();

		logger.info("Ending of clickOnSpecificBatch method");
	}

	public void clickOnAnnouncementTab() {
		logger.info("Starting of clickOnAnnouncementTab method");

		Dimension size = driver.manage().window().getSize();
		int startX = (int) (size.width * 0.9);
		int endX = (int) (size.width * 0.2);
		int startY = size.height / 2;
		int endY = startY;
		for (int i = 0; i < 5; i++) {
			TouchAction t = new TouchAction(driver);
			t.press(PointOption.point(startX, startY)).waitAction(WaitOptions.waitOptions(Duration.ofMillis(1000)))
					.moveTo(PointOption.point(endX, endY)).release().perform();
		}

		logger.info("Ending of clickOnAnnouncementTab method");
	}

	public String getAnnouncentSentDateTxt() {
		logger.info("Starting of getAnnouncentSentDateTxt method");
		logger.info("Ending of getAnnouncentSentDateTxt method");
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return lblAnnouncentSentDate.getText();
	}

	public String getAnnouncementSentTxt() {
		logger.info("Starting of getAnnouncementSentTxt method");
		logger.info("Ending of getAnnouncementSentTxt method");

		return lblAnnouncementSentText.getText();
	}

	public void clickOnClearConversation() {
		logger.info("Starting of clickOnClearConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblClearConversation.click();

		logger.info("Ending of clickOnClearConversation method");
	}

	public void clickOnReportConversation() {
		logger.info("Starting of clickOnReportConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblReportConversation.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.chkReport.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnSubmit.click();

		logger.info("Ending of clickOnReportConversation method");
	}

	public void clickOnTurnOffOnReplies() {
		logger.info("Starting of clickOnTurnOffOnReplies method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblTurnOffOrOnReplies.click();

		logger.info("Ending of clickOnTurnOffOnReplies method");
	}

	public void clickOnDeleteConversation() {
		logger.info("Starting of clickOnDeleteConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblDeleteConversation.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnDone.click();

		logger.info("Ending of clickOnDeleteConversation method");
	}

//	(//android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.LinearLayout/android.widget.RelativeLayout/android.view.ViewGroup/androidx.recyclerview.widget.RecyclerView/android.widget.RelativeLayout/android.widget.LinearLayout/android.widget.LinearLayout/android.widget.LinearLayout/android.widget.RelativeLayout/android.widget.FrameLayout/android.widget.ImageView)[last()]
	public boolean isDisplayedDownloadButton() {
		logger.info("Starting of isDisplayedDownloadButton method");
		logger.info("Ending of isDisplayedDownloadButton method");

		return imgDownloadDocFile.isDisplayed();
	}

	public void clickOnDownloadIcon() {
		logger.info("Starting of clickOnDownloadIcon method");

		this.imgDownloadDocFile.click();

		logger.info("Ending of clickOnDownloadIcon method");
	}

	public void clickOnDocumentFile() {
		logger.info("Starting of clickOnDocumentFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		// this.getElementIfVisible(driver, imgViewDocFile);
		this.imgViewDocFile.click();

		driver.navigate().back();

		logger.info("Ending of clickOnDocumentFile method");
	}

	public void setUserNameInBatchsPage(String searvhBatchName) {
		logger.info("Starting of setUserNameInBatchsPage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.txtSearchElementInBatches.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSpecificGroup.sendKeys(searvhBatchName);

		logger.info("Ending of setUserNameInBatchsPage method");
	}

	public void setUserNameInChatsPage(String searchUser) {
		logger.info("Starting of setUserNameInChatsPage method");

		this.lblSearchByName.click();

		this.lblSpecificGroup.sendKeys(searchUser);

		logger.info("Ending of setUserNameInChatsPage method");
	}

	public void setUserNameInStorePage(String searvhBatchName) {
		logger.info("Starting of setUserNameInStorePage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchByName.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchByName.sendKeys(searvhBatchName);

		logger.info("Ending of setUserNameInStorePage method");
	}

	public boolean isDisplayedSearchBar() {
		logger.info("Starting of isDisplayedSearchBar method");
		logger.info("Ending of isDisplayedSearchBar method");

		return txtSearchElementInBatches.isDisplayed();

	}

	public void clickOnSpecificBatchChatGroup() {
		logger.info("Starting of clickOnSpecificBatchChatGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSpecificBatchChatGroup.click();

		logger.info("Ending of clickOnSpecificBatchChatGroup method");
	}

	public String getHeaderNameTxt() {
		logger.info("Starting of getHeaderNameTxt method");
		logger.info("Ending of getHeaderNameTxt method");

		return txtChatsTitle.getText();
	}

	public boolean isDisplayedHeaderName() {
		logger.info("Starting of isHeaderNameDisplayed method");
		logger.info("Ending of isHeaderNameDisplayed method");

		return txtChatsTitle.isDisplayed();
	}

	public boolean isSelectedHeaderName() {
		logger.info("Starting of isSelectedHeaderName method");
		logger.info("Ending of isSelectedHeaderName method");

		return txtChatsTitle.isSelected();
	}

	public void clickOnRecepientLHSDateTxt() throws InterruptedException {
		logger.info("Starting of clickOnRecepientLHSDateTxt method");

		for (int i = 0; i < (lblDate.size()); i++) {
			System.out.println(lblDate.get(i).getText());
			if (lblDate.get(i).getText().matches("([0-9]{4})/([0-9]{2})/([0-9]{2})")) {
				if (i % 4 == 0) {
					verticalScroll();
					lblDate.get(i).click();
					//driver.navigate().back();
					break;
				}

			} else {
				logger.debug("There are no long days back chat");
			}
		}
		logger.info("Ending of clickOnRecepientLHSDateTxt method");
	}

	public String getDateTxt() throws InterruptedException {
		logger.info("Starting of getDateTxt method");

		String date = null;
		for (int i = 0; i < (lblDate.size()); i++) {
			System.out.println(lblDate.get(i).getText());
			if (lblDate.get(i).getText().matches("([0-9]{4})/([0-9]{2})/([0-9]{2})")) {
				if (i % 4 == 0) {
					verticalScroll();
					date = lblDate.get(i).getText();
					break;
				}

			} else {

				logger.debug("There are no long days back chat");
				return "false";
			}
		}
		logger.info("Ending of getDateTxt method");
		return date;
	}

	public String getDayTxt() {
		logger.info("Starting of getTodayTxt method");
		logger.info("Ending of getTodayTxt method");
		try {
			return lblDay.getText();
		} catch (Exception e) {
			return "false";
		}
	}

	public String getChatHistoryDate() {
		logger.info("Starting of getChatHistoryDate method");
		logger.info("Ending of getChatHistoryDate method");

		return lblChatHistoryDate.getText();
	}

	public boolean isDisplayedDateInChatList() {
		logger.info("Starting of isDisplayedDateInChatList method");
		logger.info("Ending of isDisplayedDateInChatList method");

		return lblDay.isDisplayed();
	}

	public boolean isDisplayedDayTxt() {
		logger.info("Starting of isDisplayedDayTxt method");
		logger.info("Ending of isDisplayedDayTxt method");

		return lblDay.isDisplayed();
	}

	public void clickOnViewImageFile() {
		logger.info("Starting of clickOnViewImageFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.imgDownloadImgFile.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.imgViewImgFile.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnNavigateBack.click();

		logger.info("Ending of clickOnViewImageFile method");
	}

	public void clickOnViewAudioFile() {
		logger.info("Starting of clickOnViewAudioFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.imgDownloadAudioFile.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.imgViewAudioFile.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnClose.click();

		logger.info("Ending of clickOnViewAudioFile method");
	}

	public void selectMessageToCopy(String copiedText) {
		logger.info("Starting of selectMessageToCopy method");

		By selectMsg = By.xpath("//android.widget.TextView[@text = 'hey']");
		this.getLongPressAction(selectMsg);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.mnuVerticalIcon.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblCopyMessage.click();

		By edtTxtChatWindow = By.xpath("//android.widget.EditText");
		this.getLongPressAction(edtTxtChatWindow);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblPaste.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.edtTxtChatWindow.sendKeys(copiedText);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnSend.click();

		logger.info("Ending of selectMessageToCopy method");
	}

	public void selectMessageToDelete() {
		logger.info("Starting of selectMessageToDelete method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		By selectMsg = By.xpath("//android.widget.TextView[@text = 'hey']");
		this.getLongPressAction(selectMsg);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.mnuVerticalIcon.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblDeleteMessage.click();

		logger.info("Ending of selectMessageToDelete method");
	}

	public boolean getNoGreenColorDisplayed() {
		logger.info("Starting of getNoGreenColorDisplayed method");
		logger.info("Starting of getNoGreenColorDisplayed method");

		try {
			return imgGreenColorDot.isDisplayed();
		} catch (NoSuchElementException e) {
			return false;
		}

	}

	public void clickonClearQuery() {
		logger.info("Starting of clickonClearQuery method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnClearQuery.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnClearQuery.click();

		logger.info("Ending of clickonClearQuery method");
	}

	public void clickOnBtnBack() {
		logger.info("Starting of clickOnBackIcon method");

		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			logger.error(e.getMessage());
		}
		this.btnBack.click();

		logger.info("Ending of clickOnBackIcon method");
	}

	public void scrollToElement() {
		try {
			scrollToElement = driver.findElement(MobileBy.AndroidUIAutomator(
					"new UiScrollable(new UiSelector()).scrollIntoView(new UiSelector().text(\"QUICK ACTIONS\"));\""));

		} catch (Exception e) {
			logger.error(e.getMessage());
		}

	}

	public void clickOnNewGroupChat() {
		logger.info("Starting of clickOnNewGroupChat method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblNewGroupChat.click();

		logger.info("Ending of clickOnNewGroupChat method");
	}

	public void clickOnEnterGroupName(String newGroupName) {
		logger.info("Starting of clickOnEnterGroupName method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.etGroupName.sendKeys(newGroupName);

		logger.info("Ending of clickOnEnterGroupName method");
	}

	public void clickOnCreateGroup() {
		logger.info("Starting of clickOnCreateGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblCreateGroup.click();

		logger.info("Ending of clickOnCreateGroup method");
	}

	public void clickOnGroupInformation() {
		logger.info("Starting of clickOnGroupInformation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblGroupInformation.click();

		logger.info("Ending of clickOnGroupInformation method");
	}

	public void clickOnBtnBackInGroupInfo() {
		logger.info("Starting of clickOnBtnBackInGroupInfo method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnbackIconInGroup.click();

		logger.info("Ending of clickOnBtnBackInGroupInfo method");
	}

	public void clickOnEditGroupName(String newGroupName) {
		logger.info("Starting of clickOnEditGroupName method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnEdit.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblEnterGroupName.sendKeys(newGroupName);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnSave.click();

		logger.info("Ending of clickOnEditGroupName method");
	}

	public List getDescendingOrder() {
		logger.info("Starting of getDescendingOrder method");

		List<String> listOfLHSDayStatus = new ArrayList<String>();
		List<String> strListTimeam = new ArrayList<String>();
		List<String> strListTimepm = new ArrayList<String>();
		List<String> strListTimetwelve = new ArrayList<String>();
		List<String> strListYesterday = new ArrayList<String>();
		List<String> strListDate = new ArrayList<String>();

		// Condition for Different set of status of day chats
		for (WebElement str : lblDateOrTimeTxt) {
			if (str.getText().endsWith("am")) 
				strListTimeam.add(str.getText());
			else if (str.getText().endsWith("pm")) {
				if(str.getText().contains("12:"))
				strListTimetwelve.add(str.getText());
					else
				strListTimepm.add(str.getText());
			}
			else if (str.getText().endsWith("DAY"))
				strListYesterday.add(str.getText());
			else {
				strListDate.add(str.getText().replace("/", "-"));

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
		
		for (String str : strListTimetwelve) {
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
		for (int i = 0; i < lblDateOrTimeTxt.size(); i++) {
			if (!(lblDateOrTimeTxt.get(i).getText()).isEmpty())
				listOfLHSDayStatus.add(lblDateOrTimeTxt.get(i).getText());
			System.out.println("empty field " + lblDateOrTimeTxt.get(i).getText().isEmpty());
					
						
			
		}

		logger.info("Ending of getDescendingOrderDayStatusOfLHS method");

		return listOfLHSDayStatus;
	}

	// search participant in groupInformation page
	public void clickOnSearchParticipant(String searchParticipant) {
		logger.info("Starting of clickOnSearchParticipant method");

		this.lblSearchStudent.clear();
		this.lblSearchStudent.sendKeys(searchParticipant);

		logger.info("Ending of clickOnSearchParticipant method");
	}

	public void clickOnDeleteGroup() {
		logger.info("Starting of clickOnDeleteGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnDeleteGroup.click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.btnConfirmationDeleteGroup.click();

		logger.info("Ending of clickOnDeleteGroup method");
	}

	public String getDeleteGroupTxt() {
		logger.info("Starting of getDeleteGroupTxt method");
		logger.info("Starting of getDeleteGroupTxt method");

		return btnDeleteGroup.getText();
	}

	public void clickOnDeleteConfirmation() {
		logger.info("Starting of clickOnDeleteConversationFacultyEnd method");

		try {
			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			this.btnOkay.click();
		} catch (Exception e) {
			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			this.clickOnWebElement(btnOkay);
		}

		logger.info("Ending of clickOnDeleteConversationFacultyEnd method");
	}

	// Negative scenario for SelectBatchesWithEmptySpace
	public void clickOnSearchElementWithInvalidQuery(String invalidSearchQuery) {
		logger.info("Starting of clickOnSearchElementInSelectBatches method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchByName.sendKeys(invalidSearchQuery);

		logger.info("Ending of clickOnSearchElementInSelectBatches method");
	}

	public boolean getImgFilter() {
		logger.info("Starting of getImgFilter method");
		logger.info("Ending of getImgFilter method");

		try {
			return imgFilters.isDisplayed();
		} catch (NoSuchElementException e) {
			return false;
		}
	}

	public void clearQuery() {
		logger.info("Starting of clearQuery method");
		logger.info("Ending of clearQuery method");

		this.lblSearchByName.clear();
	}

	public String getLblHomeTitleText() {
		logger.info("Starting of getLblHomeTitle method");
		logger.info("Ending of getLblHomeTitle method");

		return lblHomeTitle.getText();
	}

	public String getChatsTxt() {
		logger.info("Starting of getChatsTxt method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		logger.info("Ending of getChatsTxt method");

		return lblChats.getText();
	}

	public String getLblSelectRecepientText() {
		logger.info("Starting of getLblSelectRecepient method");
		logger.info("Ending of getLblSelectRecepient method");

		return lblSelectRecepient.getText();
	}

	public String getLblNewGroupChatText() {
		logger.info("Starting of getLblNewGroupChat method");
		logger.info("Ending of getLblNewGroupChat method");

		return lblNewGroupChat.getText();
	}

	public String getLblAddParticipantText() {
		logger.info("Starting of getLblAddParticipant method");
		logger.info("Ending of getLblAddParticipant method");

		return lblAddParticipant.getText();
	}

	public String getLblFiltersText() {
		logger.info("Starting of getLblFiltersText method");
		logger.info("Ending of getLblFiltersText method");

		return lblFilters.getText();
	}

	public String getLblInfoText() {
		logger.info("Starting of getLblInfo method");
		logger.info("Ending of getLblInfo method");

		return lblInfo.getText();
	}

	public String getLblMsgText() {
		logger.info("Starting of getLblMsgText method");
		logger.info("Ending of getLblMsgText method");

		return lblTxtMsg.getText();
	}

	public String getLblGroupName() {
		logger.info("Starting of getLblGroupName method");
		logger.info("Ending of getLblGroupName method");

		return lblGroupName.getText();
	}

	public String getLblParticipants() {
		logger.info("Starting of getLblParticipants method");
		logger.info("Ending of getLblParticipants method");

		return lblParticipants.getText();
	}

	public String getToastMessage() {
		logger.info("Starting of getToastMessage method");
		logger.info("Ending of getToastMessage method");

		System.out.println(txtToastMessage.getText());

		return txtToastMessage.getText();
	}

	public boolean getTxtChatsTitle() {
		logger.info("Starting of getTxtChatsTitle method");
		logger.info("Ending of getTxtChatsTitle method");

		return txtChatsTitle.isDisplayed();
	}

	public String getTxtSentMessage() {
		logger.info("Starting of getTxtSentMessage method");
		logger.info("Ending of getTxtSentMessage method");

		return txtSentMessage.getText();
	}

	public boolean getTxtMuteConversation() {
		logger.info("Starting of getTxtMuteConversation method");
		logger.info("Ending of getTxtMuteConversation method");

		return txtMuteConversaton.isDisplayed();
	}

	public int getNoOfCharacters(String sendMessage) {
		logger.info("Starting of getNoOfCharacters method");

		int noOfCharacters = sendMessage.length();

		logger.info("Ending of getNoOfCharacters method");

		return noOfCharacters;
	}

	public boolean getTxtUnmuteConversation() {
		logger.info("Starting of getTxtUnmuteConversation method");
		logger.info("Ending of getTxtUnmuteConversation method");

		return txtUnMuteConversaton.isDisplayed();
	}

	public boolean getTxtTurnOnReplies() {
		logger.info("Starting of getTxtTurnOnReplies method");
		logger.info("Ending of getTxtTurnOnReplies method");

		return txtTurnOnReplies.isDisplayed();
	}

	public String getTxtUploadedDoc() {
		logger.info("Starting of getTxtUploadedDoc method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		logger.info("Ending of getTxtUploadedDoc method");

		return txtUploadedDoc.getText();
	}

	public boolean isDisplayedImageTxt() {
		logger.info("Starting of getTxtUploadedImg method");
		logger.info("Ending of getTxtUploadedImg method");

		return txtUploadedImg.isDisplayed();
	}

	public String getSelectedImageTxt() {
		logger.info("Starting of getSelectedImageTxt method");
		logger.info("Ending of getSelectedImageTxt method");

		return lblSelectedImages.getText();
	}

	public void clickOnSearchElementInSelectRecepients(String searchQuery) {
		logger.info("Starting of clickOnSearchElementInSelectRecepients method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.lblSearchByName.sendKeys(searchQuery);

		logger.info("Ending of clickOnSearchElementInSelectRecepients method");
	}

	public String getItsEmptyOutTxt() {
		logger.info("Starting of getItsEmptyOutTxt method");
		logger.info("Ending of getItsEmptyOutTxt method");

		return itsEmptyOutTxt.getText();
	}

	public boolean getNoParticipantToShowTxt() {
		logger.info("Starting of getNoParticipantToShowTxt method");
		logger.info("Ending of getNoParticipantToShowTxt method");
		return lblNoParticipantToShowTxt.isDisplayed();
	}

}

package com.classplusapp.mobile.chat.tests.faculty;

import static com.classplusapp.mobile.chat.util.Constants.SELECT_RECEPIENT_TXT;
import static com.classplusapp.mobile.chat.util.Constants.SEND_TEXT_MESSAGE;
import static org.testng.Assert.assertTrue;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.classplusapp.mobile.chat.pages.faculty.FacultyInNewGroupPage;
import com.classplusapp.mobile.chat.pages.faculty.FacultyNewGroupChatPage;
import com.classplusapp.mobile.chat.pages.login.ChatLoginPage;
import com.classplusapp.mobile.chat.pages.login.ChatsPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.mobile.chat.tests.login.CommonChatConversationTest;
import com.classplusapp.mobile.chat.util.Constants;
import com.classplusapp.vo.MobileConfigurationVO;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Faculty CreatedNew Group Chat")
@Feature("New group chat")
public class FacultyInNewGroupChatTest extends CommonChatConversationTest {
	public static final Logger logger = Logger.getLogger(FacultyInNewGroupChatTest.class.getName());

	private ChatLoginPage facultyOneLoginPage, facultyTwoLoginPage = null;
	private FacultyNewGroupChatPage facultyNewGroupChatPage = null;
	//private ChatsPage facultyOneChatsPage = null;
	//private ChatsPage facultyTwoChatsPage = null;
	private FacultyInNewGroupPage facultyInNewGroupChatPage = null;

	@BeforeClass(groups="sanity")
	@Parameters({ "otp", "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2",
			"platformName2", "platformVersion2" })
	public void initNewGroupChatClass(String otp, String deviceName1, String udid1, String platformName1,
			String platformVersion1, String deviceName2, String udid2, String platformName2, String platformVersion2)
			throws Exception {
		logger.info("Starting of initClass method in NewGroupChatTest");

		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,
				platformVersion1);
		MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2,
				platformVersion2);

		this.initMobileDriver(mobileConfigurationVO1);

		this.facultyOneLoginPage = new ChatLoginPage(this.getMobileDriver(udid1));
		this.facultyOneLoginPage.loginToClassplusUsingMobileNumber(FACULTYONE_MOBILE_NUMBER, otp);

		this.initMobileDriver(mobileConfigurationVO2);

		this.facultyTwoLoginPage = new ChatLoginPage(this.getMobileDriver(udid2));
		this.facultyTwoLoginPage.loginToClassplusUsingMobileNumber(FACULTYTWO_MOBILE_NUMBER, otp);

		this.facultyNewGroupChatPage = new FacultyNewGroupChatPage(this.getMobileDriver(udid1));
		this.facultyInNewGroupChatPage = new FacultyInNewGroupPage(this.getMobileDriver(udid2));

		logger.info("Ending of initClass method in NewGroupChatTest");
	}

	@Test(priority = 1, description = "Verify New group chat in More Options",groups="sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify New group chat in More Options.")
	@Story(" Verify New group chat.")
	public void testNewGroupChat() {
		logger.info("Starting of testNewGroupChat method");
		

		try {
			facultyNewGroupChatPage.clickOnChatsTab();
			facultyNewGroupChatPage.clickOnMoreOptionsFAB();
			facultyNewGroupChatPage.clickOnNewGroupChat();

			// Assertion for label Chats in Home Page
			String lblAddParticipant = facultyNewGroupChatPage.getLblAddParticipantText();
			Assert.assertEquals(lblAddParticipant, expectedAssertionsProp.getProperty(Constants.ADD_PARTICIPANT_TXT));

		} catch (Exception e) {
			logger.error("Error occured while testing NewGroupChat", e);
		}

		logger.info("Ending of testNewGroupChat method");
	}

	@Test(priority = 2, description = "Verify selected list green dot or not if online in Add Participants Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify selected list green dot or not if online in Add Participants Pagee")
	@Story("Verify selected list  green dot or not if online in Add Participants  Page")
	public void testGreenDotInAddParticipantsByFaculty() {
		logger.info("Starting of testGreenDotInAddParticipantsByFaculty method");

		try {
			logger.debug(facultyNewGroupChatPage.getNoGreenColorDisplayed());
			Assert.assertFalse(facultyNewGroupChatPage.getNoGreenColorDisplayed());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing selected list  green dot or not if online : " + e.getMessage());
			logger.error("Error occured while testing selected list  green dot or not if online ", e);
		}

		logger.info("Ending of testGreenDotInAddParticipantsByFaculty method");
	}

	@Test(priority = 3, description = "Verify With No Filters In New Group Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Verify With No Filters In New Group Chat Page")
	@Story("Verify With No Filters In New Group Chat Page")
	public void testWithNoFilterOptionInNewGroupChat() {
		logger.info("Starting of testWithNoFilterOptionInNewGroupChat method");

		try {
			Assert.assertFalse(facultyNewGroupChatPage.getImgFilter());
			logger.debug(facultyNewGroupChatPage.getImgFilter());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing With No Filters In New Group Chat: " + e.getMessage());
			logger.error("Error occured while testing With No Filters In New Group Chat ", e);
		}

		logger.info("Ending of testWithNoFilterOptionInNewGroupChat method");
	}

	@Test(priority = 4, description = "Verify Whether New Group Can Be Create Without Any Participants Or Not")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Whether New Group Can Be Created Without Any Participants Or Not")
	@Story("Verify Whether New Group Can Be Created Without Any Participants Or Not")
	public void testCreateGroupWithoutParticipantsByFaculty() {
		logger.info("Starting of testCreateGroupWithoutParticipantsByFaculty method");

		try {
			facultyNewGroupChatPage.clickOnNextButton();
			
			Assert.assertEquals(facultyNewGroupChatPage.getToastMessage(),
					expectedAssertionsProp.getProperty(SELECT_RECEPIENT_TXT));

			Assert.assertEquals(facultyNewGroupChatPage.getSelectedCountTxt(),
					expectedAssertionsProp.getProperty(Constants.SELECTED_PARTICIPANT_COUNT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing create group without participants : " + e.getMessage());
			logger.error("Error occured while testing create group without participants", e);
		}

		logger.info("Ending of testCreateGroupWithoutParticipantsByFaculty method");
	}

	@Test(priority = 5, description = "Verify Add Participants to a New group chat",groups="sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Verify Add Participants to a New group chat.")
	@Story(" Verify Add Participants.")
	public void testAddParticipants() {
		logger.info("Starting of testAddParticipants method");

		try {
			facultyNewGroupChatPage.clickOnAddParticipantCheckBox(
					testDataProp.getProperty(Constants.ADD_FACULTY1_NEW_GROUP_CHAT),
					testDataProp.getProperty(Constants.ADD_FACULTY2_NEW_GROUP_CHAT));

			facultyNewGroupChatPage.clickOnNextButton();

			// Assertion for label Chats in Home Page
			String lblAddParticipant = facultyNewGroupChatPage.getLblNewGroupChatText();
			Assert.assertEquals(lblAddParticipant, expectedAssertionsProp.getProperty(Constants.NEW_GROUP_CHAT_TXT));

			Assert.assertEquals(facultyNewGroupChatPage.getParticipantCountTxt(),
					facultyNewGroupChatPage.getListOfParticipantsCountTxt());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Participants : " + e.getMessage());
			logger.error("Error occured while testing Add Participants", e);
		}

		logger.info("Ending of testAddParticipants method");
	}

	@Test(priority = 6, description = "Verify Creation of New group chat by Faculty",groups="sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Creation of New group chat by Faculty")
	@Story(" Verify Crete New group chat.")
	public void testCreateNewGroupChat() {
		logger.info("Starting of testCreateNewGroupChat method");
		try {
			facultyNewGroupChatPage
					.clickOnEnterGroupName(testDataProp.getProperty(Constants.FACULTY_CREATED_GROUP_NAME));
			facultyNewGroupChatPage.clickOnCreateGroup();

			String groupCreated = facultyNewGroupChatPage.getToastMessage();
			Assert.assertEquals(groupCreated,
					expectedAssertionsProp.getProperty("toast.message.group.created.successfully"));

		} catch (Exception e) {
			logger.error("Error occured while testing Create New Group Chat", e);
		}

		logger.info("Ending of testCreateNewGroupChat method");
	}

	@Test(priority = 7, description = "Verify Report Conversation in New group chat Page",groups="sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Report Conversation in New group chat Page.")
	@Story(" Verify Report Conversation.")
	public void testReportConversation() {
		logger.info("Starting of testReportConversation method");
		try {
			super.testReportConversation(facultyNewGroupChatPage);

		} catch (Exception e) {
			logger.error("Error occured while testing Report Conversation", e);
		}

		logger.info("Ending of testReportConversation method");
	}

	@Test(priority = 8, description = "Verify that multiple users can do chat or discussion in their group and every chat should be visible to every member of the group.", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that multiple users can do chat or discussion in their group and every chat should be visible to every member of the group.")
	@Story("Verify that multiple users can do chat or discussion in their group and every chat should be visible to every member of the group.")
	public void testMultipleUsersConversation() {
		logger.info("Starting of testMultipleUsersConversation method");

		try {
			super.testSendMessage(facultyNewGroupChatPage, testDataProp.getProperty(SEND_TEXT_MESSAGE));
			super.testSendButton(facultyNewGroupChatPage);

			Assert.assertEquals(facultyNewGroupChatPage.getTxtSentMessage(),
					testDataProp.getProperty(SEND_TEXT_MESSAGE));

			facultyInNewGroupChatPage.clickOnChatsTab();
			facultyInNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();

			super.testSendMessage(facultyInNewGroupChatPage, testDataProp.getProperty(SEND_TEXT_MESSAGE));
			super.testSendButton(facultyInNewGroupChatPage);

			Assert.assertEquals(facultyInNewGroupChatPage.getTxtSentMessage(),
					testDataProp.getProperty(SEND_TEXT_MESSAGE));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Multiple Users Conversation\" : " + e.getMessage());
			logger.error("Error occured while testing Multiple Users Conversation", e);
		}

		logger.info("Ending of testMultipleUsersConversation method");
	}

	@Test(priority = 9, description = "Verify that how much time is it taking to send a message from FacultyOne to FacultyTwo ")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that how much time is it taking to send a message from FacultyOne to FacultyTwo")
	@Story("Verify that how much time is it taking to send a message from FacultyOne to FacultyTwo")
	public void testConversationTimePeriodForFacultyOneToFacultyTwo() {
		logger.info("Starting of testConversationTimePeriodForFacultyOneToFacultyTwo method");

		try {
			super.testSendMessage(facultyNewGroupChatPage, testDataProp.getProperty(SEND_TEXT_MESSAGE));
			super.testSendButton(facultyNewGroupChatPage);
			Long SystemTimeAtTutorEnd = super.getConversationTimePeriod();
			// student end able to open tu

			String[] lastMessageSentTime = facultyNewGroupChatPage.getLastMessageSentTimeStampTxt().split("\\s");
			String[] lastMessageRecievedTime = facultyInNewGroupChatPage.getLastMessageRecievedTimeStampTxt()
					.split("\\s");

			Assert.assertEquals(lastMessageSentTime[0], lastMessageRecievedTime[0]);

			Long SystemTimeAtStudentEnd = super.getConversationTimePeriod();
			Long TimeDifference = (SystemTimeAtTutorEnd - SystemTimeAtStudentEnd);
			logger.debug(TimeDifference);

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing how much time is it taking to send a message from FacultyOne to FacultyTwo\" : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing Verify that how much time is it taking to send a message from FacultyOne to FacultyTwo",
					e);
		}

		logger.info("Ending of testConversationTimePeriodForFacultyOneToFacultyTwo method");
	}	

	//@Test(priority = 10, description = "Verify Parent can able to view Document in  Chat Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Parent can able to view Document in Chat Page.")
	@Story(" Verify Viewing the Document File By Parent.")
	public void testViewDocumentFileByFacultyOne() {
		logger.info("Starting of testViewDocumentFileByParent method");

		try {
			facultyInNewGroupChatPage.clickOnAttachment();
			facultyInNewGroupChatPage.clickOnDocument(); 
			super.testEnablePermission(facultyInNewGroupChatPage);//add permissions
			facultyInNewGroupChatPage.setDocument();

			Assert.assertEquals(this.facultyInNewGroupChatPage.getTxtUploadedDoc(),
					expectedAssertionsProp.getProperty(Constants.UPLOADED_FILENAME));

			Assert.assertTrue(facultyNewGroupChatPage.isDisplayedDownloadButton());

			facultyNewGroupChatPage.clickOnDownloadIcon();
			facultyNewGroupChatPage.clickOnEnablePermissionsAcceptButton();
		
			facultyNewGroupChatPage.clickOnStaggingClassplusAllowButton();

			facultyNewGroupChatPage.clickOnDocumentFile();

			Assert.assertTrue(facultyNewGroupChatPage.isDisplayedHeaderName());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing View Document File By Parent: " + e.getMessage());
			logger.error("Error occured while testing View Document File By Parent", e);
		}

		logger.info("Ending of testViewDocumentFileByParent method");
	}

	//@Test(priority = 11, description = "Verify Parent can able to send Document in Chat Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Parent can able to send Document in Chat Page.")
	@Story(" Verify Attach Document File By Parent.")
	public void testAttachDocumentFileByFacultyOne() {
		logger.info("Starting of testAttachDocumentFileByParent method");

		try {
			facultyNewGroupChatPage.clickOnAttachment();
			facultyNewGroupChatPage.clickOnDocument();
			super.testEnablePermission(facultyInNewGroupChatPage);
			facultyNewGroupChatPage.setDocument();

			Assert.assertEquals(this.facultyNewGroupChatPage.getTxtUploadedDoc(),
					expectedAssertionsProp.getProperty(Constants.UPLOADED_FILENAME));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach Document File By Parent: " + e.getMessage());
			logger.error("Error occured while testing Attach Document File By Parent", e);
		}

		logger.info("Ending of testAttachDocumentFileByParent method");
	}
/*

	@Test(priority = 10, description = "Verify Faculty1 can able to send Document in Chat Page",groups="sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Faculty1 can able to send Document in Chat Page.")
	@Story(" Verify Attach Document File By Faculty1.")
	public void testAttachDocumentFileByFaculty1() {
		logger.info("Starting of testAttachDocumentFileByFaculty1 method");

		try {
			facultyNewGroupChatPage.clickOnAttachment();
			facultyNewGroupChatPage.clickOnDocument();
			facultyNewGroupChatPage.clickOnEnablePermissionsAcceptButton();
			facultyNewGroupChatPage.clickOnWhileUsingThisAppButton();
			facultyNewGroupChatPage.clickOnStaggingClassplusAllowButton();
			facultyNewGroupChatPage.setDocument();

			Assert.assertEquals(this.facultyNewGroupChatPage.getTxtUploadedDoc(),
					expectedAssertionsProp.getProperty(Constants.UPLOADED_FILENAME));

		} catch (Exception e) {
			logger.error("Error occured while testing Attach Document File By Faculty1 ", e);
		}

		logger.info("Ending of testAttachDocumentFileByFaculty1 method");
	}

	@Test(priority = 11, description = "Verify Faculty2 can able to view Document in Chat Page",groups="sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Faculty2 can able to view Document in Chat Page.")
	@Story(" Verify Viewing the Document File By Faculty2.")
	public void testViewDocumentFileByFaculty2() {
		logger.info("Starting of testViewDocumentFileByFaculty2 method");

		try {
			Assert.assertTrue(facultyInNewGroupChatPage.isDisplayedDownloadButton());

			facultyInNewGroupChatPage.clickOnDownloadIcon();
			facultyInNewGroupChatPage.clickOnEnablePermissionsAcceptButton();
			facultyInNewGroupChatPage.clickOnStaggingClassplusAllowButton();
			facultyInNewGroupChatPage.clickOnDocumentFile();

			Assert.assertTrue(facultyInNewGroupChatPage.isDisplayedHeaderName());

		} catch (Exception e) {
			logger.error("Error occured while testing View Document File By Student", e);
		}

		logger.info("Ending of testViewDocumentFileByFaculty2 method");
	}

	@Test(priority = 12, description = "Verify Faculty2 can able to send Document in Chat Page",groups="sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty2 can able to send Document in Chat Page.")
	@Story(" Verify Attach Document File By Faculty2.")
	public void testAttachDocumentFileByFaculty2() {
		logger.info("Starting of testAttachDocumentFileByFaculty2 method");

		try {
			facultyInNewGroupChatPage.clickOnAttachment();
			facultyInNewGroupChatPage.clickOnDocument();
			facultyInNewGroupChatPage.clickOnEnablePermissionsAcceptButton();
			facultyInNewGroupChatPage.clickOnStaggingClassplusAllowButton();
			facultyInNewGroupChatPage.clickOnStaggingClassplusAllowButton();
			facultyInNewGroupChatPage.setDocument();

			Assert.assertEquals(this.facultyInNewGroupChatPage.getTxtUploadedDoc(),
					expectedAssertionsProp.getProperty(Constants.UPLOADED_FILENAME));

		} catch (Exception e) {
			logger.error("Error occured while testing Attach Document File By Faculty2", e);
		}

		logger.info("Ending of testAttachDocumentFileByFaculty2 method");
	}

	//@Test(priority = 13, description = "Verify Faculty1 can able to view Document in Chat Page",groups="sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Faculty1 can able to view Document in Chat Page.")
	@Story(" Verify Viewing the  Document File By Faculty1.")
	public void testViewDocumentFileByFaculty1() {
		logger.info("Starting of testViewDocumentFileByFaculty1 method");

		try {
			Assert.assertTrue(facultyNewGroupChatPage.isDisplayedDownloadButton());

			facultyNewGroupChatPage.clickOnDownloadIcon();
			facultyNewGroupChatPage.clickOnEnablePermissionsAcceptButton();
			facultyNewGroupChatPage.clickOnStaggingClassplusAllowButton();
			facultyNewGroupChatPage.clickOnDocumentFile();

			Assert.assertTrue(facultyNewGroupChatPage.isDisplayedHeaderName());

		} catch (Exception e) {
			logger.error("Error occured while testing View Document File By Faculty1", e);
		}

		logger.info("Ending of testViewDocumentFileByFaculty1 method");
	}

	//@Test(priority = 14, description = "Verify Faculty1 can able to send Image in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty1 can able to send Image in Chat Page.")
	@Story(" Verify Attach Image File By Faculty1.")
	public void testAttachImageFileByFaculty1() {
		logger.info("Starting of testAttachImageFileByFaculty1 method");

		try {
			facultyNewGroupChatPage.clickOnAttachment();
			facultyNewGroupChatPage.clickOnImage();
			facultyNewGroupChatPage.setImage();

		} catch (Exception e) {
			logger.error("Error occured while testing Attach Image File By Faculty1 ", e);
		}

		logger.info("Ending of testAttachImageFileByFaculty1 method");
	}
/*
	// @Test(priority = 13, description = "Verify Faculty2 can able to view Image in
	// Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Faculty2 can able to view Image in Chat Page.")
	@Story(" Verify Viewing the Image File By Faculty2.")
	public void testViewImageFileByFaculty2() {
		logger.info("Starting of testViewImageFileByFaculty2 method");

		try {
			facultyInNewGroupChatPage.clickOnViewImageFile();
			facultyInNewGroupChatPage.clickOnClearConversation();

		} catch (Exception e) {
			logger.error("Error occured while testing View Image File By Faculty2", e);
		}

		logger.info("Ending of testViewImageFileByFaculty2 method");
	}

	@Test(priority = 14, description = "Verify Faculty2 can able to send Image File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty2 can able to send Image File in Chat Page.")
	@Story(" Verify Attach Image File By Faculty2.")
	public void testAttachImageFileByFaculty2() {
		logger.info("Starting of testAttachImageFileByFaculty2 method");

		try {
			facultyInNewGroupChatPage.clickOnAttachment();
			facultyInNewGroupChatPage.clickOnImage();
			facultyInNewGroupChatPage.setImage();

		} catch (Exception e) {
			logger.error("Error occured while testing Attach Image File By Faculty2 ", e);
		}

		logger.info("Ending of testAttachImageFileByFaculty2 method");
	}

	// @Test(priority = 15, description = "Verify Faculty1 can able to view Image in
	// Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Faculty1 can able to view Image in Chat Page.")
	@Story(" Verify Viewing the Image File By Faculty1.")
	public void testViewImageFileByFaculty1() {
		logger.info("Starting of testViewImageFileByFaculty1 method");

		try {
			facultyNewGroupChatPage.clickOnViewImageFile();
			facultyNewGroupChatPage.clickOnClearConversation();
		} catch (Exception e) {
			logger.error("Error occured while testing View Image File By Faculty1", e);
		}

		logger.info("Ending of testViewImageFileByFaculty1 method");
	}

	@Test(priority = 16, description = "Verify Faculty1 can able to send Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty1 can able to send Audio File in Chat Page")
	@Story(" Verify Attach Audio File By Faculty1.")
	public void testAttachAudioFileByFaculty1() {
		logger.info("Starting of testAttachAudioFileByFaculty1 method");

		try {
			facultyNewGroupChatPage.clickOnAudioRecordButton();
			facultyNewGroupChatPage.clickOnEnablePermissionsAcceptButton();
			facultyNewGroupChatPage.clickOnWhileUsingThisAppButton();
			facultyNewGroupChatPage.clickOnTapAndHoldButton();

			String audioRecordingTxt = facultyNewGroupChatPage.getToastMessage();
			Assert.assertEquals(audioRecordingTxt, expectedAssertionsProp.getProperty("toast.message.audio.recording"));

			facultyNewGroupChatPage.clickOnBackIcon();

		} catch (Exception e) {
			logger.error("Error occured while testing Attach Audio File By Faculty1 ", e);
		}

		logger.info("Ending of testAttachAudioFileByFaculty1 method");
	}

	// @Test(priority = 17, description = "Verify Faculty2 can able to view Audio
	// File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Faculty2 can able to view Audio File in Chat Page.")
	@Story(" Verify Viewing the Audio File By Faculty2.")
	public void testViewAudioFileByFaculty1() {
		logger.info("Starting of testViewAudioFileByStudent method");

		try {
			facultyInNewGroupChatPage.clickOnViewAudioFile();
			facultyInNewGroupChatPage.clickOnClearConversation();

		} catch (Exception e) {
			logger.error("Error occured while testing View Audio File By Faculty2 ", e);
		}

		logger.info("Ending of testViewAudioFileByStudent method");
	}

	@Test(priority = 18, description = "Verify Faculty2 can able to send Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty2 can able to send Audio File in Chat Pagee.")
	@Story(" Verify Attach Audio File By Faculty2.")
	public void testAttachAudioFileByFaculty2() {
		logger.info("Starting of testAttachAudioFileByFaculty2 method");

		try {
			facultyInNewGroupChatPage.clickOnAudioRecordButton();
			facultyInNewGroupChatPage.clickOnEnablePermissionsAcceptButton();
			facultyInNewGroupChatPage.clickOnStaggingClassplusAllowButton();
			facultyInNewGroupChatPage.clickOnTapAndHoldButton();

			String audioRecordingTxt = facultyNewGroupChatPage.getToastMessage();
			Assert.assertEquals(audioRecordingTxt, expectedAssertionsProp.getProperty("toast.message.audio.recording"));

			facultyInNewGroupChatPage.clickOnBackIcon();

		} catch (Exception e) {
			logger.error("Error occured while testing Attach AudioFile By Faculty2", e);
		}

		logger.info("Ending of testAttachAudioFileByFaculty2 method");
	}

	// @Test(priority = 19, description = "Verify Faculty2 can able to view Audio
	// File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Faculty2 can able to view Audio File in Chat Page.")
	@Story(" Verify Viewing the Document File By Faculty2.")
	public void testViewAudioFileByFaculty2() {
		logger.info("Starting of testViewAudioFileByFaculty2 method");

		try {
			facultyNewGroupChatPage.clickOnViewAudioFile();
			facultyNewGroupChatPage.clickOnClearConversation();
			facultyNewGroupChatPage.clickOnBackIcon();

		} catch (Exception e) {
			logger.error("Error occured while testing View Audio File By Faculty2", e);
		}

		logger.info("Ending of testViewAudioFileByFaculty2 method");
	}

	@Test(priority = 20, description = "Verify Faculty1 can able to Mute Conversation for a New group chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty1 can able to Mute Conversation for a New group chat Page.")
	@Story(" Verify Mute Conversation At Faculty1 End.")
	public void testMuteConversationAtFaculty1End() {
		logger.info("Starting of testMuteConversationAtFaculty1End method");

		try {
			facultyNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
			facultyNewGroupChatPage.clickOnMenuVerticalIcon();
			facultyNewGroupChatPage.clickOnMuteOrUnMuteConversation();

			String muteConversation = facultyNewGroupChatPage.getToastMessage();
			Assert.assertEquals(muteConversation,
					expectedAssertionsProp.getProperty("toast.message.mute.conversation"));

			facultyNewGroupChatPage.clickOnBackIcon();

		} catch (Exception e) {
			logger.error("Error occured while testing Mute Conversation At Faculty1 End", e);
		}

		logger.info("Ending of testMuteConversationAtFaculty1End method");
	}

	@Test(priority = 21, description = "Validating the Mute Conversation by sending message in a group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the Mute Conversation by sending message in a group.")
	@Story(" Verify Validate Mute Conversation.")
	public void testValidateMuteConversation() {
		logger.info("Starting of testValidateMuteConversation method");

		try {
			facultyInNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
			facultyInNewGroupChatPage
					.setWriteSomethingHere(testDataProp.getProperty(Constants.TEST_DATA_FOR_MUTE_CONVERSATION));

			facultyInNewGroupChatPage.clickOnBackIcon();

		} catch (Exception e) {
			logger.error("Error occured while testing  Validate Mute Conversation", e);
		}

		logger.info("Ending of testValidateMuteConversation method");
	}

	@Test(priority = 22, description = "Verify Faculty1 can able to UnMute Conversation for a New group chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty1 can able to UnMute Conversation for a New group chat.")
	@Story(" Verify UnMute Conversation At Faculty1 End.")
	public void testUnMuteConversationAtFaculty1End() {
		logger.info("Starting of testUnMuteConversationAtFaculty1End method");

		try {
			facultyNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
			facultyNewGroupChatPage.clickOnMenuVerticalIcon();
			facultyNewGroupChatPage.clickOnMuteOrUnMuteConversation();

			String unmuteConversation = facultyNewGroupChatPage.getToastMessage();
			Assert.assertEquals(unmuteConversation,
					expectedAssertionsProp.getProperty("toast.message.unmute.conversation"));

			facultyNewGroupChatPage.clickOnBackIcon();

		} catch (Exception e) {
			logger.error("Error occured while testing UnMute Conversation At Faculty1 End", e);
		}

		logger.info("Ending of testUnMuteConversationAtFaculty1End method");
	}

	@Test(priority = 23, description = "Validating the UnMute Conversation by sending message in a group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the UnMute Conversation by sending message in a group.")
	@Story("Validate UnMute Conversation.")
	public void testValidateUnMuteConversation() {
		logger.info("Starting of testValidateUnMuteConversation method");

		try {
			facultyInNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
			facultyInNewGroupChatPage
					.setWriteSomethingHere(testDataProp.getProperty(Constants.TEST_DATA_FOR_UNMUTE_CONVERSATION));
			facultyInNewGroupChatPage.clickOnBackIcon();

		} catch (Exception e) {
			logger.error("Error occured while testing Validate UnMute Conversation", e);
		}

		logger.info("Ending of testValidateUnMuteConversation method");
	}

	@Test(priority = 24, description = "Verify1 Faculty can able to TurnOffReplies to NewGroupChat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty1 can able to TurnOffReplies to NewGroupChat.")
	@Story(" Verify TurnOffReplies.")
	public void testTurnOffReplies() {
		logger.info("Starting of testTurnOffReplies method");

		try {
			facultyNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
			facultyNewGroupChatPage.clickOnMenuVerticalIcon();
			facultyNewGroupChatPage.clickOnTurnOffOnReplies();

			String turnOffReplies = facultyNewGroupChatPage.getToastMessage();
			Assert.assertEquals(turnOffReplies, expectedAssertionsProp.getProperty("toast.message.replies.turnedOff"));

			// Assertion for label Chats in Home Page
			String lblInfo = facultyNewGroupChatPage.getLblInfoText();
			Assert.assertEquals(lblInfo, expectedAssertionsProp.getProperty(Constants.TURN_OFF_REPLIES_TXT));

			facultyNewGroupChatPage.clickOnBackIcon();

		} catch (Exception e) {
			logger.error("Error occured while testing TurnOffReplies", e);
		}

		logger.info("Ending of testTurnOffReplies method");
	}

	@Test(priority = 25, description = "Validating the TurnOffReplies by sending message in a group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the TurnOffReplies by sending message in a group.")
	@Story("Validate TurnOffReplies.")
	public void testValidateTurnOffReplies() {
		logger.info("Starting of testValidateTurnOffReplies method");

		try {
			facultyInNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();

			String lblInfo = facultyInNewGroupChatPage.getLblInfoText();
			Assert.assertEquals(lblInfo, expectedAssertionsProp.getProperty(Constants.VALIDATE_TURN_OFF_REPLIES));

			facultyInNewGroupChatPage.clickOnBackIcon();

		} catch (Exception e) {
			logger.error("Error occured while testing Validate TurnOffReplies", e);
		}

		logger.info("Ending of testValidateTurnOffReplies method");
	}

	@Test(priority = 26, description = "Verify Faculty1 can able to TurnOnReplies to New group chat")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Faculty1 can able to TurnOnReplies to New group chat.")
	@Story(" Verify TurnOnReplies.")
	public void testTurnOnReplies() {
		logger.info("Starting of testTurnOnReplies method");

		try {
			facultyNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
			facultyNewGroupChatPage.clickOnMenuVerticalIcon();
			facultyNewGroupChatPage.clickOnTurnOffOnReplies();

			String turnOnReplies = facultyNewGroupChatPage.getToastMessage();
			Assert.assertEquals(turnOnReplies, expectedAssertionsProp.getProperty("toast.message.replies.turnedOn"));

			facultyNewGroupChatPage.clickOnBackIcon();

		} catch (Exception e) {
			logger.error("Error occured while testing TurnOnReplies", e);
		}

		logger.info("Ending of testTurnOnReplies method");
	}

	@Test(priority = 27, description = "Validating the TurnOffReplies by sending message in a group.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:  Validating the TurnOffReplies by sending message in a group.")
	@Story("Validate TurnOnReplies.")
	public void testValidateTurnOnReplies() {
		logger.info("Starting of testValidateTurnOnReplies method");

		try {
			facultyInNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
			facultyInNewGroupChatPage
					.setWriteSomethingHere(testDataProp.getProperty(Constants.TEST_DATA_FOR_TURNONREPLIES));
			facultyInNewGroupChatPage.clickOnBackIcon();

		} catch (Exception e) {
			logger.error("Error occured while testing Validate TurnOnReplies", e);
		}

		logger.info("Ending of testValidateTurnOnReplies method");
	}
*/
	@Test(priority = 12, description = "Verify Faculty1 can able to view Group Information",groups="sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty1 can able to view Group Information.")
	@Story(" Verify Group Information.")
	public void testGroupInformation() {
		logger.info("Starting of testGroupInformation method");

		try {
			//facultyNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
			facultyNewGroupChatPage.clickOnMenuVerticalIcon();
			facultyNewGroupChatPage.clickOnGroupInformation();

			String groupInformation = facultyNewGroupChatPage.getLblGroupName();
			Assert.assertEquals(groupInformation, expectedAssertionsProp.getProperty(Constants.LABEL_GROUP_NAME));

		} catch (Exception e) {
			logger.error("Error occured while testing Group Information", e);
		}

		logger.info("Ending of testGroupInformation method");
	}

	@Test(priority = 13, description = "Verify Faculty1 can able to edit the group name")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty1 can able to edit the group name.")
	@Story(" Verify Edit GroupName.")
	public void testEditGroupName() {
		logger.info("Starting of testEditGroupName method");

		try {
			facultyNewGroupChatPage
					.clickOnEditGroupName(testDataProp.getProperty(Constants.EDIT_FACULTY_CREATED_GROUP_NAME));

			String updateGroupName = facultyNewGroupChatPage.getToastMessage();
			Assert.assertEquals(updateGroupName, expectedAssertionsProp.getProperty("toast.message.update.group.name"));

		} catch (Exception e) {
			logger.error("Error occured while testing Edit Group Name", e);
		}

		logger.info("Ending of testEditGroupName method");
	}

	@Test(priority = 14, description = "Verify Faculty1 can able to search a participant in group Information")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Faculty1 can able to search a participant in group Information.")
	@Story(" Verify Search Participant in Group Information.")
	public void testSearchParticipantInGroupInformation() {
		logger.info("Starting of testSearchParticipantInGroupInformation method");

		try {
			facultyNewGroupChatPage
					.clickOnSearchParticipant(testDataProp.getProperty(Constants.ADD_FACULTY1_NEW_GROUP_CHAT));

			String searchParticipant = facultyNewGroupChatPage.getLblParticipants();
			Assert.assertEquals(searchParticipant, expectedAssertionsProp.getProperty(Constants.SEARCH_PARTICIPANT));

		} catch (Exception e) {
			logger.error("Error occured while testing Search Participant In Group Information", e);
		}

		logger.info("Ending of testSearchParticipantInGroupInformation method");
	}

/*	@Test(priority = 31, description = "Verify Faculty1 can able to TurnOffReplies for a participant in group Information")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Faculty1 can able to TurnOffReplies for a participant in group Information.")
	@Story(" Verify Individual TurnOffReplies Participant.")
	public void testIndividualTurnOffRepliesParticipant() {
		logger.info("Starting of testIndividualTurnOffRepliesParticipant method");

		try {
			facultyNewGroupChatPage.clickOnIndividualTurnOffOnReplies();

			String individualTurnOffReplies = facultyNewGroupChatPage.getToastMessage();
			Assert.assertEquals(individualTurnOffReplies,
					expectedAssertionsProp.getProperty("toast.message.individual.replies.turnedOff"));

		} catch (Exception e) {
			logger.error("Error occured while testing Individual TurnOffReplies Participant", e);
		}
		logger.info("Ending of testIndividualTurnOffRepliesParticipant method");
	}

	@Test(priority = 32, description = "Validating  Individual TurnOffReplies by sending messages in Group Chat")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Validating  Individual TurnOffReplies by sending messages in Group Chat.")
	@Story(" Validate Individual TurnOffReplies Participant.")
	public void testValidateIndividualTurnOffRepliesParticipant() {
		logger.info("Starting of testValidateIndividualTurnOffRepliesParticipant method");

		try {
			facultyInNewGroupChatPage.clickOnEditedNewGroupChatCreatedByFaculty();

			String lblInfo = facultyInNewGroupChatPage.getLblInfoText();
			Assert.assertEquals(lblInfo, expectedAssertionsProp.getProperty(Constants.VALIDATE_TURN_OFF_REPLIES));

			facultyInNewGroupChatPage.clickOnBackIcon();

		} catch (Exception e) {
			logger.error("Error occured while testing Validate Individual TurnOffReplies Participant", e);
		}

		logger.info("Ending of testValidateIndividualTurnOffRepliesParticipant method");
	}

	@Test(priority = 33, description = "Verify Faculty1 can able to TurnOnReplies for a participant in group Information")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty1 can able to TurnOnReplies for a participant in group Information.")
	@Story(" Verify Individual TurnOnReplies Participant.")
	public void testIndividualTurnOnRepliesParticipant() {
		logger.info("Starting of testIndividualTurnOnRepliesParticipant method");

		try {
			facultyNewGroupChatPage.clickOnIndividualTurnOffOnReplies();

			String individualTurnOnReplies = facultyNewGroupChatPage.getToastMessage();
			Assert.assertEquals(individualTurnOnReplies,
					expectedAssertionsProp.getProperty("toast.message.individual.replies.turnedOn"));

			facultyNewGroupChatPage.clickOnBackIconInGroup();

		} catch (Exception e) {
			logger.error("Error occured while testing Individual TurnOnReplies Participant", e);
		}

		logger.info("Ending of testIndividualTurnOnRepliesParticipant method");
	}

	@Test(priority = 34, description = "Validating  Individual TurnOnReplies by sending messages in Group Chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating  Individual TurnOnReplies by sending messages in Group Chat")
	@Story(" Validate Individual TurnOnReplies Participant.")
	public void testValidateIndividualTurnOnRepliesParticipant() {
		logger.info("Starting of testValidateIndividualTurnOnRepliesParticipant method");

		try {
			facultyInNewGroupChatPage.clickOnEditedNewGroupChatCreatedByFaculty();
			facultyInNewGroupChatPage
					.setWriteSomethingHere(testDataProp.getProperty(Constants.TEST_DATA_FOR_TURNONREPLIES));

		} catch (Exception e) {
			logger.error("Error occured while testing Validate Individual TurnOnReplies Participant", e);
		}

		logger.info("Ending of testValidateIndividualTurnOnRepliesParticipant method");
	}
*/
	@Test(priority = 15, description = "Verify Faculty1 can able to Cleat conversation in New group chat",groups="sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty1 can able to Cleat conversation in New group chat")
	@Story(" Verify Clear Conversation.")
	public void testClearConversation() {
		logger.info("Starting of testClearConversation method");

		try {
			super.testClearConversation(facultyNewGroupChatPage);

		} catch (Exception e) {
			logger.error("Error occured while testing Clear Conversation", e);
		}

		logger.info("Ending of testClearConversation method");
	}

	@Test(priority = 16, description = "Verify Faculty1 can able to Delete conversation in New group chat",groups="sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Faculty1 can able to Delete conversation in New group chat")
	@Story(" Verify Delete Group.")
	public void testDeleteGroup() {
		logger.info("Starting of testDeleteGroup method");

		try {
			facultyNewGroupChatPage.clickOnMenuVerticalIcon();
			facultyNewGroupChatPage.clickOnDeleteGroup();

			String deleteGroup = facultyNewGroupChatPage.getToastMessage();
			Assert.assertEquals(deleteGroup, expectedAssertionsProp.getProperty("toast.message.delete.group"));

		} catch (Exception e) {
			logger.error("Error occured while testing Delete Group", e);
		}

		logger.info("Ending of testDeleteGroup method");
	}

	@Test(priority = 17, description = "Verify Faculty2 can able to accept for deleting the conversation in New group chat",groups="sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty2 can able to accept for deleting the conversation in New group chat.")
	@Story(" Verify Delete Conversation At Faculty2 End.")
	public void testDeleteConfirmation() {
		logger.info("Starting of testDeleteConversationAtStudentEnd method");

		try {
			facultyInNewGroupChatPage.clickOnDeleteConfirmation();

		} catch (Exception e) {
			logger.error("Error occured while testing Delete Confirmation", e);
		}

		logger.info("Ending of testDeleteConversationAtStudentEnd method");
	}

	@AfterClass(groups="sanity")
	@Parameters({ "udid1", "udid2" })
	public void quitDriver(String udid1, String udid2) {
		logger.info("Starting of quitDriver method in BiDirectionalNewGroupChatTest");

		try {
			quitMobileDriver(udid1);
			quitMobileDriver(udid2);
		} catch (Exception e) {
			logger.error("Error occured while quitDriver", e);
		}

		logger.info("Starting of quitDriver method in BiDirectionalNewGroupChatTest");
	}
}
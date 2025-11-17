package com.classplusapp.mobile.chat.tests.tutor;

import static com.classplusapp.mobile.chat.util.Constants.*;
import static org.testng.Assert.assertTrue;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.login.ChatLoginPage;
import com.classplusapp.mobile.chat.pages.student.StudentInTutorCreatedNewGroupChatPage;
import com.classplusapp.mobile.chat.pages.tutor.TutorCreatedNewGroupChatPage;
import com.classplusapp.mobile.chat.tests.login.CommonChatConversationTest;
import com.classplusapp.mobile.chat.util.Constants;
import com.classplusapp.vo.MobileConfigurationVO;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Chats New group chat - Tutor End")
@Feature("New group chat")
public class TutorCreatedNewGroupChatTest extends CommonChatConversationTest {
	public static final Logger logger = Logger.getLogger(TutorCreatedNewGroupChatTest.class.getName());

	private ChatLoginPage tutorLoginPage, studentLoginPage = null;
	private TutorCreatedNewGroupChatPage newGroupChatPage = null;
	private StudentInTutorCreatedNewGroupChatPage studentInNewGroupChatPage = null;

	@BeforeClass(groups = "sanity")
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

		this.tutorLoginPage = new ChatLoginPage(this.getMobileDriver(udid1));
		this.tutorLoginPage.loginToClassplusUsingMobileNumber(TUTOR_MOBILE_NUMBER, otp);

		this.initMobileDriver(mobileConfigurationVO2);

		this.studentLoginPage = new ChatLoginPage(this.getMobileDriver(udid2));
		this.studentLoginPage.loginToClassplusUsingMobileNumber(STUDENTONE_MOBILE_NUMBER, otp);

		this.newGroupChatPage = new TutorCreatedNewGroupChatPage(this.getMobileDriver(udid1));
		this.studentInNewGroupChatPage = new StudentInTutorCreatedNewGroupChatPage(this.getMobileDriver(udid2));

		logger.info("Ending of initClass method in NewGroupChatTest");
	}

	@Test(priority = 3, description = "Verify Close Add Pop Up", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Close Add Pop Up")
	@Story(" Verify Close Add Pop Up")
	public void testCloseAddPopUpByTutor() {
		logger.info("Starting of testCloseAddPopUpByTutor method");

		try {
			newGroupChatPage.clickOnCloseButton();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Close Add Pop Up : " + e.getMessage());
			logger.error("Error occured while testing Close Add Pop Up", e);
		}

		logger.info("Ending of testCloseAddPopUpByTutor method");
	}
	
	@Test(priority = 2, description = "Verify New group chat in Quick Actions Card")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify New group chat in Quick Actions Card.")
	@Story("Verify New group chat in Quick Actions Card")
	public void testNewGroupChatInQuickActionCards() {
		logger.info("Starting of testNewGroupChatInQuickActionCards method");

		try {
			//newGroupChatPage.clickOnCloseButton();
			newGroupChatPage.clickOnHomeTab();

			for (int i = 0; i < 2; i++) {
				newGroupChatPage.verticalScroll();
			}

			Assert.assertEquals(newGroupChatPage.getQuickActionsTxt(),
					expectedAssertionsProp.getProperty(QUICK_ACTION_TXT));

			newGroupChatPage.scrollToTheLabelNewGroupChat();

			Assert.assertEquals(newGroupChatPage.getCreateGroupChatTxt(),
					expectedAssertionsProp.getProperty(CREATE_GROUP_CHAT_TXT));

			newGroupChatPage.clickOnCreateGroupChatTxt();

			Assert.assertEquals(newGroupChatPage.getChatsTxt(), expectedAssertionsProp.getProperty(CHATS_LABEL_TXT));
			Assert.assertTrue(newGroupChatPage.isDisplayedMoreOptionsInChatsPage());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing NewGroupChatInQuickActionCards: " + e.getMessage());
			logger.error("Error occured while testing NewGroupChatInQuickActionCards", e);
		}

		logger.info("Ending of testNewGroupChatInQuickActionCards method");
	}

	@Test(priority = 3, description = "Verify New group chat in More Options", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify New group chat in More Options.")
	@Story(" Verify New group chat.")
	public void testNewGroupChat() {
		logger.info("Starting of testNewGroupChat method");

		try {
			newGroupChatPage.clickOnChatsTab();
			newGroupChatPage.clickOnMoreOptionsFAB();
			newGroupChatPage.clickOnNewGroupChat();

			// Assertion for label Chats in Home Page
			String lblAddParticipant = newGroupChatPage.getLblAddParticipantText();
			Assert.assertEquals(lblAddParticipant, expectedAssertionsProp.getProperty(Constants.ADD_PARTICIPANT_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing NewGroupChat : " + e.getMessage());
			logger.error("Error occured while testing NewGroupChat", e);
		}

		logger.info("Ending of testNewGroupChat method");
	}

	@Test(priority = 4, description = "Verify Search Element With Invalid Queries in New group chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Search Element With Invalid Queries in New group chat")
	@Story("Verify Search Element With Invalid Queries in New group chat")
	public void testSearchElementWithInvalidQueries() {
		logger.info("Starting of testSearchElementWithInvalidQueries method");

		try {
			newGroupChatPage
					.clickOnSearchParticipant(testDataProp.getProperty(Constants.SEARCH_QUERY_WITH_BLANK_SPACE));
			newGroupChatPage.clickOnNextButton();

			Assert.assertEquals(newGroupChatPage.getToastMessage(),
					expectedAssertionsProp.getProperty(Constants.SELECT_RECEPIENT_TXT));

			newGroupChatPage
					.clickOnSearchParticipant(testDataProp.getProperty(Constants.SEARCH_QUERY_WITH_INVALID_TXT));

			Assert.assertEquals(this.newGroupChatPage.getItsEmptyOutTxt(),
					expectedAssertionsProp.getProperty(Constants.EMPTY_ERROR_MESSAGE));

			newGroupChatPage.clearQuery();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Element With Invalid Queries : " + e.getMessage());
			logger.error("Error occured while testing Search Element With Invalid Queries", e);
		}

		logger.info("Ending of testSearchElementWithInvalidQuries method");
	}

	@Test(priority = 5, description = "Verify selected list green dot or not if online in Add Participants Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify selected list green dot or not if online in Add Participants Pagee")
	@Story("Verify selected list  green dot or not if online in Add Participants  Page")
	public void testGreenDotInAddParticipantsByTutor() {
		logger.info("Starting of testGreenDotInAddParticipantsByTutor method");

		try {
			Assert.assertFalse(newGroupChatPage.getNoGreenColorDisplayed());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing selected list  green dot or not if online : " + e.getMessage());
			logger.error("Error occured while testing selected list  green dot or not if online ", e);
		}

		logger.info("Ending of testGreenDotInAddParticipantsByTutor method");
	}

	@Test(priority = 6, description = "Verify Add Participants to a New group chat", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Verify Add Participants to a New group chat.")
	@Story(" Verify Add Participants.")
	public void testAddParticipantsWithFilters() {
		logger.info("Starting of testAddParticipantsWithFilters method");

		try {
			newGroupChatPage.clickOnFiltersIcon();
			newGroupChatPage.chkSelectRecipientStudent();
			newGroupChatPage.clickOnApplyButton();
			newGroupChatPage.clickOnSearchParticipant(testDataProp.getProperty(Constants.SEARCH_FOR_STUDENT));
			newGroupChatPage.clickOnStudentParticipant();
			newGroupChatPage.clickOnNextButton();

			// Assertion for label Chats in Home Page
			String lblAddParticipant = newGroupChatPage.getLblNewGroupChatText();
			Assert.assertEquals(lblAddParticipant, expectedAssertionsProp.getProperty(Constants.NEW_GROUP_CHAT_TXT));

			Assert.assertEquals(newGroupChatPage.getParticipantCountTxt(),
					newGroupChatPage.getListOfParticipantsCountTxt());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Participants:" + e.getMessage());
			logger.error("Error occured while testing Add Participants", e);
		}

		logger.info("Ending of testAddParticipantsWithFilters method");
	}

	@Test(priority = 7, description = "Verify Creation of New group chat with blank space")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Creation of New group chat with blank space")
	@Story("Verify Creation of New group chat with blank space")
	public void testCreateNewGroupChatWithBlankSpace() {
		logger.info("Starting of testCreateNewGroupChatWithBlankSpace method");

		try {
			newGroupChatPage.clickOnEnterGroupName(testDataProp.getProperty(Constants.SEARCH_QUERY_WITH_BLANK_SPACE));
			newGroupChatPage.clickOnCreateGroup();

			String groupCreated = newGroupChatPage.getToastMessage();
			Assert.assertEquals(groupCreated, expectedAssertionsProp.getProperty("toast.message.group.name.required"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Create New Group Chat with blank space: " + e.getMessage());
			logger.error("Error occured while testing Create New Group Chat with blank space", e);
		}

		logger.info("Ending of testCreateNewGroupChatWithBlankSpace method");
	}

	@Test(priority = 8, description = "Verify Creation of New group chat by Tutor", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Creation of New group chat by Tutor.")
	@Story(" Verify Crete New group chat.")
	public void testCreateNewGroupChat() {
		logger.info("Starting of testCreateNewGroupChat method");
		try {
			newGroupChatPage.clickOnEnterGroupName(testDataProp.getProperty(Constants.TUTOR_CREATED_GROUP_NAME));
			newGroupChatPage.clickOnCreateGroup();

			String groupCreated = newGroupChatPage.getToastMessage();
			Assert.assertEquals(groupCreated,
					expectedAssertionsProp.getProperty("toast.message.group.created.successfully"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Create New Group Chat:" + e.getMessage());
			logger.error("Error occured while testing Create New Group Chat", e);
		}

		logger.info("Ending of testCreateNewGroupChat method");
	}

	@Test(priority = 9, description = "Verify Report Conversation in New group chat Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Report Conversation in New group chat Page.")
	@Story(" Verify Report Conversation.")
	public void testReportConversation() {
		logger.info("Starting of testReportConversation method");
		try {
			super.testReportConversation(newGroupChatPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Report Conversation: " + e.getMessage());
			logger.error("Error occured while testing Report Conversation", e);
		}

		logger.info("Ending of testReportConversation method");
	}

	@Test(priority = 10, description = "Verify Tutor can able to send messages in New group chat Page", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send messages in New group chat Page.")
	@Story(" Verify Send Message By Tutor.")
	public void testSendMessageByTutor() {
		logger.info("Starting of testSendMessageByTutor method");
		try {
			super.testSendMessage(newGroupChatPage, testDataProp.getProperty(Constants.SEND_TEXT_MESSAGE));
			super.testSendButton(newGroupChatPage);

			super.testValidateSendMessage(newGroupChatPage, expectedAssertionsProp.getProperty(SEND_TEXT_MESSAGE));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message By Tutor: " + e.getMessage());
			logger.error("Error occured while testing Send Message By Tutor", e);
		}

		logger.info("Ending of testSendMessageByTutor method");
	}

	@Test(priority = 11, description = "Verify Student can able to send messages in New group chat Page", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Student can able to send messages in New group chat Page.")
	@Story(" Verify Send Message By Student.")
	public void testSendMessageByStudent() {
		logger.info("Starting of testSendMessageByStudent method");

		try {
			studentInNewGroupChatPage.clickOnChatsTab();
			studentInNewGroupChatPage.clickOnNewGroupChatCreatedByTutor();
			super.testSendMessage(studentInNewGroupChatPage, testDataProp.getProperty(Constants.SEND_TEXT_MESSAGE));
			super.testSendButton(studentInNewGroupChatPage);

			// assertTrue(this.studentInNewGroupChatPage.getTxtSentMessage());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message By Student: " + e.getMessage());
			logger.error("Error occured while testing Send Message By Student", e);
		}

		logger.info("Ending of testSendMessageByStudent method");
	}

	@Test(priority = 12, description = "Verify when Tutor creates group, students are not able to check the group information")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify when Tutor creates group, students are not able to check the group information")
	@Story("Verify when Tutor creates group, students are not able to check the group information")
	public void testStudentCannotViewGroupInformation() {
		logger.info("Starting of testStudentCannotViewGroupInformation method");

		try {
			studentInNewGroupChatPage.clickOnMenuVerticalIcon();

			Assert.assertFalse(studentInNewGroupChatPage.isDisplayedGroupInformations());

			this.studentInNewGroupChatPage.clickOnOutSide();

			Assert.assertTrue(studentInNewGroupChatPage.isDisplayedHeaderName());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Group Information : " + e.getMessage());
			logger.error("Error occured while testing roup Information", e);
		}

		logger.info("Ending of testStudentCannotViewGroupInformation method");
	}

	@Test(priority = 13, description = "Verify that how much time is it taking to send a message in a group")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that how much time is it taking to send a message  in a group")
	@Story("Verify that how much time is it taking to send a message from FacultyOne in a group")
	public void testConversationTimePeriodFromTutorToStudentInGroup() {
		logger.info("Starting of testConversationTimePeriodFromTutorToStudentInGroup method");

		try {
			super.testSendMessage(newGroupChatPage, testDataProp.getProperty(SEND_TEXT_MESSAGE));
			super.testSendButton(newGroupChatPage);
			Long SystemTimeAtTutorEnd = super.getConversationTimePeriod();
			// student end able to open tu

			String[] lastMessageSentTime = newGroupChatPage.getLastMessageSentTimeStampTxt().split("\\s");
			String[] lastMessageRecievedTime = newGroupChatPage.getLastMessageRecievedTimeStampTxt().split("\\s");

			Assert.assertEquals(lastMessageSentTime[0], lastMessageRecievedTime[0]);

			Long SystemTimeAtStudentEnd = super.getConversationTimePeriod();
			Long TimeDifference = (SystemTimeAtTutorEnd - SystemTimeAtStudentEnd);
			logger.debug(TimeDifference);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing how much time is it taking to send a message  in a group\" : "
					+ e.getMessage());
			logger.error(
					"Error occured while testing Verify that how much time is it taking to send a message in a group",
					e);
		}

		logger.info("Ending of testConversationTimePeriodFromTutorToStudentInGroup method");
	}

	@Test(priority = 14, description = "Verify Tutor can able to send Document in Chat Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to send Document in Chat Page.")
	@Story(" Verify Attach Document File By Tutor.")
	public void testAttachDocumentFileByTutor() {
		logger.info("Starting of testAttachDocumentFileByTutor method");

		try {
			newGroupChatPage.clickOnAttachment();
			newGroupChatPage.clickOnDocument();
			newGroupChatPage.clickOnEnablePermissionsAcceptButton();
			newGroupChatPage.clickOnWhileUsingThisAppButton();
			newGroupChatPage.clickOnStaggingClassplusAllowButton();
			newGroupChatPage.setDocument();

			Assert.assertEquals(this.newGroupChatPage.getTxtUploadedDoc(),
					expectedAssertionsProp.getProperty(Constants.UPLOADED_FILENAME));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach Document File By Tutor: " + e.getMessage());
			logger.error("Error occured while testing Attach Document File By Tutor", e);
		}

		logger.info("Ending of testAttachDocumentFileByTutor method");
	}

	@Test(priority = 15, description = "Verify Student can able to view Document in  Chat Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify student can able to view Document in Chat Page.")
	@Story(" Verify Viewing the Document File By Student.")
	public void testViewDocumentFileByStudent() {
		logger.info("Starting of testViewDocumentFileByStudent method");

		try {
			Assert.assertTrue(studentInNewGroupChatPage.isDisplayedDownloadButton());

			studentInNewGroupChatPage.clickOnDownloadIcon();
			studentInNewGroupChatPage.clickOnEnablePermissionsAcceptButton();
			studentInNewGroupChatPage.clickOnStaggingClassplusAllowButton();
			studentInNewGroupChatPage.clickOnDocumentFile();

			Assert.assertTrue(studentInNewGroupChatPage.isDisplayedHeaderName());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message By Tutor: " + e.getMessage());
			logger.error("Error occured while testing View Document File By Student", e);
		}

		logger.info("Ending of testViewDocumentFileByStudent method");
	}

	@Test(priority = 16, description = "Verify Student can able to send Document in Chat Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to send Document in Chat Page.")
	@Story(" Verify Attach Document File By Student.")
	public void testAttachDocumentFileByStudent() {
		logger.info("Starting of testAttachDocumentFileByStudent method");

		try {
			studentInNewGroupChatPage.clickOnAttachment();
			studentInNewGroupChatPage.clickOnDocument();
			studentInNewGroupChatPage.clickOnEnablePermissionsAcceptButton();
			studentInNewGroupChatPage.clickOnWhileUsingThisAppButton();
			studentInNewGroupChatPage.clickOnStaggingClassplusAllowButton();
			studentInNewGroupChatPage.setDocument();

			Assert.assertEquals(this.studentInNewGroupChatPage.getTxtUploadedDoc(),
					expectedAssertionsProp.getProperty(Constants.UPLOADED_FILENAME));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach Document File By Student: " + e.getMessage());
			logger.error("Error occured while testing Attach Document File By Student", e);
		}

		logger.info("Ending of testAttachDocumentFileByStudent method");
	}

	@Test(priority = 17, description = "Verify Tutor can able to view Document in Chat Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to view Document in Chat Page.")
	@Story(" Verify Viewing the  Document File By Tutor.")
	public void testViewDocumentFileByTutor() {
		logger.info("Starting of testViewDocumentFileByTutor method");

		try {
			Assert.assertTrue(newGroupChatPage.isDisplayedDownloadButton());

			newGroupChatPage.clickOnDownloadIcon();
			newGroupChatPage.clickOnEnablePermissionsAcceptButton();
			newGroupChatPage.clickOnStaggingClassplusAllowButton();
			newGroupChatPage.clickOnDocumentFile();

			Assert.assertTrue(newGroupChatPage.isDisplayedHeaderName());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message By Tutor: " + e.getMessage());
			logger.error("Error occured while testing View Document File By Tutor", e);
		}

		logger.info("Ending of testViewDocumentFileByTutor method");
	}

	/*
	 * @Test(priority = 16, description =
	 * "Verify Tutor can able to send Image in Chat Page")
	 * 
	 * @Severity(SeverityLevel.MINOR)
	 * 
	 * @Description("Test Description: Verify Tutor can able to send Image in Chat Page."
	 * )
	 * 
	 * @Story(" Verify Attach Image File By Tutor.") public void
	 * testAttachImageFileByTutor() {
	 * logger.info("Starting of testAttachImageFileByTutor method");
	 * 
	 * try { newGroupChatPage.clickOnAttachment(); newGroupChatPage.clickOnImage();
	 * newGroupChatPage.setImage();
	 * 
	 * assertTrue(this.newGroupChatPage.getTxtUploadedImg());
	 * 
	 * } catch (Exception e) {
	 * Assert.fail("Exception occured while testing Attach Image File By Tutor: " +
	 * e.getMessage());
	 * logger.error("Error occured while testing Attach Image File By Tutor ", e); }
	 * 
	 * logger.info("Ending of testAttachImageFileByTutor method"); }
	 * 
	 * // @Test(priority = 14, description = "Verify student can able to view Image
	 * in // Chat Page")
	 * 
	 * @Severity(SeverityLevel.MINOR)
	 * 
	 * @Description("Test Description:  Verify student can able to view Image in Chat Page."
	 * )
	 * 
	 * @Story(" Verify Viewing the Image File By Student.") public void
	 * testViewImageFileByStudent() {
	 * logger.info("Starting of testViewImageFileByStudent method");
	 * 
	 * try { studentInNewGroupChatPage.clickOnViewImageFile();
	 * studentInNewGroupChatPage.clickOnClearConversation();
	 * 
	 * } catch (Exception e) {
	 * Assert.fail("Exception occured while testing Send Message By Tutor: " +
	 * e.getMessage());
	 * logger.error("Error occured while testing View Image File By Student", e); }
	 * 
	 * logger.info("Ending of testViewImageFileByStudent method"); }
	 * 
	 * @Test(priority = 14, description =
	 * "Verify Student can able to send Image File in Chat Page")
	 * 
	 * @Severity(SeverityLevel.MINOR)
	 * 
	 * @Description("Test Description: Verify Student can able to send Image File in Chat Page."
	 * )
	 * 
	 * @Story(" Verify Attach Image File By Student.") public void
	 * testAttachImageFileByStudent() {
	 * logger.info("Starting of testAttachImageFileByStudent method");
	 * 
	 * try { studentInNewGroupChatPage.clickOnAttachment();
	 * studentInNewGroupChatPage.clickOnImage();
	 * studentInNewGroupChatPage.setImage();
	 * 
	 * assertTrue(this.studentInNewGroupChatPage.getTxtUploadedImg());
	 * 
	 * } catch (Exception e) {
	 * Assert.fail("Exception occured while testing Attach Image File By Student: "
	 * + e.getMessage());
	 * logger.error("Error occured while testing Attach Image File By Student ", e);
	 * }
	 * 
	 * logger.info("Ending of testAttachImageFileByStudent method"); }
	 * 
	 * // @Test(priority = 16, description = "Verify Tutor can able to view Image in
	 * // Chat Page")
	 * 
	 * @Severity(SeverityLevel.MINOR)
	 * 
	 * @Description("Test Description:  Verify Tutor can able to view Image in Chat Page."
	 * )
	 * 
	 * @Story(" Verify Viewing the Image File By Tutor.") public void
	 * testViewImageFileByTutor() {
	 * logger.info("Starting of testViewImageFileByTutor method");
	 * 
	 * try { newGroupChatPage.clickOnViewImageFile();
	 * newGroupChatPage.clickOnClearConversation();
	 * 
	 * } catch (Exception e) {
	 * Assert.fail("Exception occured while testing Send Message By Tutor: " +
	 * e.getMessage());
	 * logger.error("Error occured while testing View Image File By Tutor", e); }
	 * 
	 * logger.info("Ending of testViewImageFileByTutor method"); }
	 * 
	 * @Test(priority = 15, description =
	 * "Verify Tutor can able to send Audio File in Chat Page")
	 * 
	 * @Severity(SeverityLevel.MINOR)
	 * 
	 * @Description("Test Description: Verify Tutor can able to send Audio File in Chat Page"
	 * )
	 * 
	 * @Story(" Verify Attach Audio File By Tutor.") public void
	 * testAttachAudioFileByTutor() {
	 * logger.info("Starting of testAttachAudioFileByTutor method");
	 * 
	 * try { newGroupChatPage.clickOnAudioRecordButton();
	 * newGroupChatPage.clickOnEnablePermissionsAcceptButton();
	 * newGroupChatPage.clickOnWhileUsingThisAppButton();
	 * newGroupChatPage.clickOnTapAndHoldButton();
	 * 
	 * String tapAndHold = newGroupChatPage.getToastMessage();
	 * Assert.assertEquals(tapAndHold,
	 * expectedAssertionsProp.getProperty("toast.message.audio.recording"));
	 * 
	 * } catch (Exception e) {
	 * Assert.fail("Exception occured while testing Attach Audio File By Tutor: " +
	 * e.getMessage());
	 * logger.error("Error occured while testing Attach Audio File By Tutor", e); }
	 * 
	 * logger.info("Ending of testAttachAudioFileByTutor method"); }
	 * 
	 * // @Test(priority = 18, description = "Verify Student can able to view Audio
	 * // File in Chat Page")
	 * 
	 * @Severity(SeverityLevel.MINOR)
	 * 
	 * @Description("Test Description:  Verify Tutor can able to view Audio File in Chat Page."
	 * )
	 * 
	 * @Story(" Verify Viewing the Audio File By Student.") public void
	 * testViewAudioFileByStudent() {
	 * logger.info("Starting of testViewAudioFileByStudent method");
	 * 
	 * try { studentInNewGroupChatPage.clickOnViewAudioFile();
	 * studentInNewGroupChatPage.clickOnClearConversation();
	 * 
	 * } catch (Exception e) {
	 * Assert.fail("Exception occured while testing Send Message By Tutor: " +
	 * e.getMessage());
	 * logger.error("Error occured while testing View Audio File By Student ", e); }
	 * 
	 * logger.info("Ending of testViewAudioFileByStudent method"); }
	 * 
	 * @Test(priority = 16, description =
	 * "Verify Student can able to send Audio File in Chat Page")
	 * 
	 * @Severity(SeverityLevel.MINOR)
	 * 
	 * @Description("Test Description: Verify Student can able to send Audio File in Chat Pagee."
	 * )
	 * 
	 * @Story(" Verify Attach Audio File By Student.") public void
	 * testAttachAudioFileByStudent() {
	 * logger.info("Starting of testAttachAudioFileByStudent method");
	 * 
	 * try { studentInNewGroupChatPage.clickOnAudioRecordButton();
	 * studentInNewGroupChatPage.clickOnEnablePermissionsAcceptButton();
	 * studentInNewGroupChatPage.clickOnWhileUsingThisAppButton();
	 * studentInNewGroupChatPage.clickOnTapAndHoldButton();
	 * 
	 * String tapAndHold = studentInNewGroupChatPage.getToastMessage();
	 * Assert.assertEquals(tapAndHold,
	 * expectedAssertionsProp.getProperty("toast.message.audio.recording"));
	 * 
	 * studentInNewGroupChatPage.clickOnBtnBack();
	 * 
	 * } catch (Exception e) {
	 * Assert.fail("Exception occured while testing Attach AudioFile By Student: " +
	 * e.getMessage());
	 * logger.error("Error occured while testing Attach AudioFile By Student", e); }
	 * 
	 * logger.info("Ending of testAttachAudioFileByStudent method"); }
	 * 
	 * // @Test(priority = 20, description = "Verify Tutor can able to view Audio
	 * File // in Chat Page")
	 * 
	 * @Severity(SeverityLevel.MINOR)
	 * 
	 * @Description("Test Description:  Verify Tutor can able to view Audio File in Chat Page."
	 * )
	 * 
	 * @Story(" Verify Viewing the Document File By Tutor.") public void
	 * testViewAudioFileByTutor() {
	 * logger.info("Starting of testViewAudioFileByTutor method");
	 * 
	 * try { newGroupChatPage.clickOnViewAudioFile();
	 * newGroupChatPage.clickOnClearConversation();
	 * newGroupChatPage.clickOnBtnBack();
	 * 
	 * } catch (Exception e) {
	 * Assert.fail("Exception occured while testing Send Message By Tutor: " +
	 * e.getMessage());
	 * logger.error("Error occured while testing View Audio File By Tutor", e); }
	 * 
	 * logger.info("Ending of testViewAudioFileByTutor method"); }
	 */
	@Test(priority = 18, description = "Verify Tutor can able to Mute or Unmute Conversation for a New group chat Page", invocationCount = 2, groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Mute or Unmute Conversation for a New group chat Page.")
	@Story(" Verify Mute Conversation At TutorEnd.")
	public void testMuteOrUnmuteConversationAtTutorEnd() {
		logger.info("Starting of testMuteOrUnmuteConversationAtTutorEnd method");

		try {
			// newGroupChatPage.clickOnNewGroupChatCreatedByTutor();
			newGroupChatPage.clickOnMenuVerticalIcon();
			super.testMuteAndUnmuteConversation(newGroupChatPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute or Unmute Conversation At Tutor End: " + e.getMessage());
			logger.error("Error occured while testing Mute or Unmute Conversation At Tutor End", e);
		}

		logger.info("Ending of testMuteOrUnmuteConversationAtTutorEnd method");
	}

	@Test(priority = 19, description = "Verify Tutor can able to TurnOnOffReplies to New group chat")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to TurnOnOffReplies to New group chat.")
	@Story(" Verify TurnOnOffReplies.")
	public void testTurnOnOffReplies() {
		logger.info("Starting of testTurnOnOffReplies method");

		try {
			// newGroupChatPage.clickOnNewGroupChatCreatedByTutor();
			newGroupChatPage.clickOnMenuVerticalIcon();
			super.testTurnOnOffReplies(newGroupChatPage, studentInNewGroupChatPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing TurnOnOffReplies: " + e.getMessage());
			logger.error("Error occured while testing TurnOnOffReplies", e);
		}

		logger.info("Ending of testTurnOnOffReplies method");
	}

	@Test(priority = 20, description = "Verify Tutor can able to view Group Information")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to view Group Information.")
	@Story(" Verify Group Information.")
	public void testGroupInformation() {
		logger.info("Starting of testGroupInformation method");

		try {
			// newGroupChatPage.clickOnNewGroupChatCreatedByTutor();
			newGroupChatPage.clickOnMenuVerticalIcon();
			newGroupChatPage.clickOnGroupInformation();

			String groupInformation = newGroupChatPage.getLblGroupName();
			Assert.assertEquals(groupInformation, expectedAssertionsProp.getProperty(Constants.LABEL_GROUP_NAME));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Group Information: " + e.getMessage());
			logger.error("Error occured while testing Group Information", e);
		}

		logger.info("Ending of testGroupInformation method");
	}

	@Test(priority = 21, description = "Verify Tutor can able to edit the group name")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to edit the group name.")
	@Story(" Verify Edit GroupName.")
	public void testEditGroupName() {
		logger.info("Starting of testEditGroupName method");

		try {
			newGroupChatPage.clickOnEditGroupName(testDataProp.getProperty(Constants.EDIT_TUTOR_CREATED_GROUP_NAME));

			String updateGroupName = newGroupChatPage.getToastMessage();
			Assert.assertEquals(updateGroupName, expectedAssertionsProp.getProperty("toast.message.update.group.name"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Edit Group Name: " + e.getMessage());
			logger.error("Error occured while testing Edit Group Name", e);
		}

		logger.info("Ending of testEditGroupName method");
	}

	@Test(priority = 22, description = "Verify Search Element With Invalid Queries im Group Information")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Search Element With Invalid Queries in Group Information")
	@Story("Verify Search Element With Invalid Queries in Group Information")
	public void testSearchElementWithInvalidQueriesInGroupInformation() {
		logger.info("arting of testSearchElementWithInvalidQuries method");

		try {
			// searchQuery with Empty space
			newGroupChatPage
					.clickOnSearchParticipant(testDataProp.getProperty(Constants.SEARCH_QUERY_WITH_BLANK_SPACE));

			// Assertion for blank space

			// searchQuery with Invalid Text
			newGroupChatPage
					.clickOnSearchParticipant(testDataProp.getProperty(Constants.SEARCH_QUERY_WITH_INVALID_TXT));

			// Assertion for Invalid Text
			assertTrue(this.newGroupChatPage.getNoParticipantToShowTxt());

			// searchQuery with emojis
			newGroupChatPage.clearQuery();
			newGroupChatPage.clickOnSearchParticipant(testDataProp.getProperty("searchQuery.with.emojis"));

			// Assertion for Invalid Text as emojis
			assertTrue(this.newGroupChatPage.getNoParticipantToShowTxt());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Element With Invalid Queries : " + e.getMessage());
			logger.error("Error occured while testing Search Element With Invalid Queries", e);
		}

		logger.info("Ending of testSearchElementWithInvalidQuries method");
	}

	@Test(priority = 23, description = "Verify Tutor can able to search a participant in group Information")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to search a participant in group Information.")
	@Story(" Verify Search Participant in Group Information.")
	public void testSearchParticipantInGroupInformation() {
		logger.info("Starting of testSearchParticipantInGroupInformation method");

		try {
			newGroupChatPage.clickOnSearchParticipant(
					testDataProp.getProperty(Constants.SEARCH_FOR_STUDENT_PARTICIPANT_FOR_TURN_ON_OR_OFF_REPLIES));

			String searchParticipant = newGroupChatPage.getLblParticipants();
			Assert.assertEquals(searchParticipant, expectedAssertionsProp.getProperty(Constants.SEARCH_PARTICIPANT));

			newGroupChatPage.clickOnStudentParticipant();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Participant In Group Information: " + e.getMessage());
			logger.error("Error occured while testing Search Participant In Group Information", e);
		}

		logger.info("Ending of testSearchParticipantInGroupInformation method");
	}

	@Test(priority = 24, description = "Verify Tutor can able to TurnOffReplies for a participant in group Information")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Tutor can able to TurnOffReplies for a participant in group Information.")
	@Story(" Verify Individual TurnOffReplies Participant.")
	public void testIndividualTurnOffRepliesParticipant() {
		logger.info("Starting of testIndividualTurnOffRepliesParticipant method");

		try {
			newGroupChatPage.clickOnIndividualTurnOffOnReplies();

			String individualTurnOffReplies = newGroupChatPage.getToastMessage();
			Assert.assertEquals(individualTurnOffReplies,
					expectedAssertionsProp.getProperty("toast.message.individual.replies.turnedOff"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Individual TurnOffReplies Participant: " + e.getMessage());
			logger.error("Error occured while testing Individual TurnOffReplies Participant", e);
		}

		logger.info("Ending of testIndividualTurnOffRepliesParticipant method");
	}

	@Test(priority = 25, description = "Validating  Individual TurnOffReplies by sending messages in Group Chat")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Validating  Individual TurnOffReplies by sending messages in Group Chat.")
	@Story(" Validate Individual TurnOffReplies Participant.")
	public void testValidateIndividualTurnOffRepliesParticipant() {
		logger.info("Starting of testValidateIndividualTurnOffRepliesParticipant method");

		try {
			studentInNewGroupChatPage.clickOnNewGroupChatNameCreatedByTutor();

			String lblInfo = studentInNewGroupChatPage.getLblInfoText();
			Assert.assertEquals(lblInfo, expectedAssertionsProp.getProperty(Constants.VALIDATE_TURN_OFF_REPLIES));

			studentInNewGroupChatPage.clickOnBtnBack();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate Individual TurnOffReplies Participant: "
					+ e.getMessage());
			logger.error("Error occured while testing Validate Individual TurnOffReplies Participant", e);
		}

		logger.info("Ending of testValidateIndividualTurnOffRepliesParticipant method");
	}

	@Test(priority = 26, description = "Verify Tutor can able to TurnOnReplies for a participant in group Information")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to TurnOnReplies for a participant in group Information.")
	@Story(" Verify Individual TurnOnReplies Participant.")
	public void testIndividualTurnOnRepliesParticipant() {
		logger.info("Starting of testIndividualTurnOnRepliesParticipant method");

		try {
			newGroupChatPage.clickOnStudentParticipant();
			newGroupChatPage.clickOnIndividualTurnOffOnReplies();

			String individualTurnOnReplies = newGroupChatPage.getToastMessage();
			Assert.assertEquals(individualTurnOnReplies,
					expectedAssertionsProp.getProperty("toast.message.individual.replies.turnedOn"));

			newGroupChatPage.clickOnBtnBackInGroupInfo();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Individual TurnOnReplies Participant: " + e.getMessage());
			logger.error("Error occured while testing Individual TurnOnReplies Participant", e);
		}

		logger.info("Ending of testIndividualTurnOnRepliesParticipant method");
	}

	@Test(priority = 27, description = "Validating  Individual TurnOnReplies by sending messages in Group Chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating  Individual TurnOnReplies by sending messages in Group Chat.")
	@Story(" Validate Individual TurnOnReplies Participant.")
	public void testValidateIndividualTurnOnRepliesParticipant() {
		logger.info("Starting of testValidateIndividualTurnOnRepliesParticipant method");

		try {
			studentInNewGroupChatPage.clickOnNewGroupChatNameCreatedByTutor();
			studentInNewGroupChatPage
					.setWriteSomethingHere(testDataProp.getProperty(Constants.TEST_DATA_FOR_TURNONREPLIES));

			assertTrue(this.studentInNewGroupChatPage.getTxtTurnOnReplies());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Validate Individual TurnOnReplies Participant: " + e.getMessage());
			logger.error("Error occured while testing Validate Individual TurnOnReplies Participant", e);
		}

		logger.info("Ending of testValidateIndividualTurnOnRepliesParticipant method");
	}

	@Test(priority = 28, description = "Verify Tutor can able to Cleat conversation in New group chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Cleat conversation in New group chat")
	@Story(" Verify Clear Conversation.")
	public void testClearConversation() {
		logger.info("Starting of testClearConversation method");

		try {
			super.testClearConversation(newGroupChatPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Clear Conversation\": " + e.getMessage());
			logger.error("Error occured while testing Clear Conversation", e);
		}

		logger.info("Ending of testClearConversation method");
	}

	@Test(priority = 29, description = "Verify Tutor can able to Delete conversation in New group chat")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to Delete conversation in New group chat")
	@Story(" Verify Delete Group.")
	public void testDeleteGroupByTutor() {
		logger.info("Starting of testDeleteGroupByTutor method");

		try {
			newGroupChatPage.clickOnMenuVerticalIcon();
			newGroupChatPage.clickOnDeleteGroup();

			String deleteGroup = newGroupChatPage.getToastMessage();
			Assert.assertEquals(deleteGroup, expectedAssertionsProp.getProperty("toast.message.delete.conversation"));

			studentInNewGroupChatPage.clickOnDeleteConfirmation();

			// Assertion for label Home Page Title
			String lblHomeTitle = studentInNewGroupChatPage.getLblHomeTitleText();
			Assert.assertEquals(lblHomeTitle, expectedAssertionsProp.getProperty(Constants.HOME_PAGE_TITLE_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Group: " + e.getMessage());
			logger.error("Error occured while testing Delete Group", e);
		}

		logger.info("Ending of testDeleteGroupByTutor method");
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

		logger.info("Ending of quitDriver method in BiDirectionalNewGroupChatTest");
	}
}
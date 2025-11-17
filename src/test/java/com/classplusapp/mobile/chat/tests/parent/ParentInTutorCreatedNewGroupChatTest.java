package com.classplusapp.mobile.chat.tests.parent;

import static com.classplusapp.mobile.chat.util.Constants.*;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.login.ChatLoginPage;
import com.classplusapp.mobile.chat.pages.parent.ParentInTutorCreatedNewGroupChatPage;
import com.classplusapp.mobile.chat.pages.tutor.TutorCreatedNewGroupChatPage;
import com.classplusapp.mobile.chat.tests.login.CommonChatConversationTest;
import com.classplusapp.vo.MobileConfigurationVO;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Parent in Tutor Created New group chat")
@Feature("New group chat")
public class ParentInTutorCreatedNewGroupChatTest extends CommonChatConversationTest {
	private ChatLoginPage tutorLoginPage, parentLoginPage = null;
	private TutorCreatedNewGroupChatPage tutorCreatedNewGroupChatPage = null;
	private ParentInTutorCreatedNewGroupChatPage parentInTutorCreatedNewGroupChatPage = null;

	public static final Logger logger = Logger.getLogger(ParentInTutorCreatedNewGroupChatTest.class.getName());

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

		this.parentLoginPage = new ChatLoginPage(this.getMobileDriver(udid2));
		this.parentLoginPage.loginToClassplusUsingMobileNumber(PARENT_MOBILE_NUBMER, otp);

		this.tutorCreatedNewGroupChatPage = new TutorCreatedNewGroupChatPage(this.getMobileDriver(udid1));
		this.parentInTutorCreatedNewGroupChatPage = new ParentInTutorCreatedNewGroupChatPage(
				this.getMobileDriver(udid2));

		logger.info("Ending of initClass method in NewGroupChatTest");
	}

	@Test(priority = 1, description = "Verify Chats in Home Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Chats in Home Page.")
	@Story(" Verify Chats in Home Page.")
	public void testBottomNavigationChats() {
		logger.info("Starting of testBottomNavigationChats method");

		try {
			tutorCreatedNewGroupChatPage.clickOnCloseButton();

			Assert.assertEquals(tutorCreatedNewGroupChatPage.getLblHomeTitleText(),
					expectedAssertionsProp.getProperty(HOME_PAGE_TITLE_TXT));

			tutorCreatedNewGroupChatPage.clickOnChatsTab();

			Assert.assertEquals(tutorCreatedNewGroupChatPage.getChatsTxt(),
					expectedAssertionsProp.getProperty(CHATS_LABEL_TXT));

			parentInTutorCreatedNewGroupChatPage.clickOnChatsTab();

			Assert.assertEquals(tutorCreatedNewGroupChatPage.getChatsTxt(),
					expectedAssertionsProp.getProperty(CHATS_LABEL_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Bottom Navigation Chats : " + e.getMessage());
			logger.error("Error occured while testing  Bottom Navigation Chats method", e);
		}

		logger.info("Ending of testBottomNavigationChats method");
	}

	@Test(priority = 2, description = "Verify New group chat in More Options", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify New group chat in More Options.")
	@Story(" Verify New group chat.")
	public void testNewGroupChat() {
		logger.info("Starting of testNewGroupChat method");

		try {
			tutorCreatedNewGroupChatPage.clickOnMoreOptionsFAB();
			tutorCreatedNewGroupChatPage.clickOnNewGroupChat();

			Assert.assertEquals(tutorCreatedNewGroupChatPage.getLblAddParticipantText(),
					expectedAssertionsProp.getProperty(ADD_PARTICIPANT_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing NewGroupChat in more options : " + e.getMessage());
			logger.error("Error occured while testing NewGroupChat in more options", e);
		}

		logger.info("Ending of testNewGroupChat method");
	}

	@Test(priority = 4, description = "Verify Add Participants to a New group chat", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Verify Add Participants to a New group chat.")
	@Story("Verify Add Participants.")
	public void testAddParentParticipantByTutor() {
		logger.info("Starting of testAddParentParticipantByTutor method");

		try {
			tutorCreatedNewGroupChatPage.clickOnFiltersIcon();

			tutorCreatedNewGroupChatPage.chkSelectParentRecipient();
			tutorCreatedNewGroupChatPage.clickOnApplyButton();
			tutorCreatedNewGroupChatPage
					.clickOnAddParticipantParentCheckBox(testDataProp.getProperty(SEARCH_FOR_PARENT));
			tutorCreatedNewGroupChatPage.clickOnNextButton();

			Assert.assertEquals(tutorCreatedNewGroupChatPage.getLblNewGroupChatText(),
					expectedAssertionsProp.getProperty(NEW_GROUP_CHAT_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Parent Participant By Tutor : " + e.getMessage());
			logger.error("Error occured while testing Add Parent Participant By Tutor", e);
		}

		logger.info("Ending of testAddParentParticipantByTutor method");
	}

	@Test(priority = 5, description = "Verify Creation of New group chat by Tutor", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Creation of New group chat by Tutor.")
	@Story(" Verify Crete New group chat.")
	public void testCreateNewGroupChat() {
		logger.info("Starting of testCreateNewGroupChat method");
		try {
			tutorCreatedNewGroupChatPage.clickOnEnterGroupName(testDataProp.getProperty(TUTOR_CREATED_GROUP_NAME));
			tutorCreatedNewGroupChatPage.clickOnCreateGroup();

			Assert.assertEquals(tutorCreatedNewGroupChatPage.getToastMessage(),
					expectedAssertionsProp.getProperty(GROUP_CREATED_SUCCESSFULLY_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Create New Group Chat : " + e.getMessage());
			logger.error("Error occured while testing Create New Group Chat", e);
		}

		logger.info("Ending of testCreateNewGroupChat method");
	}

	@Test(priority = 6, description = "Verify Tutor can able to send messages in New group chat Page", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send messages in New group chat Page.")
	@Story(" Verify Send Message By Tutor.")
	public void testSendMessageByTutor() {
		logger.info("Starting of testSendMessageByTutor method");
		try {
			super.testSendMessage(tutorCreatedNewGroupChatPage, SEND_TEXT_MESSAGE);
			super.testSendButton(tutorCreatedNewGroupChatPage);

			super.testValidateSendMessage(tutorCreatedNewGroupChatPage, SEND_TEXT_MESSAGE);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message By Tutor : " + e.getMessage());
			logger.error("Error occured while testing Send Message By Tutor", e);
		}

		logger.info("Ending of testSendMessageByTutor method");
	}

	@Test(priority = 7, description = "Verify Parent can able to send messages in New group chat Page", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Parent can able to send messages in New group chat Page.")
	@Story(" Verify Send Message By Parent.")
	public void testSendMessageByParent() {
		logger.info("Starting of testSendMessageByParent method");

		try {
			parentInTutorCreatedNewGroupChatPage.clickOnNewGroupChatCreatedByTutor();
			super.testSendMessage(parentInTutorCreatedNewGroupChatPage, SEND_TEXT_MESSAGE);
			super.testSendButton(parentInTutorCreatedNewGroupChatPage);

			super.testValidateSendMessage(parentInTutorCreatedNewGroupChatPage, SEND_TEXT_MESSAGE);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message By Parent : " + e.getMessage());
			logger.error("Error occured while testing Send Message By Parent", e);
		}

		logger.info("Ending of testSendMessageByParent method");
	}

	@Test(priority = 8, description = "Verify Parent can able to view Document in  Chat Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Parent can able to view Document in Chat Page.")
	@Story(" Verify Viewing the Document File By Parent.")
	public void testViewDocumentFileByParent() {
		logger.info("Starting of testViewDocumentFileByParent method");

		try {
			tutorCreatedNewGroupChatPage.clickOnAttachment();
			tutorCreatedNewGroupChatPage.clickOnDocument();
			super.testEnablePermission(parentInTutorCreatedNewGroupChatPage);
			tutorCreatedNewGroupChatPage.setDocument();

			Assert.assertEquals(this.tutorCreatedNewGroupChatPage.getTxtUploadedDoc(),
					expectedAssertionsProp.getProperty(UPLOADED_FILENAME));

			Assert.assertTrue(tutorCreatedNewGroupChatPage.isDisplayedDownloadButton());

			tutorCreatedNewGroupChatPage.clickOnDownloadIcon();
			tutorCreatedNewGroupChatPage.clickOnDocumentFile();

			Assert.assertTrue(tutorCreatedNewGroupChatPage.isDisplayedHeaderName());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing View Document File By Parent: " + e.getMessage());
			logger.error("Error occured while testing View Document File By Parent", e);
		}

		logger.info("Ending of testViewDocumentFileByParent method");
	}

	@Test(priority = 9, description = "Verify that multiple users can do chat or discussion in their group and every chat should be visible to every member of the group.", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that multiple users can do chat or discussion in their group and every chat should be visible to every member of the group.")
	@Story("Verify that multiple users can do chat or discussion in their group and every chat should be visible to every member of the group.")
	public void testMultipleUsersConversation() {
		logger.info("Starting of testMultipleUsersConversation method");

		try {
			super.testSendMessage(parentInTutorCreatedNewGroupChatPage, testDataProp.getProperty(SEND_TEXT_MESSAGE));
			super.testSendButton(parentInTutorCreatedNewGroupChatPage);

			Assert.assertEquals(parentInTutorCreatedNewGroupChatPage.getTxtSentMessage(),
					testDataProp.getProperty(SEND_TEXT_MESSAGE));

			// newGroupChatPage.clickOnChatsTab();
			// facultyInNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();

			super.testSendMessage(tutorCreatedNewGroupChatPage, testDataProp.getProperty(SEND_TEXT_MESSAGE));
			super.testSendButton(tutorCreatedNewGroupChatPage);

			Assert.assertEquals(tutorCreatedNewGroupChatPage.getTxtSentMessage(),
					testDataProp.getProperty(SEND_TEXT_MESSAGE));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Multiple Users Conversation\" : " + e.getMessage());
			logger.error("Error occured while testing Multiple Users Conversation", e);
		}

		logger.info("Ending of testMultipleUsersConversation method");
	}

	@Test(priority = 10, description = "Verify that how much time is it taking to send a message from Tutor to Parent in Group ")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that how much time is it taking to send a message from Tutor to Parent in Group")
	@Story("Verify that how much time is it taking to send a message from Tutor to Parent")
	public void testConversationTimePeriodForTutorToParentInGroup() {
		logger.info("Starting of testConversationTimePeriodForTutorToParentInGroup method");

		try {
			super.testSendMessage(tutorCreatedNewGroupChatPage, testDataProp.getProperty(SEND_TEXT_MESSAGE));
			super.testSendButton(tutorCreatedNewGroupChatPage);
			Long SystemTimeAtTutorEnd = super.getConversationTimePeriod();
			// student end able to open tu
			// super.testChatsTab(parentConversationPage);
			// parentConversationPage.clickOnSpecificTutorMessageCard();

			String[] lastMessageSentTime = tutorCreatedNewGroupChatPage.getLastMessageSentTimeStampTxt().split("\\s");
			String[] lastMessageRecievedTime = parentInTutorCreatedNewGroupChatPage.getLastMessageRecievedTimeStampTxt()
					.split("\\s");

			Assert.assertEquals(lastMessageSentTime[0], lastMessageRecievedTime[0]);

			Long SystemTimeAtParentEnd = super.getConversationTimePeriod();
			Long TimeDifference = (SystemTimeAtTutorEnd - SystemTimeAtParentEnd);
			logger.debug(TimeDifference);// use info

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing how much time is it taking to send a message from Tutor to Parent in Group: "
							+ e.getMessage());
			logger.error(
					"Error occured while testing Verify that how much time is it taking to send a message from Tutor to Parent in Group",
					e);
		}

		logger.info("Ending of testConversationTimePeriodForTutorToParentInGroup method");
	}

	@Test(priority = 11, description = "Verify that Parents are able to see current chat/discussion in the group.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that Parents are able to see current chat/discussion in the group.")
	@Story("Verify that Parents are able to see current chat/discussion in the group.")
	public void testCurrentChatDiscussionByFaculty(String udid1, String otp, String deviceName1, String platformName1,
			String platformVersion1) {
		logger.info("Starting of testCurrentChatDiscussionByFaculty method");

		try {
			super.testSendMessage(tutorCreatedNewGroupChatPage, testDataProp.getProperty(SEND_TEXT_MESSAGE));
			super.testSendButton(tutorCreatedNewGroupChatPage);

			Assert.assertEquals(parentInTutorCreatedNewGroupChatPage.getTxtSentMessage(),
					testDataProp.getProperty(SEND_TEXT_MESSAGE));

			Assert.assertTrue(parentInTutorCreatedNewGroupChatPage.isDisplayedDayTxt());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Parents are able to see current chat/discussion in the group.: "
							+ e.getMessage());
			logger.error("Error occured while testing Parents are able to see current chat/discussion in the group.",
					e);
		}

		logger.info("Ending of testCurrentChatDiscussionByFaculty method");
	}

	@Test(priority = 12, description = "Verify that Parents are able to see chat history of the group or not.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that Parents are able to see chat history of the group or not.")
	@Story("Verify that Parents are able to see chat history of the group or not.")
	public void testHowLongChatSavedAtParentEnd() {
		logger.info("Starting of testHowLongChatSavedAtParentEnd method");

		try {
			super.testHowlongChatSaved(parentInTutorCreatedNewGroupChatPage);
			logger.debug("Last chat was on :" + testHowlongChatSaved(parentInTutorCreatedNewGroupChatPage) + "Done");

			Assert.assertTrue(parentInTutorCreatedNewGroupChatPage.isDisplayedLongChatDay());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing how long a chat saved\" : " + e.getMessage());
			logger.error("Error occured while testing how long a chat saved", e);
		}

		logger.info("Ending of testHowLongChatSavedAtParentEnd method");

	}

	@Test(priority = 13, description = "Verify when Tutor creates group, parent are not able to check the group information")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify when Tutor creates group, parent are not able to check the group information")
	@Story("Verify when Tutor creates group, parent are not able to check the group information")
	public void testParentCannotViewGroupInformation() {
		logger.info("Starting of testParentCannotViewGroupInformation method");

		try {
			parentInTutorCreatedNewGroupChatPage.clickOnMenuVerticalIcon();

			Assert.assertFalse(parentInTutorCreatedNewGroupChatPage.isDisplayedGroupInformations());

			this.parentInTutorCreatedNewGroupChatPage.clickOnOutSide();

			Assert.assertTrue(parentInTutorCreatedNewGroupChatPage.isDisplayedHeaderName());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Cannot View Group Information by Parent : " + e.getMessage());
			logger.error("Error occured while testing Cannot View Group Information by Parent", e);
		}

		logger.info("Ending of testParentCannotViewGroupInformation method");
	}

	@Test(priority = 14, description = "Verify Parent can able to send Document in Tutor Created Group Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Parent can able to send Document in Tutor Created Group Page.")
	@Story(" Verify Attach Document File By Parent in Group Chat.")
	public void testAttachDocumentFileByParent() {
		logger.info("Starting of testAttachDocumentFileByParent method");

		try {
			parentInTutorCreatedNewGroupChatPage.clickOnAttachment();
			parentInTutorCreatedNewGroupChatPage.clickOnDocument();
			super.testEnablePermission(parentInTutorCreatedNewGroupChatPage);
			parentInTutorCreatedNewGroupChatPage.setDocument();

			Assert.assertEquals(this.parentInTutorCreatedNewGroupChatPage.getTxtUploadedDoc(),
					expectedAssertionsProp.getProperty(UPLOADED_FILENAME));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach Document File By Parent: " + e.getMessage());
			logger.error("Error occured while testing Attach Document File By Parent", e);
		}

		logger.info("Ending of testAttachDocumentFileByParent method");
	}

	@Test(priority = 15, description = "Verify Parent can able to copy a message", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Parent can able to copy a message")
	@Story("Verify Copy Message")
	public void testCopyMessageByParent() {
		logger.info("Starting of testCopyMessageByParent method");

		try {
			super.testCopyMessage(parentInTutorCreatedNewGroupChatPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Copy Message: " + e.getMessage());
			logger.error("Error occured while testing Copy Message", e);
		}

		logger.info("Ending of testCopyMessageByParent method");
	}

	@Test(priority = 16, description = "Verify Parent can able to Mute Conversation", invocationCount = 2, groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Parent can able to Mute Conversation")
	@Story("Verify Mute Conversation At Parent End")
	public void testMuteOrUnmuteConversationAtParentEnd() {
		logger.info("Starting of testMuteOrUnmuteConversationAtParentEnd method");

		try {
			parentInTutorCreatedNewGroupChatPage.clickOnMenuVerticalIcon();
			super.testMuteAndUnmuteConversation(parentInTutorCreatedNewGroupChatPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute and Unmute Conversation: " + e.getMessage());
			logger.error("Error occured while testing Mute and Unmute Conversation", e);
		}

		logger.info("Ending of testMuteOrUnmuteConversationAtParentEnd method");
	}

	@Test(priority = 17, description = "Verify Parent can able to Report Conversation", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Parent can able to Report Conversation")
	@Story("Verify Report Conversation Parent End")
	public void testReportConversationParentEnd() {
		logger.info("Starting of testReportConversationParentEnd method");

		try {
			super.testReportConversation(parentInTutorCreatedNewGroupChatPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Report Conversation: " + e.getMessage());
			logger.error("Error occured while testing Report Conversation", e);
		}

		logger.info("Ending of testReportConversationParentEnd method");
	}

	@Test(priority = 18, description = "Verify Parent can able to Clear Conversation", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Parent can able to Clear Conversation")
	@Story("Verify Clear Conversation Parent End")
	public void testClearConversationParentEnd() {
		logger.info("Starting of testClearConversationParentEnd method");

		try {
			super.testClearConversation(parentInTutorCreatedNewGroupChatPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Clear Conversation: " + e.getMessage());
			logger.error("Error occured while testing Clear Conversation", e);
		}

		logger.info("Ending of testClearConversationParentEnd method");
	}

	@AfterClass(groups = "sanity")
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

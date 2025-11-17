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
import com.classplusapp.mobile.chat.pages.student.StudentInBatchChatGroupPage;
import com.classplusapp.mobile.chat.pages.tutor.BatchChatGroupPage;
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

@Epic("Tutor-In-Batch-Chat-Group")
@Feature("Batch-Chat-Group")
public class TutorInBatchChatGroupTest extends CommonChatConversationTest {
	private ChatLoginPage tutorLoginPage, studentLoginPage = null;
	private BatchChatGroupPage batchChatGroup = null;
	private StudentInBatchChatGroupPage studentInBatchChatGroupPage = null;
	public static final Logger logger = Logger.getLogger(TutorInBatchChatGroupTest.class.getName());

	@BeforeClass(groups = "sanity")
	@Parameters({ "otp", "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2",
			"platformName2", "platformVersion2" })
	public void initBiDirectionalBatchChatGroupTestClass(String otp, String deviceName1, String udid1,
			String platformName1, String platformVersion1, String deviceName2, String udid2, String platformName2,
			String platformVersion2) throws Exception {
		logger.info("Starting of initBiDirectionalBatchChatGroupTestClass method in BiDirectionalBatchChatGroupTest ");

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

		this.batchChatGroup = new BatchChatGroupPage(this.getMobileDriver(udid1));
		this.studentInBatchChatGroupPage = new StudentInBatchChatGroupPage(this.getMobileDriver(udid2));

		logger.info("Ending of initBiDirectionalBatchChatGroupTestClass method in BiDirectionalBatchChatGroupTest");
	}

	@Test(priority = 1, description = "Verify Chats Tab in Home Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Chats Tab in Home Page.")
	@Story(" Verify Chats Tab in Home Page.")
	public void testBottomNavigationChats() {
		logger.info("Starting of testBottomNavigationChats method");

		try {
			batchChatGroup.clickOnCloseButton();
			batchChatGroup.clickOnChatsTab();

			// Assertion for label Chats in Home Page
			Assert.assertEquals(batchChatGroup.getChatsTxt(), expectedAssertionsProp.getProperty(Constants.CHATS_LABEL_TXT));

			studentInBatchChatGroupPage.clickOnChatsTab();

			// Assertion for label Chats in Home Page
			Assert.assertEquals( studentInBatchChatGroupPage.getChatsTxt(), expectedAssertionsProp.getProperty(Constants.CHATS_LABEL_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Bottom Navigation Chats" + e.getMessage());
			logger.error("Error occured while testing Bottom Navigation Chats", e);
		}

		logger.info("Ending of testBottomNavigationChats method");
	}

	@Test(priority = 2, description = "Verify Tutor can able to Search for a Batch-Chat-Group in Chat Page", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to Search for a Batch-Chat-Group in Chat Page.")
	@Story("Verify Tutor can able to Search for a Batch-Chat-Group in Chat Page.")
	public void testSearchBatchChatGroup() {
		logger.info("Starting of testSendMessageByTutor method");

		try {
			batchChatGroup.setUserNameInBatchsPage(testDataProp.getProperty(Constants.SEARCH_FOR_BATCH));
			batchChatGroup.clickOnSpecificBatchChatGroup();

			Assert.assertEquals(studentInBatchChatGroupPage.getChatsTxt(), expectedAssertionsProp.getProperty(Constants.CHATS_LABEL_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Batch Name Tutor End " + e.getMessage());
			logger.error("Error occured while testing Search Batch Name Tutor End", e);
		}

		logger.info("Ending of testSendMessageByTutor method");
	}

	@Test(priority = 3, description = "Verify Tutor can able to send messages in Batch Chat Group Page", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send messages in Batch Chat Group Page.")
	@Story(" Verify Send Message By Tutor.")
	public void testSendMessageByTutor() {
		logger.info("Starting of testSendMessageByTutor method");

		try {
			super.testSendMessage(batchChatGroup, testDataProp.getProperty(SEND_TEXT_MESSAGE));
			super.testSendButton(batchChatGroup);

			super.testValidateSendMessage(batchChatGroup,expectedAssertionsProp.getProperty(SEND_TEXT_MESSAGE));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message By Tutor: " + e.getMessage());
			logger.error("Error occured while testing Send Message By Tutor", e);
		}

		logger.info("Ending of testSendMessageByTutor method");
	}

	@Test(priority = 4, description = "Verify Student can able to send messages in Batch Chat Group Page", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Student can able to send messages in Batch Chat Group Page.")
	@Story(" Verify Send Message By Student.")
	public void testSendMessageByStudent() {
		logger.info("Starting of testSendMessageByStudent method");

		try {
			studentInBatchChatGroupPage.setUserNameInBatchsPage(testDataProp.getProperty(Constants.SEARCH_FOR_BATCH));
			studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
			super.testSendMessage(studentInBatchChatGroupPage, testDataProp.getProperty(SEND_TEXT_MESSAGE));
			super.testSendButton(studentInBatchChatGroupPage);

			super.testValidateSendMessage(studentInBatchChatGroupPage,expectedAssertionsProp.getProperty(SEND_TEXT_MESSAGE));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message By Student " + e.getMessage());
			logger.error("Error occured while testing Send Message By Student", e);
		}

		logger.info("Ending of testSendMessageByStudent method");
	}

	@Test(priority = 5, description = "Verify Tutor can able to send Document in Chat Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to send Document in Chat Page.")
	@Story(" Verify Attach Document File By Tutor.")
	public void testAttachDocumentFileByTutor() {
		logger.info("Starting of testAttachDocumentFileByTutor method");

		try {
			batchChatGroup.clickOnAttachment();
			batchChatGroup.clickOnDocument();
			super.testEnablePermission(batchChatGroup);
			batchChatGroup.setDocument();

			Assert.assertEquals(this.batchChatGroup.getTxtUploadedDoc(),
					expectedAssertionsProp.getProperty(Constants.UPLOADED_FILENAME));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach Document File By Tutor: " + e.getMessage());
			logger.error("Error occured while testing Attach Document File By Tutor", e);
		}

		logger.info("Ending of testAttachDocumentFileByTutor method");
	}

	@Test(priority = 6, description = "Verify Tutor can able to view Document in  Chat Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to view Document in Chat Page.")
	@Story(" Verify Viewing the Document File By Tutor.")
	public void testViewDocumentFileByTutor() {
		logger.info("Starting of testViewDocumentFileByTutor method");

		try {
			studentInBatchChatGroupPage.clickOnAttachment();
			studentInBatchChatGroupPage.clickOnDocument();
			super.testEnablePermission(studentInBatchChatGroupPage);
			studentInBatchChatGroupPage.setDocument();

			Assert.assertEquals(this.studentInBatchChatGroupPage.getTxtUploadedDoc(),
					expectedAssertionsProp.getProperty(Constants.UPLOADED_FILENAME));

			Assert.assertTrue(batchChatGroup.isDisplayedDownloadButton());

			batchChatGroup.clickOnDownloadIcon();
			batchChatGroup.clickOnDocumentFile();

			Assert.assertTrue(batchChatGroup.isDisplayedHeaderName());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing View Document File By Tutor: " + e.getMessage());
			logger.error("Error occured while testing View Document File By Tutor", e);
		}

		logger.info("Ending of testViewDocumentFileByTutor method");
	}

	@Test(priority = 7, description = "Verify Select With Single Image", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select With Single Image")
	@Story("Verify Select With Single Image")
	public void testSelectWithSingleImageByTutor() {
		logger.info("Starting of testSelectWithSingleImageByTutor method");

		try {
			super.testSelectAttachment(batchChatGroup);
			// super.testAllowPermission(tutorChatsPage);
			super.testSelectImageFromMedia(batchChatGroup);
			// 20/20 Selected
			// Assertion for Selected Image
			super.testSelectedImageTextIsDisplayed(batchChatGroup,
					expectedAssertionsProp.getProperty(SELECTED_TEXT_FOR_SINGLE_IMAGE));

			super.testUploadImage(batchChatGroup);

			// Asserting for get back to normal chat
			super.testHeaderNameIsDisplayed(batchChatGroup);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select With Single Images : " + e.getMessage());
			logger.error("Error occured while testing Select With Single Images", e);
		}

		logger.info("Ending of testSelectWithSingleImageByTutor method");
	}

	@Test(priority = 8, description = "Verify Tutor can able to view Batch Information", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to view Batch Information.")
	@Story(" Verify Batch Information.")
	public void testViewBatchInformationByTutor() {
		logger.info("Starting of testViewBatchInformationByTutor method");

		try {
			batchChatGroup.clickOnMenuVerticalIcon();
			batchChatGroup.clickOnBatchInformation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Batch Information: " + e.getMessage());
			logger.error("Error occured while testing Batch Information", e);
		}

		logger.info("Ending of testViewBatchInformationByTutor method");
	}

	@Test(priority = 9, description = "Verify Search Element With Invalid Quries im Batch Information")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Search Element With Invalid Queries in Batch Information")
	@Story("Verify Search Element With Invalid Queries in Batch Information")
	public void testSearchElementWithInvalidQuries() {
		logger.info("arting of testSearchElementWithInvalidQuries method");

		try {
			// searchQuery with Empty space
			batchChatGroup.clickOnSearchElementWithInvalidQuery(
					testDataProp.getProperty(Constants.SEARCH_QUERY_WITH_BLANK_SPACE));

			// Assertion for blank space

			// searchQuery with Invalid Text
			batchChatGroup.clickOnSearchElementWithInvalidQuery(
					testDataProp.getProperty(Constants.SEARCH_QUERY_WITH_INVALID_TXT));

			// Assertion for Invalid Text
			assertTrue(this.batchChatGroup.getNoParticipantToShowTxt());

			// searchQuery with emojis
			batchChatGroup.clearQuery();
			batchChatGroup.clickOnSearchElementWithInvalidQuery(testDataProp.getProperty("searchQuery.with.emojis"));

			// Assertion for Invalid Text as emojis
			assertTrue(this.batchChatGroup.getNoParticipantToShowTxt());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Element With Invalid Queries : " + e.getMessage());
			logger.error("Error occured while testing Search Element With Invalid Queries", e);
		}

		logger.info("Ending of testSearchElementWithInvalidQuries method");
	}

	@Test(priority = 10, description = "Verify Tutor can able to search a participant in batch Information")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to search a participant in batch Information.")
	@Story(" Verify Search Participant in Group Information.")
	public void testSearchParticipantInBatchInformation() {
		logger.info("Starting of testSearchParticipantInGroupInformation method");

		try {
			batchChatGroup.clickOnSearchParticipant(
					testDataProp.getProperty(Constants.SEARCH_FOR_STUDENT_PARTICIPANT_FOR_TURN_ON_OR_OFF_REPLIES));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing tSearch Participant InBatch Information: " + e.getMessage());
			logger.error("Error occured while testing Search Participant In Batch Information", e);
		}

		logger.info("Ending of testSearchParticipantInGroupInformation method");
	}

	@Test(priority = 11, description = "Verify Tutor can able to TurnOffReplies for a participant in batch Information")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Tutor can able to TurnOffReplies for a participant in batch Information.")
	@Story(" Verify Individual TurnOffReplies Participant.")
	public void testIndividualTurnOffRepliesParticipant() {
		logger.info("Starting of testIndividualTurnOffRepliesParticipant method");

		try {
			batchChatGroup.clickOnIndividualTurnOffOnReplies();

			String individualTurnOffReplies = batchChatGroup.getToastMessage();
			Assert.assertEquals(individualTurnOffReplies,
					expectedAssertionsProp.getProperty("toast.message.individual.replies.turnedOff"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Individual TurnOffReplies Participant: " + e.getMessage());
			logger.error("Error occured while testing Individual TurnOffReplies ParticipantP", e);
		}

		logger.info("Ending of testIndividualTurnOffRepliesParticipant method");
	}

	@Test(priority = 12, description = "Validating  Individual TurnOffReplies by sending messages in Batch Chat Group")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Validating  Individual TurnOffReplies by sending messages in Batch Chat Group")
	@Story(" Validate Individual TurnOffReplies Participant.")
	public void testValidateIndividualTurnOffRepliesParticipant() {
		logger.info("Starting of testValidateIndividualTurnOffRepliesParticipant method");

		try {
			studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();

			String lblInfo = studentInBatchChatGroupPage.getLblInfoText();
			Assert.assertEquals(lblInfo, expectedAssertionsProp.getProperty(Constants.VALIDATE_TURN_OFF_REPLIES));

			studentInBatchChatGroupPage.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validate Individual TurnOffReplies Participant: "
					+ e.getMessage());
			logger.error("Error occured while testing Validate Individual TurnOffReplies Participant", e);
		}

		logger.info("Ending of testValidateIndividualTurnOffRepliesParticipant method");
	}

	@Test(priority = 13, description = "Verify Tutor can able to TurnOnReplies for a participant in batch Information")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to TurnOnReplies for a participant in batch Information.")
	@Story(" Verify Individual TurnOnReplies Participant.")
	public void testIndividualTurnOnRepliesParticipant() {
		logger.info("Starting of testIndividualTurnOnRepliesParticipant method");

		try {
			batchChatGroup.clickOnIndividualTurnOffOnReplies();

			String individualTurnOnReplies = batchChatGroup.getToastMessage();
			Assert.assertEquals(individualTurnOnReplies,
					expectedAssertionsProp.getProperty("toast.message.individual.replies.turnedOn"));

			batchChatGroup.clickOnBackIconInBatch();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Individual TurnOnReplies Participant: " + e.getMessage());
			logger.error("Error occured while testing Individual TurnOnReplies Participant", e);
		}

		logger.info("Ending of testIndividualTurnOnRepliesParticipant method");
	}

	@Test(priority = 14, description = "Validating  Individual TurnOnReplies by sending messages in Batch Chat Group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating  Individual TurnOnReplies by sending messages in Batch Chat Group")
	@Story(" Validate Individual TurnOnReplies Participant.")
	public void testValidateIndividualTurnOnRepliesParticipant() {
		logger.info("Starting of testValidateIndividualTurnOnRepliesParticipant method");

		try {
			studentInBatchChatGroupPage.clickOnSpecificBatchChatGroup();
			studentInBatchChatGroupPage
					.setWriteSomethingHere(testDataProp.getProperty(Constants.TEST_DATA_FOR_TURNONREPLIES));

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Validate Individual TurnOnReplies Participant: " + e.getMessage());
			logger.error("Error occured while testing Validate Individual TurnOnReplies Participant", e);
		}

		logger.info("Ending of testValidateIndividualTurnOnRepliesParticipant method");
	}

	@Test(priority = 15, description = "Verify Tutor can able to Mute Conversation for a Student Created Group", invocationCount = 2, groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to Mute Conversation for a Student Created Group")
	@Story("Verify Mute and Unmute Conversation for Student Created Group By Tutor")
	public void testMuteOrUnmuteConversationByTutor() {
		logger.info("Starting of testMuteOrUnmuteConversationByTutor method");

		try {
			batchChatGroup.clickOnMenuVerticalIcon();
			super.testMuteAndUnmuteConversation(batchChatGroup);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute and Unmute Conversation By Tutor : " + e.getMessage());
			logger.error("Error occured while testing Mute and Unmute Conversation By Tutor", e);
		}

		logger.info("Ending of testMuteOrUnmuteConversationByTutor method");
	}

	@Test(priority = 16, description = "Verify Tutor can able to Cleat conversation in Batch Chat Group", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Cleat conversation in Batch Chat Group")
	@Story(" Verify Clear Conversation.")
	public void testClearConversationByTutor() {
		logger.info("Starting of testClearConversation method");

		try {
			// batchChatGroup.clickOnSpecificBatchChatGroup();
			super.testClearConversation(batchChatGroup);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Clear Conversation: " + e.getMessage());
			logger.error("Error occured while testing Clear Conversation", e);
		}

		logger.info("Ending of testClearConversation method");
	}

	@Test(priority = 17, description = "Verify Tutor can able to Cleat conversation in Batch Chat Group", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Cleat conversation in Batch Chat Group")
	@Story(" Verify Clear Conversation.")
	public void testReportConversationByTutor() {
		logger.info("Starting of testClearConversation method");

		try {
			super.testReportConversation(batchChatGroup);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Report Conversation: " + e.getMessage());
			logger.error("Error occured while testing Report Conversation", e);
		}

		logger.info("Ending of testClearConversation method");
	}

	@Test(priority = 18, description = "Verify Tutor can able to TurnOffReplies for a Student Conversation", invocationCount = 2, groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to TurnOffReplies for a Student Conversation")
	@Story("Verify TurnOffReplies")
	public void testTurnOnOffReplies() {
		logger.info("Starting of testTurnOnOffReplies method");

		try {
			// tutorConversationPage.clickOnSpecificStudentMessageCard();
			batchChatGroup.clickOnMenuVerticalIcon();
			super.testTurnOnOffReplies(batchChatGroup, studentInBatchChatGroupPage);

		} catch (Exception e) {
			logger.error("Error occured while testing TurnOffReplies", e);
		}

		logger.info("Ending of testTurnOnOffReplies method");
	}

	@AfterClass
	@Parameters({ "udid1", "udid2" })
	public void quitDriver(String udid1, String udid2) {
		logger.info("Starting of quitDriver method in BiDirectionalBatchChatGroupTest");

		try {
			quitMobileDriver(udid1);
			quitMobileDriver(udid2);
		} catch (Exception e) {
			logger.error("Error occured while quitDriver", e);
		}

		logger.info("Starting of quitDriver method in BiDirectionalBatchChatGroupTest");
	}
}

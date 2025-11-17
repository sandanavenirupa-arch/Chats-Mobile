package com.classplusapp.mobile.chat.tests.student;

import static com.classplusapp.mobile.chat.util.Constants.*;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.login.ChatLoginPage;
import com.classplusapp.mobile.chat.pages.student.StudentInNewGroupChatPage;
import com.classplusapp.mobile.chat.pages.student.StudentNewGroupChatPage;
import com.classplusapp.mobile.chat.pages.tutor.StudentGroupsPage;
import com.classplusapp.mobile.chat.tests.login.CommonChatConversationTest;
import com.classplusapp.mobile.chat.util.Constants;
import com.classplusapp.vo.MobileConfigurationVO;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Student Creted New Group Chat")
@Feature("New group chat")
public class StudentCreatedNewGroupChatTest extends CommonChatConversationTest {
	private ChatLoginPage studentOneLoginPage = null;
	private ChatLoginPage studentTwoLoginPage = null;
	private StudentNewGroupChatPage studentNewGroupChatPage = null;
	private StudentInNewGroupChatPage studentInNewGroupChatPage = null;
	private StudentGroupsPage studentGroupsPage = null;

	public static final Logger logger = Logger.getLogger(StudentCreatedNewGroupChatTest.class.getName());

	@BeforeClass(groups = "sanity")
	@Parameters({ "otp", "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2",
			"platformName2", "platformVersion2" })
	public void BiDirectionalNewGroupChatClass(String otp, String deviceName1, String udid1, String platformName1,
			String platformVersion1, String deviceName2, String udid2, String platformName2, String platformVersion2)
			throws Exception {
		logger.info("Starting of BiDirectionalNewGroupChatClass method in BiDirectionalNewGroupChatTest");

		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,
				platformVersion1);
		MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2,
				platformVersion2);

		this.initMobileDriver(mobileConfigurationVO1);

		this.studentOneLoginPage = new ChatLoginPage(this.getMobileDriver(udid1));
		this.studentOneLoginPage.loginToClassplusUsingMobileNumber(STUDENTONE_MOBILE_NUMBER, otp);

		this.initMobileDriver(mobileConfigurationVO2);

		this.studentTwoLoginPage = new ChatLoginPage(this.getMobileDriver(udid2));
		this.studentTwoLoginPage.loginToClassplusUsingMobileNumber(STUDENTTWO_MOBILE_NUMBER, otp);

		this.studentNewGroupChatPage = new StudentNewGroupChatPage(this.getMobileDriver(udid1));
		this.studentInNewGroupChatPage = new StudentInNewGroupChatPage(this.getMobileDriver(udid2));
		this.studentGroupsPage = new StudentGroupsPage(this.getMobileDriver(udid2));

		logger.info("Ending of BiDirectionalNewGroupChatClass method in BiDirectionalNewGroupChatTest");
	}

	@Test(priority = 1, description = "Verify New group chat in More Options", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify New group chat in More Options.")
	@Story(" Verify New group chat.")
	public void testNewGroupChat() {
		logger.info("Starting of testNewGroupChat method");

		try {
			studentNewGroupChatPage.clickOnChatsTab();
			studentNewGroupChatPage.clickOnMoreOptionsFAB();
			studentNewGroupChatPage.clickOnNewGroupChat();

			Assert.assertEquals(studentNewGroupChatPage.getLblAddParticipantText(),
					expectedAssertionsProp.getProperty(ADD_PARTICIPANT_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing New group chat : " + e.getMessage());
			logger.error("Error occured while testing NewGroupChat", e);
		}

		logger.info("Ending of testNewGroupChat method");
	}

	@Test(priority = 2, description = "Verify Search Query with Blank Space in New group chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Search Query with Blank Space in New group chat")
	@Story("Verify Search Query with Blank Space in New group chat")
	public void testSearchQueryWithBlankSpace() {
		logger.info("Starting of testSearchQueryWithBlankSpace method");

		try {
			studentNewGroupChatPage.clickOnSearchParticipant(testDataProp.getProperty(SEARCH_QUERY_WITH_BLANK_SPACE));
			studentNewGroupChatPage.clickOnNextButton();

			Assert.assertEquals(studentNewGroupChatPage.getToastMessage(),
					expectedAssertionsProp.getProperty(SELECT_RECEPIENT_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Query with Blank Space in New group chat : "
					+ e.getMessage());
			logger.error("Error occured while testing Search Query with Blank Space in New group chat", e);
		}

		logger.info("Ending of testSearchQueryWithBlankSpace method");
	}

	@Test(priority = 3, description = "Verify Search Element With Invalid Querie in New group chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Search Element With Invalid Querie in New group chat")
	@Story("Verify Search Element With Invalid Querie in New group chat")
	public void testSearchElementWithInvalidQuerie() {
		logger.info("Starting of testSearchElementWithInvalidQuerie method");

		try {
			studentNewGroupChatPage.clickOnSearchParticipant(testDataProp.getProperty(SEARCH_QUERY_WITH_INVALID_TXT));

			Assert.assertEquals(this.studentNewGroupChatPage.getItsEmptyOutTxt(),
					expectedAssertionsProp.getProperty(EMPTY_ERROR_MESSAGE));

			studentNewGroupChatPage.clearQuery();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Element With Invalid Querie : " + e.getMessage());
			logger.error("Error occured while testing Search Element With Invalid Querie", e);
		}

		logger.info("Ending of testSearchElementWithInvalidQuerie method");
	}

	@Test(priority = 4, description = "Verify With No Filters In New Group Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Verify With No Filters In New Group Chat Page")
	@Story("Verify With No Filters In New Group Chat Page")
	public void testWithNoFilterOptionInNewGroupChat() {
		logger.info("Starting of testWithNoFilterOptionInNewGroupChat method");

		try {
			Assert.assertFalse(studentNewGroupChatPage.getImgFilter());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing With No Filters In New Group Chat: " + e.getMessage());
			logger.error("Error occured while testing With No Filters In New Group Chat ", e);
		}

		logger.info("Ending of testWithNoFilterOptionInNewGroupChat method");
	}

	@Test(priority = 5, description = "Verify selected list green dot or not if online in Add Participants Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify selected list green dot or not if online in Add Participants Pagee")
	@Story("Verify selected list  green dot or not if online in Add Participants  Page")
	public void testGreenDotInAddParticipantsByStudent() {
		logger.info("Starting of testGreenDotInAddParticipantsByStudent method");

		try {
			Assert.assertFalse(studentNewGroupChatPage.getNoGreenColorDisplayed());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing selected list  green dot or not if online : " + e.getMessage());
			logger.error("Error occured while testing selected list  green dot or not if online ", e);
		}

		logger.info("Ending of testGreenDotInAddParticipantsByStudent method");
	}

	@Test(priority = 6, description = "Verify We need atleast two participants in this group!")
	@Severity(SeverityLevel.MINOR)
	@Description("Verify We need atleast two participants in this group!")
	@Story("Verify We need atleast two participants in this group!")
	public void testWithOneParticipants() {
		logger.info("Starting of testWithOneParticipants method");

		try {
			studentNewGroupChatPage
					.clickOnAddParticipantCheckBox(testDataProp.getProperty(ADD_STUDENT1_NEW_GROUP_CHAT));
			studentNewGroupChatPage.clickOnNextButton();

			Assert.assertEquals(studentNewGroupChatPage.getToastMessage(),
					expectedAssertionsProp.getProperty(WE_NEED_ATLEAST_TWO_PARTICIPANTS));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing  We need atleast two participants in this group! : "
					+ e.getMessage());
			logger.error("Error occured while testing  We need atleast two participants in this group!", e);
		}

		logger.info("Ending of testWithOneParticipants method");
	}

	@Test(priority = 7, description = "Verify Add Participants to a New group chat", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Verify Add Participants to a New group chat.")
	@Story(" Verify Add Participants.")
	public void testAddParticipants() {
		logger.info("Starting of testAddParticipants method");

		try {
			/*studentNewGroupChatPage
					.clickOnAddParticipantCheckBox(testDataProp.getProperty(ADD_STUDENT1_NEW_GROUP_CHAT));*/
			studentNewGroupChatPage.clickOnAddParticipantCheckBox(testDataProp.getProperty(ADD_STUDENT1_NEW_GROUP_CHAT),
					testDataProp.getProperty(ADD_STUDENT2_NEW_GROUP_CHAT),testDataProp.getProperty(ADD_STUDENT3_NEW_GROUP_CHAT));

			studentNewGroupChatPage.clickOnNextButton();

			Assert.assertEquals(studentNewGroupChatPage.getLblNewGroupChatText(),
					expectedAssertionsProp.getProperty(Constants.NEW_GROUP_CHAT_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Participants : " + e.getMessage());
			logger.error("Error occured while testing Add Participants", e);
		}

		logger.info("Ending of testAddParticipants method");
	}

	@Test(priority = 8, description = "Verify Creation of New group chat by Student", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Creation of New group chat by Student")
	@Story(" Verify Crete New group chat.")
	public void testCreateNewGroupChat() {
		logger.info("Starting of testCreateNewGroupChat method");

		try {
			studentNewGroupChatPage.clickOnEnterGroupName(testDataProp.getProperty(STUDENT_CREATED_GROUP_NAME));
			studentNewGroupChatPage.clickOnCreateGroup();

			Assert.assertEquals(studentNewGroupChatPage.getToastMessage(),
					expectedAssertionsProp.getProperty(GROUP_CREATED_SUCCESSFULLY_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Create New Group Chat : " + e.getMessage());
			logger.error("Error occured while testing Create New Group Chat", e);
		}

		logger.info("Ending of testCreateNewGroupChat method");
	}

	@Test(priority = 9, description = "Verify Three dots Vertical Menu Options in Group Chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Three dots Vertical Menu Options in Batch Group Chat")
	@Story("Verify Three dots Vertical Menu Options in Group Chat")
	public void testVerticalThreedotedMenu() {
		logger.info("Starting of testVerticalThreedotedMenu method");

		try {
			studentNewGroupChatPage.clickOnMenuVerticalIcon();

			// Asserting for all the labels of Menu Options
			super.testLabelTurnOnOffReplies(studentNewGroupChatPage);
			super.testLabelMuteAndUnmuteConversation(studentNewGroupChatPage);
			super.testLabelClearConversation(studentNewGroupChatPage);
			super.testLabelGroupInformation(studentNewGroupChatPage);
			super.testLabelDeleteGroup(studentNewGroupChatPage);
			super.testLabelReportConversation(studentNewGroupChatPage);

			this.studentNewGroupChatPage.clickOnOutSide();

			Assert.assertTrue(studentNewGroupChatPage.isDisplayedHeaderName());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing vertical three doted menu  : " + e.getMessage());
			logger.error("Error occured while testing vertical three doted menu ", e);
		}

		logger.info("Ending of testVerticalThreedotedMenu method");
	}

	@Test(priority = 10, description = "Verify Select With Single Image", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select With Single Image")
	@Story("Verify Select With Single Image")
	public void testSelectWithSingleImageByStudentOne() {
		logger.info("Starting of testSelectWithSingleImageByStudentOne method");

		try {
			super.testSelectAttachment(studentNewGroupChatPage);
			// super.testAllowPermission(tutorChatsPage);
			super.testSelectImageFromMedia(studentNewGroupChatPage);
			// 20/20 Selected
			// Assertion for Selected Image
			super.testSelectedImageTextIsDisplayed(studentNewGroupChatPage,
					expectedAssertionsProp.getProperty(SELECTED_TEXT_FOR_SINGLE_IMAGE));

			super.testUploadImage(studentNewGroupChatPage);

			// Asserting for get back to normal chat
			super.testHeaderNameIsDisplayed(studentNewGroupChatPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select With Single Images : " + e.getMessage());
			logger.error("Error occured while testing Select With Single Images", e);
		}

		logger.info("Ending of testSelectWithSingleImageByStudentOne method");
	}

	@Test(priority = 11, description = "Verify Select With Single Image for Multiple Times")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select With Single Image for Multiple Times")
	@Story("Verify Select With Single Image for Multiple Times")
	public void testSelectWithSingleImageMultipleTimesByStudentOne() {
		logger.info("Starting of testSelectWithSingleImageMultipleTimesByStudentOne method");

		try {
			super.testSelectSingleImageForMultipleTimes(studentNewGroupChatPage,
					expectedAssertionsProp.getProperty(SELECTED_TEXT_FOR_SINGLE_IMAGE));

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Select With Single Image for Multiple Times :" + e.getMessage());
			logger.error("Error occured while testing Select With Single Image for Multiple Times", e);
		}

		logger.info("Ending of testSelectWithSingleImageMultipleTimesByStudentOne method");
	}

	//@Test(priority = 12, description = "Verify Select With Twenty Different Images")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select With Twenty Different Images")
	@Story("Verify Select With Twenty Different Images")
	public void testSelectWithTwentyDifferentImagesByStudentOne() {
		logger.info("Starting of testSelectWithTwentyDifferentImagesByStudentOne method");

		try {
			super.testSelectAttachment(studentNewGroupChatPage);

			super.testSelectMultipleImages(studentNewGroupChatPage);

			// Assertion for Selected Image
			super.testSelectedImageTextIsDisplayed(studentNewGroupChatPage,
					expectedAssertionsProp.getProperty(SELECTED_TEXT_FOR_MULTIPLE_IMAGES));

			super.testUploadImage(studentNewGroupChatPage);

			// Asserting for get back to normal chat
			super.testHeaderNameIsDisplayed(studentNewGroupChatPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select With Twenty Different Images : " + e.getMessage());
			logger.error("Error occured while testing Select With Twenty Different Images", e);
		}

		logger.info("Ending of testSelectWithTwentyDifferentImagesByStudentOne method");
	}

	@Test(priority = 13, description = "Verify Report Conversation in New group chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Report Conversation in New group chat Page.")
	@Story(" Verify Report Conversation.")
	public void testReportConversation() {
		logger.info("Starting of testReportConversation method");

		try {
			studentNewGroupChatPage.clickOnMenuVerticalIcon();
			studentNewGroupChatPage.clickOnReportConversation();

			String reportConversation = studentNewGroupChatPage.getToastMessage();
			Assert.assertEquals(reportConversation,
					expectedAssertionsProp.getProperty("toast.message.report.conversation"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select With Twenty Different Images : " + e.getMessage());
			logger.error("Error occured while testing Report Conversation", e);
		}

		logger.info("Ending of testReportConversation method");
	}

	@Test(priority = 14, description = "Verify Student1 can able to send messages in New group chat Page", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Student1 can able to send messages in New group chat Page.")
	@Story(" Verify Send Message By Student1")
	public void testSendMessageByStudent1() {
		logger.info("Starting of testSendMessageByStudent1 method");

		try {
			studentNewGroupChatPage.setWriteSomethingHere(testDataProp.getProperty(SEND_TEXT_MESSAGE));
			// newGroupChatPage.clickOnBackIcon();
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select With Twenty Different Images : " + e.getMessage());
			logger.error("Error occured while testing Send Message By Student1", e);
		}

		logger.info("Ending of testSendMessageByStudent1 method");
	}

	@Test(priority = 15, description = "Verify Sent Message Timestamp with Message card Timestamp")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Sent Message Timestamp with Message card Timestamp")
	@Story("Verify Sent Message Timestamp with Message card Timestamp")
	public void testSentTimeStampWithMessageCardTimeStampByTutor() {
		logger.info("Starting of testSentTimeStampWithMessageCardTimeStampByTutor method");

		try {
			super.testSendMessage(studentNewGroupChatPage, SEND_TEXT_MESSAGE);
			super.testSendButton(studentNewGroupChatPage);

			studentNewGroupChatPage.clickOnBtnBack();

			Assert.assertEquals(studentNewGroupChatPage.getLastMessageSentTimeStampTxt(),
					studentNewGroupChatPage.getLastMessageSentLHSTimeStampTxt());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Validate Sent Message Time Stamp With Message card Timestamp\" : "
							+ e.getMessage());
			logger.error("Error occured while testing Validate Sent Message Time Stamp With Message card Timestamp", e);
		}

		logger.info("Ending of testSentTimeStampWithMessageCardTimeStampByTutor method");
	}

	@Test(priority = 16, description = "Verify Student2 can able to send messages in New group chat Page", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Studen2 can able to send messages in New group chat Page.")
	@Story(" Verify Send Message By Student2.")
	public void testSendMessageByStudent2() {
		logger.info("Starting of testSendMessageByStudent2 method");

		try {
			studentInNewGroupChatPage.clickOnChatsTab();
			studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
			studentInNewGroupChatPage.setWriteSomethingHere(testDataProp.getProperty(SEND_TEXT_MESSAGE));
			// studentInNewGroupChatPage.clickOnBackIcon();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select With Twenty Different Images : " + e.getMessage());
			logger.error("Error occured while testing Send Message By Student2", e);
		}

		logger.info("Ending of testSendMessageByStudent2 method");
	}

	@Test(priority = 17, description = "Verify how long a chat can be saved")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify how long a chat can be saved")
	@Story("Verify how long a chat can be saved")
	public void testHowLongChatSavedAtStudentTwoEnd() {
		logger.info("Starting of testHowLongChatSavedAtStudentTwoEnd method");

		try {
			super.testHowlongChatSaved(studentInNewGroupChatPage);
			logger.debug("Last chat was on :" + testHowlongChatSaved(studentInNewGroupChatPage) + "Done");

			Assert.assertTrue(studentInNewGroupChatPage.isDisplayedLongChatDay());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing how long a chat saved " + e.getMessage());
			logger.error("Error occured while testing how long a chat saved", e);
		}

		logger.info("Ending of testHowLongChatSavedAtStudentTwoEnd method");
	}

	@Test(priority = 18, description = "Verify that how much time is it taking to send a message from StudentOne to StudentTwo")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that how much time is it taking to send a message from StudentOne to StudentTwo")
	@Story("Verify that how much time is it taking to send a message from StudentOne to StudentTwo")
	public void testConversationTimePeriodForStudentOnetoStudentTwo() {
		logger.info("Starting of testConversationTimePeriodForStudentOnetoStudentTwo method");

		try {
			super.testSendMessage(studentNewGroupChatPage, testDataProp.getProperty(SEND_TEXT_MESSAGE));
			super.testSendButton(studentNewGroupChatPage);
			Long SystemTimeAtTutorEnd = super.getConversationTimePeriod();
			// student end able to open tu
			// super.testChatsTab(studentLoginPage);
			// studentConversationPage.clickOnSpecificTutorMessageCard();

			String[] lastMessageSentTime = studentNewGroupChatPage.getLastMessageSentTimeStampTxt().split("\\s");
			String[] lastMessageRecievedTime = studentInNewGroupChatPage.getLastMessageRecievedTimeStampTxt()
					.split("\\s");

			Assert.assertEquals(lastMessageSentTime[0], lastMessageRecievedTime[0]);

			Long SystemTimeAtStudentEnd = super.getConversationTimePeriod();
			Long TimeDifference = (SystemTimeAtTutorEnd - SystemTimeAtStudentEnd);
			logger.debug(TimeDifference);

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing how much time is it taking to send a message from StudentOne to StudentTwo\" : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing Verify that how much time is it taking to send a message StudentOne to StudentTwo",
					e);
		}

		logger.info("Ending of testConversationTimePeriodForStudentOnetoStudentTwo method");
	}

	@Test(priority = 19, description = "Verify StudentOne can able to Clear Conversation in  Chat Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify StudentOne can able to Clear Conversation in Chat Page.")
	@Story(" Verify Clear Conversation At StudentOne End.")
	public void testClearConversationStudentOneEnd() {
		logger.info("Starting of testClearConversationStudentOneEnd method");

		try {
			super.testClearConversation(studentNewGroupChatPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Clear Conversation at StudentOne End " + e.getMessage());
			logger.error("Error occured while testing Clear Conversation at StudentOne End", e);
		}

		logger.info("Ending of testClearConversationStudentOneEnd method");
	}

	@Test(priority = 20, description = "Verify StudentOne can able to Report Conversation in  Chat Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify StudentOne can able to Report Conversation in  Chat Page")
	@Story("Verify Report Conversation At StudentOne End")
	public void testReportConversationStudentOneEnd() {
		logger.info("Starting of testReportConversationStudentOneEnd method");

		try {
			super.testReportConversation(studentNewGroupChatPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Clear Conversation at StudentOne End " + e.getMessage());
			logger.error("Error occured while testing Report Conversation at StudentOne End", e);
		}

		logger.info("Ending of testReportConversationStudentOneEnd method");
	}

	@Test(priority = 21, description = "Verify StudentOne can able to Mute Conversation for a Student Created Group", invocationCount = 2, groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify StudentOne can able to Mute Conversation for a Student Created Group")
	@Story("Verify Mute and Unmute Conversation for Student Created Group By StudentOne")
	public void testMuteOrUnmuteConversationByStudentOne() {
		logger.info("Starting of testMuteOrUnmuteConversationByTutor method");

		try {
			studentNewGroupChatPage.clickOnMenuVerticalIcon();
			super.testMuteAndUnmuteConversation(studentNewGroupChatPage);

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Mute and Unmute Conversation By StudentOne : " + e.getMessage());
			logger.error("Error occured while testing Mute and Unmute Conversation By StudentOne", e);
		}

		logger.info("Ending of testMuteOrUnmuteConversationByTutor method");
	}

	@Test(priority = 22, description = "Verify StudentOne can able to TurnOffReplies for a Student Created Group", invocationCount = 2, groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify StudentOne can able to TurnOffReplies for a Student Created Group")
	@Story("Verify TurnOffReplies")
	public void testTurnOnOffReplies() {
		logger.info("Starting of testTurnOnOffReplies method");

		try {
			// tutorConversationPage.clickOnSpecificStudentMessageCard();
			studentNewGroupChatPage.clickOnMenuVerticalIcon();
			super.testTurnOnOffReplies(studentNewGroupChatPage, studentInNewGroupChatPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing  TurnOffReplies By StudentOne : " + e.getMessage());
			logger.error("Error occured while testing TurnOffReplies By StudentOne", e);
		}

		logger.info("Ending of testTurnOnOffReplies method");
	}

	@Test(priority = 23, description = "Verify StudentTwo can able to Mute Conversation", invocationCount = 2, groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify StudentTwo can able to Mute Conversation")
	@Story("Verify Mute Conversation At StudentTwo End")
	public void testMuteConversationAtStudentTwotEnd() {
		logger.info("Starting of testMuteConversationAtStudentTwotEnd method");

		try {
			studentInNewGroupChatPage.clickOnMenuVerticalIcon();
			super.testMuteAndUnmuteConversation(studentInNewGroupChatPage);

		} catch (Exception e) {
			logger.error("Error occured while testing Mute Conversation At Student End", e);
		}

		logger.info("Ending of testMuteConversationAtStudentTwotEnd method");
	}

	@Test(priority = 24, description = "Verify StudentOne can able to copy a message in a chat body", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify StudentOne can able to copy a message in a chat body")
	@Story("Verify Copy Message")
	public void testCopyMessageByStudentOne() {
		logger.info("Starting of testCopyMessageByStudentOne method");

		try {
			super.testCopyMessage(studentNewGroupChatPage);

		} catch (Exception e) {
			logger.error("Error occured while testing Copy Message", e);
		}

		logger.info("Ending of testCopyMessageByStudentOne method");
	}

	@Test(priority = 25, description = "Verify StudentOne can able to delete single message in a chat body", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify StudentOne can able to delete single message in a chat body")
	@Story("Verify Delete Single Message")
	public void testDeleteSingleMessageByStudentOne() {
		logger.info("Starting of testDeleteSingleMessageByStudentOne method");

		try {
			super.testDeleteSingleMessage(studentNewGroupChatPage);

		} catch (Exception e) {
			logger.error("Error occured while testing Delete Single Message", e);
		}

		logger.info("Ending of testDeleteSingleMessageByStudentOne method");
	}

	@Test(priority = 26, description = "Verify StudentTwo can able to Report Conversation", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify StudentTwo can able to Report Conversation")
	@Story("Verify Report Conversation StudentTwo End")
	public void testReportConversationStudentTwoEnd() {
		logger.info("Starting of testReportConversationStudentTwoEnd method");

		try {
			super.testReportConversation(studentInNewGroupChatPage);

		} catch (Exception e) {
			logger.error("Error occured while testing Report Conversation Student End", e);
		}

		logger.info("Ending of testReportConversationStudentTwoEnd method");
	}

	@Test(priority = 27, description = "Verify StudentTwo can able to Clear Conversation", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify StudentTwo can able to Clear Conversation")
	@Story("Verify Clear Conversation StudentTwo End")
	public void testClearConversationStudentTwoEnd() {
		logger.info("Starting of testClearConversationStudentTwoEnd method");

		try {
			super.testClearConversation(studentInNewGroupChatPage);

			// studentConversationPage.clickOnBtnBack();

		} catch (Exception e) {
			logger.error("Error occured while testing Clear Conversation StudentTwo End", e);
		}

		logger.info("Ending of testClearConversationStudentTwoEnd method");
	}

	@Test(priority = 28, description = "Verify StudentOne can able to view Group Information",groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify StudentOne can able to view Group Information.")
	@Story(" Verify Group Information.")
	public void testGroupInformation() {
		logger.info("Starting of testGroupInformation method");

		try {
			studentNewGroupChatPage.clickOnMenuVerticalIcon();
			studentNewGroupChatPage.clickOnGroupInformation();

			String groupInformation = studentNewGroupChatPage.getLblGroupName();
			Assert.assertEquals(groupInformation, expectedAssertionsProp.getProperty(LABEL_GROUP_NAME));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Group Information: " + e.getMessage());
			logger.error("Error occured while testing Group Information", e);
		}

		logger.info("Ending of testGroupInformation method");
	}

	@Test(priority = 29, description = "Verify StudentOne can able to send Document in Chat Page",groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify StudentOne can able to send Document in Chat Page.")
	@Story(" Verify Attach Document File By StudentOne.")
	public void testAttachDocumentFileByStudentOne() {
		logger.info("Starting of testAttachDocumentFileByStudentOne method");

		try {
			studentNewGroupChatPage.clickOnAttachment();
			studentNewGroupChatPage.clickOnDocument();
			studentNewGroupChatPage.clickOnEnablePermissionsAcceptButton();
			studentNewGroupChatPage.clickOnWhileUsingThisAppButton();
			studentNewGroupChatPage.clickOnStaggingClassplusAllowButton();
			studentNewGroupChatPage.setDocument();

			Assert.assertEquals(this.studentNewGroupChatPage.getTxtUploadedDoc(),
					expectedAssertionsProp.getProperty(UPLOADED_FILENAME));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach Document File By StudentOne: " + e.getMessage());
			logger.error("Error occured while testing Attach Document File By StudentOne", e);
		}

		logger.info("Ending of testAttachDocumentFileByStudentOne method");
	}

	@Test(priority = 30, description = "Verify StuentTwo can able to view Document in  Chat Page",groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify StuentTwo can able to view Document in Chat Page.")
	@Story(" Verify Viewing the Document File By StuentTwo.")
	public void testViewDocumentFileByStudentTwo() {
		logger.info("Starting of testViewDocumentFileByStudentTwo method");

		try {
			Assert.assertTrue(studentInNewGroupChatPage.isDisplayedDownloadButton());

			studentInNewGroupChatPage.clickOnDownloadIcon();
			studentInNewGroupChatPage.clickOnEnablePermissionsAcceptButton();
			studentInNewGroupChatPage.clickOnStaggingClassplusAllowButton();
			studentInNewGroupChatPage.clickOnDocumentFile();

			Assert.assertTrue(studentInNewGroupChatPage.isDisplayedHeaderName());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing View Document File By StuentTwo: " + e.getMessage());
			logger.error("Error occured while testing View Document File By StuentTwo", e);
		}

		logger.info("Ending of testViewDocumentFileByStudentTwo method");
	}

	@Test(priority = 31, description = "Verify StuentTwo can able to send Document in Chat Page",groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify StuentTwo can able to send Document in Chat Page.")
	@Story(" Verify Attach Document File By StuentTwo.")
	public void testAttachDocumentFileByStuentTwo() {
		logger.info("Starting of testAttachDocumentFileByStuentTwo method");

		try {
			studentInNewGroupChatPage.clickOnAttachment();
			studentInNewGroupChatPage.clickOnDocument();
			studentInNewGroupChatPage.clickOnEnablePermissionsAcceptButton();
			studentInNewGroupChatPage.clickOnWhileUsingThisAppButton();
			studentInNewGroupChatPage.clickOnStaggingClassplusAllowButton();
			studentInNewGroupChatPage.setDocument();

			Assert.assertEquals(this.studentInNewGroupChatPage.getTxtUploadedDoc(),
					expectedAssertionsProp.getProperty(UPLOADED_FILENAME));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach Document File By StuentTwo: " + e.getMessage());
			logger.error("Error occured while testing Attach Document File By StuentTwo", e);
		}

		logger.info("Ending of testAttachDocumentFileByStuentTwo method");
	}

	@Test(priority = 32, description = "Verify StudentOne can able to view Document in Chat Page",groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify StudentOne can able to view Document in Chat Page.")
	@Story(" Verify Viewing the  Document File By StudentOne.")
	public void testViewDocumentFileByStudentOne() {
		logger.info("Starting of testViewDocumentFileByStudentOne method");

		try {
			Assert.assertTrue(studentNewGroupChatPage.isDisplayedDownloadButton());

			studentNewGroupChatPage.clickOnDownloadIcon();
			studentNewGroupChatPage.clickOnEnablePermissionsAcceptButton();
			studentNewGroupChatPage.clickOnStaggingClassplusAllowButton();
			studentNewGroupChatPage.clickOnDocumentFile();

			Assert.assertTrue(studentNewGroupChatPage.isDisplayedHeaderName());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Send Message By StudentOne: " + e.getMessage());
			logger.error("Error occured while testing View Document File By StudentOne", e);
		}

		logger.info("Ending of testViewDocumentFileByStudentOne method");
	}

	@Test(priority = 33, description = "Verify StudentTwo can able to Leave Group from StudentOne Created Group", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify StudentTwo can able to Leave Group from StudentOne Created Group")
	@Story("Verify Leave Group")
	public void testLeaveGroupByStudentTwo() {
		logger.info("Starting of testLeaveGroupByStudentTwo method");

		try {
			studentInNewGroupChatPage.clickOnMenuVerticalIcon();
			studentGroupsPage.clickOnLeaveGroup();
			studentGroupsPage.clickOnConfirmationLeaveGroupButton();

			Assert.assertEquals(studentGroupsPage.getToastMessage(),
					expectedAssertionsProp.getProperty(TOAST_MESSAGE_FOR_LEAVE_GROUP));

			studentInNewGroupChatPage.clickOnSearchParticipant(testDataProp.getProperty(STUDENT_CREATED_GROUP_NAME));

			Assert.assertEquals(studentGroupsPage.getNoConversationTxt(),
					expectedAssertionsProp.getProperty(Constants.NO_CONVERSATION_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Leave Group : " + e.getMessage());
			logger.error("Error occured while testing Leave Group", e);
		}

		logger.info("Ending of testLeaveGroupByStudentTwo method");
	}

	@Test(priority = 34, description = "Verify StudentOne can able to Delete conversation in New group chat",groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify StudentOne can able to Delete conversation in New group chat")
	@Story(" Verify Delete Group.")
	public void testDeleteGroupByStudentOne() {
		logger.info("Starting of testDeleteGroupByStudentOne method");

		try {
			studentNewGroupChatPage.clickOnMenuVerticalIcon();
			studentNewGroupChatPage.clickOnDeleteGroup();

			Assert.assertEquals(studentNewGroupChatPage.getToastMessage(),
					expectedAssertionsProp.getProperty(DELETE_GROUP_TXT));

			studentInNewGroupChatPage.clickOnDeleteConfirmation();

			Assert.assertEquals(studentInNewGroupChatPage.getLblHomeTitleText(),
					expectedAssertionsProp.getProperty(HOME_PAGE_TITLE_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Group: " + e.getMessage());
			logger.error("Error occured while testing Delete Group", e);
		}

		logger.info("Ending of testDeleteGroupByStudentOne method");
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

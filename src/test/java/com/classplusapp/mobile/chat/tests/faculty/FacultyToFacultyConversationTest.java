package com.classplusapp.mobile.chat.tests.faculty;

import static com.classplusapp.mobile.chat.util.Constants.*;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.faculty.Faculty1ToFaculty2ConversationPage;
import com.classplusapp.mobile.chat.pages.faculty.Faculty2ToFaculty1ConversationPage;
import com.classplusapp.mobile.chat.pages.faculty.FacultyNewGroupChatPage;
import com.classplusapp.mobile.chat.pages.login.ChatLoginPage;
import com.classplusapp.mobile.chat.pages.login.ChatLogoutPage;
import com.classplusapp.mobile.chat.tests.login.CommonChatConversationTest;
import com.classplusapp.mobile.chat.util.Constants;
import com.classplusapp.vo.MobileConfigurationVO;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Faculty to Faculty Conversation")
@Feature("Chats - Start a Conversation")
public class FacultyToFacultyConversationTest extends CommonChatConversationTest {
	public static final Logger logger = Logger.getLogger(FacultyToFacultyConversationTest.class.getName());

	private ChatLoginPage faculty1LoginPage, faculty2LoginPage = null;
	private ChatLogoutPage chatLogoutPage = null;
	private Faculty1ToFaculty2ConversationPage faculty1Conversation = null;
	private Faculty2ToFaculty1ConversationPage faculty2Conversation = null;

	@BeforeClass(groups = "sanity")
	@Parameters({ "otp", "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2",
			"platformName2", "platformVersion2" })
	public void initBiDirectionalFacultyToFacultyConversationClass(String otp, String deviceName1, String udid1,
			String platformName1, String platformVersion1, String deviceName2, String udid2, String platformName2,
			String platformVersion2) throws Exception {
		logger.info(
				"Starting of initBiDirectionalFacultyToFacultyConversationClass method in BiDirectionalFacultyToFacultyConversationTest");

		// Initializing Mobile Drivers and Login to ClassplusApp
		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,
				platformVersion1);
		MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2,
				platformVersion2);

		this.initMobileDriver(mobileConfigurationVO1);

		this.faculty1LoginPage = new ChatLoginPage(this.getMobileDriver(udid1));
		this.faculty1LoginPage.loginToClassplusUsingMobileNumber(FACULTYONE_MOBILE_NUMBER, otp);

		this.initMobileDriver(mobileConfigurationVO2);

		this.faculty2LoginPage = new ChatLoginPage(this.getMobileDriver(udid2));
		this.faculty2LoginPage.loginToClassplusUsingMobileNumber(FACULTYTWO_MOBILE_NUMBER, otp);

		this.chatLogoutPage = new ChatLogoutPage(this.getMobileDriver(udid1));
		this.faculty1Conversation = new Faculty1ToFaculty2ConversationPage(this.getMobileDriver(udid1));
		this.faculty2Conversation = new Faculty2ToFaculty1ConversationPage(this.getMobileDriver(udid2));

		logger.info(
				"Ending of initBiDirectionalFacultyToFacultyConversationClass method in BiDirectionalFacultyToFacultyConversationTest");
	}

	@Test(priority = 1, description = "Verify Start a Conversation in More Options")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Start a Conversation in More Options")
	@Story("Verify Start a Conversation")
	public void testSetProfileByFacultyOne() {
		logger.info("Starting of testSetProfileByFacultyOne method");

		try {
			chatLogoutPage.clickOnMenuBar();
			faculty1Conversation.clickOnEditProfile();
			faculty1Conversation.clickOnEditProfilePicture();
			faculty1Conversation.clickOnUploadPhoto();
			super.testEnablePermission(faculty1Conversation);
			faculty1Conversation.clickOnMedia();
			faculty1Conversation.selectPhoto();

			String uploadedSuccessfullyTxt = faculty1Conversation.getToastMessage();
			Assert.assertEquals(uploadedSuccessfullyTxt,
					expectedAssertionsProp.getProperty(Constants.PROFILE_UPLOADED_SUCCESSFULL_TXT));
			
			faculty1Conversation.clickOnNavigateUp();

		} catch (Exception e) {
			logger.error("Error occured while testing Set Profile By FacultyOne", e);
		}

		logger.info("Ending of testSetProfileByFacultyOne method");
	}
	
	@Test(priority = 2, description = "Verify Chats in Home Page",groups="sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Chats in Home Page")
	@Story("Verify Chats in Home Page.")
	public void testBottomNavigationChats() {
		logger.info("Starting of testBottomNavigationChats method");

		try {
			faculty1Conversation.clickOnChatsTab();

			Assert.assertEquals( faculty1Conversation.getChatsTxt(), expectedAssertionsProp.getProperty(Constants.CHATS_LABEL_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Bottom Navigation Chats : " + e.getMessage());
			logger.error("Error occured while testing  Bottom Navigation Chats", e);
		}

		logger.info("Ending of testBottomNavigationChats method");
	}

	@Test(priority = 3, description = "Verify that time/date for chats is in decending order on LHS")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that time/date for chats is in decending order on LHS")
	@Story("Verify that time/date for chats is in decending order on LHS")
	public void testDayStatusInDescendingOrderInMessagesListByTutorEnd() {
		logger.info("Starting of testDayStatusInDescendingOrderInMessagesListByTutorEnd method");

		try {
			logger.debug(faculty1Conversation.getDescendingOrderDayStatusOfLHSTxt());
			logger.debug(faculty1Conversation.getDescendingOrder());
			Assert.assertTrue(faculty1Conversation.getDescendingOrderDayStatusOfLHSTxt()
					.equals(faculty1Conversation.getDescendingOrder()));

		} catch (Exception e) {
			// Assert.fail("Exception occured while testing that time/date for chats is in
			// decending order on LHS\" : "
			// + e.getMessage());
			logger.error("Error occured while testing that time/date for chats is in decending order on LHS", e);
		}

		logger.info("Ending of testDayStatusInDescendingOrderInMessagesListByTutorEnd method");
	}

	@Test(priority = 4, description = "Verify Start a Conversation in More Options", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Start a Conversation in More Options")
	@Story("Verify Start a Conversation")
	public void testStartConversation() {
		logger.info("Starting of testStartConversationt method");

		try {
			faculty1Conversation.clickOnMoreOptionsFAB();
			faculty1Conversation.clickOnStartConversation();

			// Assertion for label Chats in Home Page
			String lblSelectRecipient = faculty1Conversation.getLblSelectRecepientText();
			Assert.assertEquals(lblSelectRecipient,
					expectedAssertionsProp.getProperty(Constants.SELECT_RECEPIENT_IN_START_CONVERSATION_TXT));

		} catch (Exception e) {
			logger.error("Error occured while testing Start a Conversation", e);
		}

		logger.info("Ending of testStartConversationt method");
	}

	@Test(priority = 5, description = "Verify selected list green dot or not if online in Start a Conversation Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify selected list  green dot or not if online in Start a Conversation Pagee")
	@Story("Verify selected list  green dot or not if online in Start a Conversation Page")
	public void testGreenDotInStartConcersationByFaculty() {
		logger.info("Starting of testGreenDotInStartConcersationByFaculty method");

		try {
			Assert.assertFalse(faculty1Conversation.getNoGreenColorDisplayed());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing selected list  green dot or not if online : " + e.getMessage());
			logger.error("Error occured while testing selected list  green dot or not if online ", e);
		}

		logger.info("Ending of testGreenDotInStartConcersationByFaculty method");
	}

	@Test(priority = 6, description = "Verify Search With Invalid Query")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Search With Invalid Query")
	@Story("Verify Search With Invalid Query")
	public void testSearchWithInvalidQueryByFaculty() {
		logger.info("Starting of testSearchWithInvalidQueryByTutor method");

		try {
			faculty1Conversation.clickOnSearchElementInSelectRecepients(
					testDataProp.getProperty(Constants.SEARCH_QUERY_WITH_INVAID_TXT));

			// Assertion for Invalid Text
			Assert.assertEquals(faculty1Conversation.getItsEmptyOutTxt(),
					expectedAssertionsProp.getProperty(EMPTY_ERROR_MESSAGE));
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search With Invalid Query  : " + e.getMessage());
			logger.error("Error occured while testing Search With Invalid Query", e);
		}

		logger.info("Ending of testSearchWithInvalidQueryByTutor method");
	}

	@Test(priority = 7, description = "Verify Faculty1 can able to search for a Specific Faculty2", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Faculty1 can able to search for a Specific Faculty2")
	@Story("Verify Search Faculty2")
	public void testSearchFaculty() {
		logger.info("Starting of testSearchFaculty method");

		try {
			faculty1Conversation.clickOnSearchForFaculty(testDataProp.getProperty(Constants.SEARCH_FOR_FACULTY));
			super.testEnablePermission(faculty1Conversation);
			faculty1Conversation.clickOnSpecificFacultyMessageCard();

		} catch (Exception e) {
			logger.error("Error occured while testing Search by Faculty1", e);
		}

		logger.info("Ending of testSearchFaculty method");
	}

	@Test(priority = 8, description = "Verify clicking on  profile name should not navigate to profile screen ")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify clicking on  profile name should not navigate to profile screen ")
	@Story("Verify clicking on  profile name should not navigate to profile screen ")
	public void testProfileNameAtFacultyEnd() {
		logger.info("Starting of testProfileNameAtFacultyEnd method");

		try {
			Assert.assertFalse(faculty1Conversation.getProfileHeaderNameTxt());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing clicking on  profile name should not navigate to profile screen  : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing clicking on  profile name should not navigate to profile screen  ", e);
		}

		logger.info("Ending of testProfileNameAtFacultyEnd method");
	}

	@Test(priority = 9, description = "Verify Faculty1 can able to send message in Chat Page", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Faculty1 can able to send message in Chat Page")
	@Story("Verify Send Message By Faculty1")
	public void testSendMessageByFaculty1() {
		logger.info("Starting of testSendMessageByFaculty1 method");

		try {
			faculty1Conversation.setWriteSomethingHere(testDataProp.getProperty(Constants.SEND_TEXT_MESSAGE));
			faculty1Conversation.clickOnSendButton();
			
		} catch (Exception e) {
			logger.error("Error occured while testing Send Message By Faculty1", e);
		}

		logger.info("Ending of testSendMessageByFaculty1 method");
	}

	@Test(priority = 10, description = "Verify Select With Single Image", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select With Single Image")
	@Story("Verify Select With Single Image")
	public void testSelectWithSingleImageByFacultyOne() {
		logger.info("Starting of testSelectWithSingleImageByFacultyOne method");

		try {
			super.testSelectAttachment(faculty1Conversation);
			// super.testAllowPermission(tutorChatsPage);
			super.testSelectImageFromMedia(faculty1Conversation);
			// 20/20 Selected
			// Assertion for Selected Image
			super.testSelectedImageTextIsDisplayed(faculty1Conversation,
					expectedAssertionsProp.getProperty(SELECTED_TEXT_FOR_SINGLE_IMAGE));

			super.testUploadImage(faculty1Conversation);

			// Asserting for get back to normal chat
			super.testHeaderNameIsDisplayed(faculty1Conversation);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select With Single Image : " + e.getMessage());
			logger.error("Error occured while testing Select With Single Image", e);
		}

		logger.info("Ending of testSelectWithSingleImageByFacultyOne method");
	}

	@Test(priority = 11, description = "Verify Select With Single Image for Multiple Times")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select With Single Image for Multiple Times")
	@Story("Verify Select With Single Image for Multiple Times")
	public void testSelectWithSingleImageMultipleTimesByFacultyOne() {
		logger.info("Starting of testSelectWithSingleImageMultipleTimesByFacultyOne method");

		try {
			super.testSelectSingleImageForMultipleTimes(faculty1Conversation,
					expectedAssertionsProp.getProperty(SELECTED_TEXT_FOR_SINGLE_IMAGE));

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Select With Single Image for Multiple Times :" + e.getMessage());
			logger.error("Error occured while testing Select With Single Image for Multiple Times", e);
		}

		logger.info("Ending of testSelectWithSingleImageMultipleTimesByFacultyOne method");
	}

	//@Test(priority = 12, description = "Verify Select With Twenty Different Images")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Select With Twenty Different Images")
	@Story("Verify Select With Twenty Different Images")
	public void testSelectWithTwentyDifferentImagesByFacultyOne() {
		logger.info("Starting of testSelectWithTwentyDifferentImagesByFacultyOne method");

		try {
			super.testSelectAttachment(faculty1Conversation);

			super.testSelectMultipleImages(faculty1Conversation);

			// Assertion for Selected Image
			super.testSelectedImageTextIsDisplayed(faculty1Conversation,
					expectedAssertionsProp.getProperty(SELECTED_TEXT_FOR_MULTIPLE_IMAGES));

			super.testUploadImage(faculty1Conversation);

			// Asserting for get back to normal chat
			super.testHeaderNameIsDisplayed(faculty1Conversation);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select With Twenty Different Images : " + e.getMessage());
			logger.error("Error occured while testing Select With Twenty Different Images", e);
		}

		logger.info("Ending of testSelectWithTwentyDifferentImagesByFacultyOne method");
	}

	@Test(priority = 13, description = "Verify Faculty1 can able to Clear Conversation in  Chat Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty1 can able to Clear Conversation in Chat Page.")
	@Story(" Verify Clear Conversation At Faculty1 End.")
	public void testClearConversationFaculty1End() {
		logger.info("Starting of testClearConversationFaculty1End method");

		try {
			super.testClearConversation(faculty1Conversation);

		} catch (Exception e) {
			logger.error("Error occured while testing Clear Conversation Faculty1 End", e);
		}

		logger.info("Ending of testClearConversationFaculty1End method");
	}

	@Test(priority = 14, description = "Verify Faculty1 can able to Report Conversation in  Chat Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Faculty1 can able to Report Conversation in  Chat Page")
	@Story("Verify Report Conversation At Faculty1 End")
	public void testReportConversationFaculty1End() {
		logger.info("Starting of testReportConversationFaculty1End method");

		try {
			super.testReportConversation(faculty1Conversation);

		} catch (Exception e) {
			logger.error("Error occured while testing Repor tConversation Faculty1 End", e);
		}

		logger.info("Ending of testReportConversationFaculty1End method");
	}

	@Test(priority = 15, description = "Verify Faculty2 can able to send message in Chat Page", groups = "sanity")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Faculty2 can able to send message in Chat Page")
	@Story("Verify Send Message By Faculty2")
	public void testSendMessageByFaculty2() {
		logger.info("Starting of testSendMessageByFaculty2 method");

		try {
			faculty2Conversation.clickOnChatsTab();
			faculty2Conversation.clickOnSpecificFacultyMessageCard();
			faculty2Conversation.setWriteSomethingHere(testDataProp.getProperty(Constants.SEND_TEXT_MESSAGE));
			faculty2Conversation.clickOnSendButton();
			
		} catch (Exception e) {
			logger.error("Error occured while testing Send Message By Faculty2", e);
		}

		logger.info("Ending of testSendMessageByFaculty2 method");
	}

	@Test(priority = 16, description = "Verify that how much time is it taking to send a message from FacultyOne to FacultyTwo ")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that how much time is it taking to send a message from FacultyOne to FacultyTwo")
	@Story("Verify that how much time is it taking to send a message from FacultyOne to FacultyTwo")
	public void testConversationTimePeriodForFacultyOneToFacultyTwo() {
		logger.info("Starting of testConversationTimePeriodForFacultyOneToFacultyTwo method");

		try {
			super.testSendMessage(faculty1Conversation, testDataProp.getProperty(SEND_TEXT_MESSAGE));
			super.testSendButton(faculty1Conversation);
			Long SystemTimeAtTutorEnd = super.getConversationTimePeriod();
			// student end able to open tu

			String[] lastMessageSentTime = faculty1Conversation.getLastMessageSentTimeStampTxt().split("\\s");
			String[] lastMessageRecievedTime = faculty2Conversation.getLastMessageRecievedTimeStampTxt().split("\\s");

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

	@Test(priority = 17, description = "Verify Sent Message Timestamp with Message card Timestamp")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Sent Message Timestamp with Message card Timestamp")
	@Story("Verify Sent Message Timestamp with Message card Timestamp")
	public void testSentTimeStampWithMessageCardTimestampByFacultyOne() {
		logger.info("Starting of testSentTimeStampWithMessageCardTimestampByFacultyOne method");

		try {
			String lastMessageTimeStamp = faculty1Conversation.getLastMessageSentTimeStampTxt();
			faculty1Conversation.clickOnBtnBack();

			Assert.assertEquals(lastMessageTimeStamp, faculty1Conversation.getLastMessageSentLHSTimeStampTxt());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Validate Sent Message Time Stamp With Message card Timestamp\" : "
							+ e.getMessage());
			logger.error("Error occured while testing Validate Sent Message Time Stamp With Message card Timestamp", e);
		}

		logger.info("Ending of testSentTimeStampWithMessageCardTimestampByFacultyOne method");
	}

	@Test(priority = 18, description = "Verify Tutor can able to Mute Conversation for a Student Created Group", invocationCount = 2, groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to Mute Conversation for a Student Created Group")
	@Story("Verify Mute and Unmute Conversation for Student Created Group By Tutor")
	public void testMuteOrUnmuteConversationByFacultyOne() {
		logger.info("Starting of testMuteOrUnmuteConversationByFacultyOne method");

		try {
			faculty1Conversation.clickOnSpecificFacultyMessageCard();
			faculty1Conversation.clickOnMenuVerticalIcon();
			super.testMuteAndUnmuteConversation(faculty1Conversation);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute and Unmute Conversation By Tutor : " + e.getMessage());
			logger.error("Error occured while testing Mute and Unmute Conversation By Tutor", e);
		}

		logger.info("Ending of testMuteOrUnmuteConversationByFacultyOne method");
	}

	@Test(priority = 19, description = "Verify Tutor can able to copy a message in a chat body", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to copy a message in a chat body")
	@Story("Verify Copy Message")
	public void testCopyMessageByFacultyOne() {
		logger.info("Starting of testCopyMessageByFacultyOne method");

		try {
			super.testCopyMessage(faculty1Conversation);

		} catch (Exception e) {
			logger.error("Error occured while testing Copy Message", e);
		}

		logger.info("Ending of testCopyMessageByFacultyOne method");
	}

	@Test(priority = 20, description = "Verify Tutor can able to delete single message in a chat body", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to delete single message in a chat body")
	@Story("Verify Delete Single Message")
	public void testDeleteSingleMessageByFacultyOne() {
		logger.info("Starting of testDeleteSingleMessageByTutor method");

		try {
			super.testDeleteSingleMessage(faculty1Conversation);
			// tutorConversationPage.clickOnBtnBack();

		} catch (Exception e) {
			logger.error("Error occured while testing Delete Single Message", e);
		}

		logger.info("Ending of testDeleteSingleMessageByTutor method");
	}

	//@Test(priority = 21, description = "Verify Parent can able to view Document in  Chat Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Parent can able to view Document in Chat Page.")
	@Story(" Verify Viewing the Document File By Parent.")
	public void testViewDocumentFileByFacultyOne() {
		logger.info("Starting of testViewDocumentFileByParent method");

		try {
			faculty2Conversation.clickOnAttachment();
			faculty2Conversation.clickOnDocument();
			faculty2Conversation.clickOnEnablePermissionsAcceptButton();
			faculty2Conversation.clickOnWhileUsingThisAppButton();
			faculty2Conversation.clickOnStaggingClassplusAllowButton();
			faculty2Conversation.setDocument();

			Assert.assertEquals(this.faculty2Conversation.getTxtUploadedDoc(),
					expectedAssertionsProp.getProperty(Constants.UPLOADED_FILENAME));

			Assert.assertTrue(faculty1Conversation.isDisplayedDownloadButton());

			faculty1Conversation.clickOnDownloadIcon();
			faculty1Conversation.clickOnDocumentFile();

			Assert.assertTrue(faculty1Conversation.isDisplayedHeaderName());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing View Document File By Parent: " + e.getMessage());
			logger.error("Error occured while testing View Document File By Parent", e);
		}

		logger.info("Ending of testViewDocumentFileByParent method");
	}

	//@Test(priority = 22, description = "Verify Parent can able to send Document in Chat Page", groups = "sanity")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Parent can able to send Document in Chat Page.")
	@Story(" Verify Attach Document File By Parent.")
	public void testAttachDocumentFileByFacultyOne() {
		logger.info("Starting of testAttachDocumentFileByParent method");

		try {
			faculty1Conversation.clickOnAttachment();
			faculty1Conversation.clickOnDocument();
			faculty1Conversation.clickOnEnablePermissionsAcceptButton();
			faculty1Conversation.clickOnWhileUsingThisAppButton();
			faculty1Conversation.clickOnStaggingClassplusAllowButton();
			faculty1Conversation.setDocument();

			Assert.assertEquals(this.faculty1Conversation.getTxtUploadedDoc(),
					expectedAssertionsProp.getProperty(Constants.UPLOADED_FILENAME));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Attach Document File By Parent: " + e.getMessage());
			logger.error("Error occured while testing Attach Document File By Parent", e);
		}

		logger.info("Ending of testAttachDocumentFileByParent method");
	}
	
	
	//@Test(priority = 23, description = "Verify how long a chat can be saved at Faculty end")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify how long a chat can be saved at Faculty end")
	@Story("Verify how long a chat can be saved at Faculty end")
	public void testHowLongChatSavedAtFacultyEnd() {
		logger.info("Starting of testHowLongChatSavedAtFacultyEnd method");

		try {
			super.testHowlongChatSaved(faculty1Conversation);
			logger.debug("Last chat was on :" + testHowlongChatSaved(faculty1Conversation) + "Done");

			Assert.assertTrue(faculty1Conversation.isDisplayedLongChatDay());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing how long a chat saved\" : " + e.getMessage());
			logger.error("Error occured while testing how long a chat saved", e);
		}

		logger.info("Ending of testHowLongChatSavedAtFacultyEnd method");

	}
	
	//@Test(priority = 24, description = "Verify that user is able to see the date if conversation happened long back in the chat list on LHS")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that user is able to see the date if conversation happened long back in the chat list on LHS")
	@Story("Verify that user is able to see the date if conversation happened long back in the chat list on LHS")
	public void testStatusOfChatWithDateInMessagesListAtFacultyOneEnd() {
		logger.info("Starting of testStatusOfChatWithDateAInMessagesListAtFacultyOneEnd method");

		try {
			String dateInMessageList = faculty1Conversation.getDateTxt();
			faculty1Conversation.clickOnRecepientLHSDateTxt();
			String dateInsideMessageCard = faculty1Conversation.getDayTxt();
			Assert.assertEquals(dateInMessageList,dateInsideMessageCard);

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing that user is able to see the date if conversation happened long back in the chat list on LHS : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing that user is able to see the date if conversation happened long back in the chat list on LHS",
					e);
		}

		logger.info("Ending of testStatusOfChatWithDateAInMessagesListAtFacultyOneEnd method");
	}
	
	//@Parameters({ "otp", "deviceName1", "udid1", "platformName1", "platformVersion1" })
//	@Test(priority = 25, description = "Verify Chat History When Application Is Closed By Faculty")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Chat History When Application Is Closed By Faculty")
	@Story("Verify Chat History When Application Is Closed By Faculty")
	public void testChatHistoryWhenApplicationIsClosedByFaculty(String udid1, String otp, String deviceName1,
			String platformName1, String platformVersion1) {
		logger.info("Starting of testChatHistoryWhenApplicationIsClosedByFaculty method");

		try {
			Assert.assertTrue(faculty1Conversation.isDisplayedDayTxt());

			quitMobileDriver(udid1);
			MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,
					platformVersion1);
			this.initMobileDriver(mobileConfigurationVO1);

			this.faculty1LoginPage = new ChatLoginPage(this.getMobileDriver(udid1));
			this.faculty1Conversation = new Faculty1ToFaculty2ConversationPage(this.getMobileDriver(udid1));
			this.faculty1LoginPage.loginToClassplusUsingMobileNumber(FACULTYONE_MOBILE_NUMBER, otp);

			// Asserting status of day
			Assert.assertTrue(faculty1Conversation.isDisplayedLongChatDay());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Chat History When Application is closed\" : " + e.getMessage());
			logger.error("Error occured while testing Chat History When Application is closed\\", e);
		}

		logger.info("Ending of testChatHistoryWhenApplicationIsClosedByFaculty method");
	}
	
	@AfterClass(groups="sanity")
	@Parameters({ "udid1", "udid2" })
	public void quitDriver(String udid1, String udid2) {
		logger.info("Starting of quitDriver method in BiDirectionalFacultyToFacultyConversationTest");

		try {
			quitMobileDriver(udid1);
			quitMobileDriver(udid2);
		} catch (Exception e) {
			logger.error("Error occured while quitDriver", e);
		}

		logger.info("Starting of quitDriver method in BiDirectionalFacultyToFacultyConversationTest");
	}
}